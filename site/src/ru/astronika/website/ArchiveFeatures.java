package ru.astronika.website;

import ru.astronika.linotype.web.*;
import static ru.astronika.linotype.web.Element.*;
import static ru.astronika.linotype.web.Website.pageUrl;
import java.nio.file.*;
import java.util.*;
import java.util.zip.*;
import java.io.*;
import java.time.*;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.XMLConstants;

final class ArchiveFeatures {
    private static final Set<String> BLOCKED=Set.of("class","exe","dll","so","jar","msi","bat","cmd","sh","ps1","pem","key","p12","pfx","jks","keystore","env","lock","log","tmp","bak","html","htm","mjs","cjs");
    static boolean visible(String name,String ext){
        String lower=name.toLowerCase(Locale.ROOT);
        if(lower.startsWith(".")||lower.startsWith("~$")||Set.of("placehomeworkhere.txt","desktop.ini","thumbs.db","package-lock.json","gradle-wrapper.properties","pom.xml","build.gradle","settings.gradle").contains(lower))return false;
        return !ext.isBlank()&&!BLOCKED.contains(ext);
    }
    static Path category(Path dir,String... aliases)throws IOException{
        for(String name:aliases)if(Files.isDirectory(dir.resolve(name),LinkOption.NOFOLLOW_LINKS))return dir.resolve(name);
        try(var children=Files.list(dir)){return children.filter(p->Files.isDirectory(p,LinkOption.NOFOLLOW_LINKS)&&Arrays.stream(aliases).anyMatch(a->a.equalsIgnoreCase(p.getFileName().toString()))).findFirst().orElse(dir.resolve(aliases[0]));}
    }
    static void styles(Css css){
        css.rule(".archive-stats","display","grid","grid-template-columns","repeat(3,minmax(0,1fr))","gap","12px","border-bottom","1px solid var(--line)","padding","10px 0 18px");
        css.rule(".archive-stats p","margin","0");
        css.rule(".footer-links","display","flex","gap","16px","flex-wrap","wrap");
        css.rule(".sheet,.reader,.code-sheet,.pdf-placeholder,.diagram-preview,.work-list,.source-line,.product>div,.search-control","min-width","0","max-width","100%");
        css.rule("h1,h2,h3,.brand strong,.stamp span,.work-list a","overflow-wrap","anywhere");
        css.rule(".code-sheet","max-width","100%","overscroll-behavior-x","contain");
        css.rule(".source-line","max-width","none");
        css.rule(":root[data-wrap=on] .code-line","grid-template-columns","3em minmax(0,1fr)");
        css.rule(":root[data-wrap=on] .source-line","white-space","pre-wrap","overflow-wrap","anywhere");
        css.rule(":root[data-density=compact] .work-list li,:root[data-density=compact] .product","padding-top","5px","padding-bottom","5px");
        css.rule(".reader .md-row","overflow-wrap","anywhere");
        css.rule(".diagram-preview canvas","max-width","100%","height","auto","display","block","background","var(--panel)","border","1px solid var(--line)");
        css.rule(".drawing-layer","pointer-events","none");
        css.rule(":root[data-theme=dark] .drawing-stack img,:root[data-theme=blue] .drawing-stack img","filter","brightness(1.6)");
        css.rule(".copy-code","margin","8px 0","min-height","44px");
        css.rule(".work-list li a,.file-actions a,.archive-link","display","inline-block","padding","7px 0");
        css.rule(".settings-section","border-bottom","1px solid var(--line)","padding","14px 0");
        css.rule(".choices button:active,.file-actions a:active,.product .more:active","transform","translateY(1px)");
        css.rule(".history-entry","display","grid","gap","4px","border-bottom","1px solid var(--line)","padding","12px 0");
        css.rule(".history-entry a","overflow-wrap","anywhere");
        css.rule(".archive-notice","font-size","14px");
        css.rule(".search-result-in","animation","diagram-appear 150ms ease both");
        css.media("(max-width:600px)",m->{
            m.rule(".archive-stats","grid-template-columns","minmax(0,1fr) minmax(0,1fr)","gap","8px");
            m.rule(".archive-stats>div:last-child","grid-column","1 / -1");
            m.rule(".file-actions","display","grid","grid-template-columns","minmax(0,1fr)","gap","0");
            m.rule(".work-list li a,.file-actions a,.archive-link,.copy-code","min-height","44px","display","inline-flex","align-items","center");
            m.rule(".md-row","font-size","13px","gap","6px");
            m.rule(".pdf-frame","height","60vh");
            m.rule(".code-sheet","padding","8px","font-size","12px");
            m.rule(".code-line","grid-template-columns","2.5em minmax(max-content,1fr)","gap","6px");
            m.rule(":root[data-wrap=on] .code-line","grid-template-columns","2.5em minmax(0,1fr)");
        });
    }
    static String git(Path root,String... args){
        try{
            var cmd=new ArrayList<String>();cmd.add("git");cmd.add("-C");cmd.add(root.toString());cmd.addAll(List.of(args));
            var process=new ProcessBuilder(cmd).redirectError(ProcessBuilder.Redirect.DISCARD).start();
            var bytes=process.getInputStream().readNBytes(128*1024);
            if(!process.waitFor(5,java.util.concurrent.TimeUnit.SECONDS)){process.destroyForcibly();return "";}
            return process.exitValue()==0?new String(bytes,java.nio.charset.StandardCharsets.UTF_8).strip():"";
        }catch(Exception e){return "";}
    }
    static String revisionDate(Path root){
        String s=git(root,"log","-1","--format=%cI");
        return s.isBlank()?"Не определено":s.substring(0,10)+" "+s.substring(11,16)+" "+s.substring(19);
    }
    record Recent(Main.Subject subject,Main.Batch batch,Main.Work work,String time){}
    static Element recent(Path root,List<Main.Subject> subjects){
        var rows=new ArrayList<Recent>();
        for(var s:subjects)for(var bs:List.of(s.hw(),s.cw()))for(var batch:bs)for(var w:batch.works()){
            String t=git(root,"log","-1","--diff-filter=A","--format=%aI","--",w.relative());
            if(!t.isBlank())rows.add(new Recent(s,batch,w,t));
        }
        rows.sort(Comparator.comparing(Recent::time).reversed().thenComparing(x->x.work.name()));
        if(rows.isEmpty())return paragraph("История Git недоступна.");
        return group(rows.stream().limit(6).map(x->group(link(x.work.name(),pageUrl(x.work.route())),compactText(x.subject.name()+" / "+x.batch.name()+" / "+x.time.substring(0,10))).cssClass("history-entry")).toArray(Element[]::new));
    }
    static Element history(Path root,List<Main.Subject> subjects){
        var args=new ArrayList<>(List.of("log","-30","--format=%H%x09%aI%x09%s","--"));
        var paths=new TreeSet<String>();
        for(var s:subjects)for(var bs:List.of(s.hw(),s.cw()))for(var b:bs)for(var w:b.works())paths.add(w.relative().split("/")[0]);
        paths.addAll(List.of("python","индивидуальныйПроект","работакласснаятут"));
        args.addAll(paths);
        String raw=git(root,args.toArray(String[]::new));var rows=new ArrayList<Element>();
        for(String line:raw.split("\\R")){
            String[] p=line.split("\\t",3);if(p.length!=3||!p[0].matches("[0-9a-f]{40}")||p[1].length()<10)continue;
            rows.add(group(compactText(p[1].substring(0,10)+" / "+p[0].substring(0,7)),link(p[2],Main.GH+"/commit/"+p[0])).cssClass("history-entry"));
        }
        return group(paragraph("Последние коммиты, затрагивающие учебные разделы. Служебные изменения сайта не включаются."),rows.isEmpty()?paragraph("История недоступна."):group(rows.toArray(Element[]::new)));
    }
    static Element pref(String label,String key,String value,String handler){
        Element e=button(label).attr("data-pref",key).attr("data-value",value).attr("aria-pressed","false");
        return handler==null?e.attr("data-local-pref",key):e.onClick(handler);
    }
    static Element option(String title,Element... items){return section(subheading(title),group(items).cssClass("choices")).cssClass("settings-section");}
    static Element settings(){return group(
        paragraph("Настройки сохраняются в этом браузере."),
        option("Чертёжная сетка",pref("Выкл.","grid","off","gridOff"),pref("Обычная","grid","normal","gridNormal"),pref("Усиленная","grid","strong","gridStrong")),
        option("Масштаб",pref("Маленький","scale","small","scaleSmall"),pref("Обычный","scale","normal","scaleNormal"),pref("Большой","scale","large","scaleLarge")),
        option("Анимации",pref("Включены","motion","on","motionOn"),pref("Выключены","motion","off","motionOff")),
        option("Сортировка",pref("Новые","sort","new",null),pref("Старые","sort","old",null),pref("По названию","sort","name",null)),
        option("Плотность",pref("Обычная","density","normal",null),pref("Компактная","density","compact",null)),
        option("Перенос кода",pref("Включён","wrap","on",null),pref("Выключен","wrap","off",null))
    );}
    static org.w3c.dom.Document xml(ZipFile zip,ZipEntry entry)throws Exception{
        if(entry==null||entry.getSize()>4*1024*1024)throw new IOException("XML too large");
        var f=DocumentBuilderFactory.newInstance();f.setNamespaceAware(true);f.setFeature("http://apache.org/xml/features/disallow-doctype-decl",true);f.setAttribute(XMLConstants.ACCESS_EXTERNAL_DTD,"");f.setAttribute(XMLConstants.ACCESS_EXTERNAL_SCHEMA,"");
        try(var in=zip.getInputStream(entry)){byte[] bytes=in.readNBytes(4*1024*1024+1);if(bytes.length>4*1024*1024)throw new IOException("XML too large");return f.newDocumentBuilder().parse(new ByteArrayInputStream(bytes));}
    }
    static List<String> texts(org.w3c.dom.Node doc,String local){
        var result=new ArrayList<String>();var list=doc instanceof org.w3c.dom.Document d?d.getElementsByTagNameNS("*",local):((org.w3c.dom.Element)doc).getElementsByTagNameNS("*",local);
        for(int i=0;i<list.getLength();i++)result.add(list.item(i).getTextContent());return result;
    }
    static Element preview(Path path,String ext)throws Exception{
        try(var zip=new ZipFile(path.toFile())){
            var rows=new ArrayList<Element>();rows.add(compactText("УПРОЩЁННЫЙ ПРЕДПРОСМОТР"));
            if(ext.equals("zip")){
                zip.stream().limit(250).forEach(e->rows.add(paragraph(e.getName()+" · "+e.getSize()+" Б")));
                if(zip.size()>250)rows.add(paragraph("Показаны первые 250 записей."));
            }else if(ext.equals("pptx")){
                var slides=zip.stream().filter(e->e.getName().matches("ppt/slides/slide[0-9]+\\.xml")).sorted(Comparator.comparingInt(e->Integer.parseInt(e.getName().replaceAll("\\D","")))).limit(50).toList();
                for(var entry:slides){rows.add(subheading("Слайд "+entry.getName().replaceAll("\\D","")));for(String t:texts(xml(zip,entry),"t"))rows.add(paragraph(t));}
            }else{
                var shared=new ArrayList<String>();var ss=zip.getEntry("xl/sharedStrings.xml");if(ss!=null){var d=xml(zip,ss);var list=d.getElementsByTagNameNS("*","si");for(int i=0;i<list.getLength();i++)shared.add(String.join("",texts(list.item(i),"t")));}
                var sheets=zip.stream().filter(e->e.getName().matches("xl/worksheets/sheet[0-9]+\\.xml")).limit(15).toList();
                for(var entry:sheets){
                    rows.add(subheading("Лист "+entry.getName().replaceAll("\\D","")));
                    var d=xml(zip,entry);var list=d.getElementsByTagNameNS("*","row");
                    for(int i=0;i<Math.min(100,list.getLength());i++){
                        var cells=((org.w3c.dom.Element)list.item(i)).getElementsByTagNameNS("*","c");var cols=new ArrayList<Element>();
                        for(int j=0;j<Math.min(30,cells.getLength());j++){
                            var cell=(org.w3c.dom.Element)cells.item(j);String val=String.join("",texts(cell,"v"));
                            if(cell.getAttribute("t").equals("s")){try{val=shared.get(Integer.parseInt(val));}catch(Exception ignored){}}
                            else if(cell.getAttribute("t").equals("inlineStr"))val=String.join("",texts(cell,"t"));
                            cols.add(span(cell.getAttribute("r")+": "+val));
                        }
                        rows.add(group(cols.toArray(Element[]::new)).cssClass("md-row"));
                    }
                    if(list.getLength()>100)rows.add(paragraph("Показаны первые 100 строк."));
                }
            }
            return group(rows.toArray(Element[]::new)).cssClass("reader");
        }
    }
}
