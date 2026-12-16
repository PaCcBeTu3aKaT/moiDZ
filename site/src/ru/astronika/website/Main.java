package ru.astronika.website;
import ru.astronika.linotype.web.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.net.*;
import java.time.*;
import java.security.*;
import java.util.*;
import java.util.regex.*;
import java.util.zip.*;
import java.io.*;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.XMLConstants;
import static ru.astronika.linotype.web.Element.*;
import static ru.astronika.linotype.web.Website.pageUrl;

public final class Main {
    static final String GH="https://github.com/PaCcBeTu3aKaT/moiDZ";
    static final Set<String> TYPES=Set.of("py","java","kt","js","ts","c","cpp","h","cs","sql","json","xml","txt","md","pdf","docx","png","jpg","jpeg","gif","webp","zip","xlsx","pptx","ipynb","drawio");
    static final Set<String> TEXT=Set.of("py","java","kt","js","ts","c","cpp","h","cs","sql","json","xml","txt","md","ipynb","drawio");
    static final Set<String> IMG=Set.of("png","jpg","jpeg","gif","webp");
    static final Map<String,String> NAMES=Map.of("python","Введение в Python","индивидуальныйПроект","Индивидуальный проект","работакласснаятут","Классные работы");
    record Work(Path path,String relative,String name,String ext,String route,String asset,long size){}
    record Batch(String name,String route,List<Work> works){}
    record Subject(String name,String route,List<Batch> hw,List<Batch> cw){}
    final Path root,source,themeAssets; final Website site;
    final List<Subject> subjects=new ArrayList<>();
    final Map<String,String> routes=new HashMap<>();
    final Set<String> assets=new HashSet<>();
    Main(Path root,Path source,Path themeAssets) {
        this.root=root;this.source=source;this.themeAssets=themeAssets;
        var css=FormTheme.stylesheet();
        css.rule(".file-actions","display","flex","gap","18px","flex-wrap","wrap","margin","16px 0");
        css.rule(".file-actions a,.archive-link","color","var(--accent)","text-decoration","underline");
        css.rule(".work-list","list-style","none","padding","0","margin","12px 0");
        css.rule(".work-list li","border-bottom","1px solid var(--line)","padding","10px 0","overflow-wrap","anywhere");
        css.rule(".code-sheet","background","var(--panel)","overflow","auto","padding","12px","font","13px/1.65 monospace");
        css.rule(".code-line","display","grid","grid-template-columns","3em minmax(max-content,1fr)","gap","12px","min-height","1.65em");
        css.rule(".line-no","color","var(--muted)","text-align","right","user-select","none");
        css.rule(".source-line","white-space","pre","color","var(--ink)");
        css.rule(".reader img,.preview-image","max-width","100%","height","auto");
        css.rule(".reader","overflow-wrap","anywhere");
        css.rule(".reader a","color","var(--accent)","text-decoration","underline");
        css.rule(".reader h2","margin-top","24px");
        css.rule(".md-row","display","grid","grid-auto-flow","column","grid-auto-columns","minmax(0,1fr)","gap","10px","border-bottom","1px solid var(--line)","padding","8px 0");
        css.rule(".search-control","display","grid","gap","8px","margin","18px 0");
        css.rule(".search-control input","font","inherit","padding","10px","color","var(--ink)","background","var(--panel)","border","1px solid var(--line)","width","100%");
        css.rule(".pdf-frame","width","100%","height","min(80vh,900px)","border","1px solid var(--line)");
        css.rule("[hidden]","display","none!important");
        css.rule(".keyword","color","var(--accent)","font-weight","bold");
        css.rule(".comment","color","var(--muted)","font-style","italic");
        ArchiveFeatures.styles(css);
        site=new Website(css,source.resolve("src/ru/astronika/website/MoiTheme.java"),"logo.svg","paper","initialize","Формуляр — личный учебный архив");
    }
    static String ext(String s){int i=s.lastIndexOf('.');return i<0?"":s.substring(i+1).toLowerCase(Locale.ROOT);}
    static String hash(String s){try{return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(s.getBytes(StandardCharsets.UTF_8))).substring(0,20);}catch(Exception e){throw new AssertionError(e);}}
    static String encode(String s){return String.join("/",Arrays.stream(s.split("/",-1)).map(x->URLEncoder.encode(x,StandardCharsets.UTF_8).replace("+","%20")).toList());}
    static String rel(Path root,Path p){return root.relativize(p).toString().replace(File.separatorChar,'/');}
    static LocalDate date(String s){try{var a=s.split("\\.");if(a.length==3)return LocalDate.of(Integer.parseInt(a[2]),Integer.parseInt(a[1]),Integer.parseInt(a[0]));}catch(RuntimeException ignored){}return LocalDate.MIN;}
    static boolean safe(Path p){for(Path n:p)if(n.toString().startsWith(".")||Set.of("tools","assets","site","build","target","node_modules","__pycache__").contains(n.toString()))return false;return true;}
    static boolean regular(Path p){return Files.isRegularFile(p,LinkOption.NOFOLLOW_LINKS);}
    static String b(String route){return "../".repeat(route.isEmpty()?0:route.split("/").length);}
    static Element small(String s){return compactText(s);}
    static int count(List<Batch> batches){return batches.stream().mapToInt(x->x.works.size()).sum();}
    List<Batch> scan(Path dir,String route)throws IOException{
        if(!Files.isDirectory(dir,LinkOption.NOFOLLOW_LINKS))return List.of();
        var groups=new TreeMap<String,List<Work>>(Comparator.comparing(Main::date).reversed().thenComparing(Comparator.naturalOrder()));
        try(var stream=Files.walk(dir)){
            for(Path p:stream.filter(Main::regular).sorted().toList()){
                Path relative=dir.relativize(p);String name=p.getFileName().toString(),e=ext(name);
                if(!safe(relative)||!ArchiveFeatures.visible(name,e)||!p.toRealPath().startsWith(root))continue;
                String label=relative.getNameCount()>1?relative.getName(0).toString():"Без даты";
                String r=route+"/"+hash(label),rp=rel(root,p),id=hash(rp);
                var w=new Work(p,rp,name,e,r+"/"+id,"files/"+id+"."+e,Files.size(p));
                groups.computeIfAbsent(label,k->new ArrayList<>()).add(w);routes.put(rp,w.route);
            }
        }
        var result=new ArrayList<Batch>();
        groups.forEach((name,works)->{String r=route+"/"+hash(name);result.add(new Batch(name,r,works));if(!name.equals("Без даты"))routes.put(rel(root,dir.resolve(name)),r);});
        return result;
    }
    void index()throws IOException{
        try(var dirs=Files.list(root)){
            for(Path d:dirs.filter(p->Files.isDirectory(p,LinkOption.NOFOLLOW_LINKS)).sorted().toList()){
                String key=d.getFileName().toString();if(!safe(Path.of(key)))continue;
                String r="subjects/"+switch(key){case "python"->"python";case "индивидуальныйПроект"->"individual";case "работакласснаятут"->"classwork";default->hash(key);};
                var hw=scan(ArchiveFeatures.category(d,"homeworks","homework","домашние","дз"),r+"/homeworks");
                var cw=scan(key.equals("работакласснаятут")?d:ArchiveFeatures.category(d,"classworks","classwork","классные","классные работы"),r+"/classworks");
                if(hw.isEmpty()&&cw.isEmpty())continue;
                subjects.add(new Subject(NAMES.getOrDefault(key,key),r,hw,cw));routes.put(key,r);
                if(!hw.isEmpty())routes.put(key+"/homeworks",r+"/homeworks");
                if(!cw.isEmpty())routes.put(key+"/classworks",r+"/classworks");
            }
        }
        subjects.sort(Comparator.comparingInt(s->s.route.endsWith("/python")?0:s.route.endsWith("/individual")?1:2));
    }
    static Element theme(String title,String value,String method){return button("").attr("data-theme",value).attr("title",title).attr("aria-label",title).attr("aria-pressed",Boolean.toString(value.equals("paper"))).onClick(method);}
    void page(String route,String title,String active,Element... body){
        String base=b(route);var nav=new ArrayList<Element>();int order=0;
        for(String[] item:new String[][]{{"","Главная"},{"subjects","Предметы"},{"readme","README"},{"diagnostics","Диагностика"},{"search","Поиск"}}){
            Element a=link(item[1],pageUrl(base+item[0])).attr("data-route-order",Integer.toString(order++));
            nav.add(item[0].equals(active)?linkGroup(pageUrl(base+item[0]),span(item[1]),span("").cssClass("nav-indicator").attr("aria-hidden","true")).attr("aria-current","page").attr("data-route-order",Integer.toString(order-1)):a);
        }
        var content=new ArrayList<>(Arrays.asList(body));
        content.add(group(group(small("УЧЕБНЫЙ АРХИВ"),emphasis("Формуляр")),group(small("ФМ. 00.00.001"),span(title),small("РЕД. 02 / 2026"))).cssClass("stamp"));
        site.addPage(route,new Page(title+" — Формуляр","ru",group(
            link("К содержанию","#main").cssClass("skip"),
            banner(linkGroup(pageUrl(base),image(base+"assets/logo.svg","").cssClass("brand-logo"),inlineGroup(emphasis("Формуляр"),small("ЛИЧНЫЙ УЧЕБНЫЙ АРХИВ"))).cssClass("brand"),group(theme("Бумага","paper","paper"),theme("Графит","dark","graphite"),theme("Синька","blue","blueprint"),span("").cssClass("theme-indicator").attr("aria-hidden","true")).cssClass("themes").attr("role","group").attr("aria-label","Тема оформления")),
            navigation(nav.toArray(Element[]::new)).attr("aria-label","Навигация"),
            Element.main(content.toArray(Element[]::new)).id("main").cssClass("sheet"),
            pageFooter(small("ФОРМУЛЯР / 2026"),group(link("История",pageUrl(base+"history")),link("Настройки",pageUrl(base+"settings")),link("GitHub ↗",GH)).cssClass("footer-links"))).cssClass("wrap")));
    }
    static Element row(String n,String title,String description,String info,String href){
        return article(small(n),group(subsectionTitle(link(title,href)),paragraph(description),small(info).cssClass("status")),link("Открыть ↗",href).cssClass("more")).cssClass("product");
    }
    Element subjectRows(String base){var list=new ArrayList<Element>();int i=0;for(var s:subjects)list.add(row(String.format("%02d",++i),s.name,"Домашние: "+count(s.hw)+" · Классные: "+count(s.cw),"УЧЕБНЫЙ РАЗДЕЛ",pageUrl(base+s.route)));return group(list.toArray(Element[]::new));}
    void home(){
        int total=subjects.stream().mapToInt(s->count(s.hw)+count(s.cw)).sum();
        var layers=group(image("assets/form-grid.svg","").cssClass("drawing-layer layer-0"),image("assets/form-outline.svg","").cssClass("drawing-layer layer-1"),image("assets/form-detail.svg","").cssClass("drawing-layer layer-2"),image("assets/form-label.svg","").cssClass("drawing-layer layer-3")).cssClass("drawing-stack").attr("aria-hidden","true");
        page("","Главная","",group(group(small("ФМ / ЛИЧНЫЙ АРХИВ"),heading("Формуляр."),paragraph("Домашние и классные работы, исходный код и учебная документация."),link("Перейти к предметам ↗",pageUrl("subjects")).cssClass("under")),illustration(layers,illustrationCaption("РИС. 01 / УЧЕБНЫЙ ФОРМУЛЯР"))).cssClass("intro"),
        group(subheading("Состояние архива"),small("РАЗДЕЛ 01")).cssClass("section-heading"),
        group(group(small("ДИСЦИПЛИНЫ"),subheading(Integer.toString(subjects.size()))),group(small("УЧЕБНЫЕ ФАЙЛЫ"),subheading(Integer.toString(total))),group(small("ОБНОВЛЕНО"),paragraph(ArchiveFeatures.revisionDate(root)))).cssClass("archive-stats"),
        group(subheading("Каталог дисциплин"),small("РАЗДЕЛ 02")).cssClass("section-heading"),subjectRows(""),
        group(subheading("Последние добавленные"),small("РАЗДЕЛ 03")).cssClass("section-heading"),ArchiveFeatures.recent(root,subjects),
        group(link("README ↗",pageUrl("readme")),link("Диагностика ↗",pageUrl("diagnostics")),link("История ↗",pageUrl("history"))).cssClass("body-links"));
        page("subjects","Предметы","subjects",small("КАТАЛОГ"),heading("Дисциплины"),subjectRows("../"));
    }
    void subject(Subject s)throws IOException{
        var content=new ArrayList<Element>();content.add(small("УЧЕБНЫЙ РАЗДЕЛ"));content.add(heading(s.name));
        for(var pair:List.of(Map.entry("homeworks",s.hw),Map.entry("classworks",s.cw))){
            if(pair.getValue().isEmpty())continue;
            String name=pair.getKey().equals("homeworks")?"Домашние работы":"Классные работы",r=s.route+"/"+pair.getKey();
            content.add(row("—",name,pair.getValue().size()+" комплектов",count(pair.getValue())+" файлов",pageUrl(b(s.route)+r)));
            var list=new ArrayList<Element>();list.add(small(s.name));list.add(heading(name));
            var batchRows=new ArrayList<Element>();
            for(var batch:pair.getValue()){batchRows.add(row("—",batch.name,batch.works.size()+" файлов","КОМПЛЕКТ",pageUrl(b(r)+batch.route)).attr("data-sort-name",batch.name).attr("data-sort-date",date(batch.name).toString()));batch(s,batch);}
            list.add(group(batchRows.toArray(Element[]::new)).cssClass("sortable-batches"));
            page(r,name,"subjects",list.toArray(Element[]::new));
        }
        page(s.route,s.name,"subjects",content.toArray(Element[]::new));
    }
    void batch(Subject s,Batch batch)throws IOException{
        String base=b(batch.route);
        var items=new ArrayList<Element>();var zipBuffer=new ByteArrayOutputStream();boolean complete=true;
        try(var zip=new ZipOutputStream(zipBuffer)){
            for(var w:batch.works){
                items.add(listItem(link(w.name,pageUrl(base+w.route)),span(" · "+w.size+" Б").cssClass("status")).attr("data-sort-name",w.name));
                if(w.size<=32L*1024*1024&&zipBuffer.size()<64L*1024*1024){zip.putNextEntry(new ZipEntry(w.relative));Files.copy(w.path,zip);zip.closeEntry();}else complete=false;
                work(s,batch,w);
            }
        }
        var body=new ArrayList<Element>();body.add(small(s.name));body.add(heading(batch.name));
        if(complete){String asset="bundles/"+hash(batch.route)+".zip";site.asset(asset,zipBuffer.toByteArray());body.add(link("Скачать комплект ZIP",base+"assets/"+asset).attr("data-download","formulyar-"+hash(batch.route)+".zip").cssClass("archive-link"));}
        body.add(list(items.toArray(Element[]::new)).cssClass("work-list sortable-files"));
        page(batch.route,batch.name,"subjects",body.toArray(Element[]::new));
    }
    static String readText(Path path,long limit)throws IOException{return Files.size(path)<=limit?Files.readString(path):null;}
    void work(Subject s,Batch batch,Work w)throws IOException{
        String base=b(w.route),gh=GH+"/blob/main/"+encode(w.relative),download=GH+"/raw/refs/heads/main/"+encode(w.relative);
        boolean local=TYPES.contains(w.ext)&&w.size<=32L*1024*1024;if(local){site.asset(w.asset,Files.readAllBytes(w.path));download=base+"assets/"+w.asset;}
        var body=new ArrayList<Element>();body.add(link(s.name+" / "+batch.name,pageUrl(base+batch.route)));body.add(heading(w.name));body.add(small(w.ext.toUpperCase(Locale.ROOT)+" / "+w.size+" Б"));
        body.add(group(link("Скачать оригинал",download).attr("data-download",w.name),link("Открыть на GitHub ↗",gh)).cssClass("file-actions"));
        if(local&&IMG.contains(w.ext))body.add(image(download,w.name).cssClass("preview-image"));
        else if(local&&w.ext.equals("pdf"))body.add(group(link("Открыть PDF",download)).attr("data-pdf",download).cssClass("pdf-placeholder"));
        else if(w.ext.equals("svg"))body.add(image("https://raw.githubusercontent.com/PaCcBeTu3aKaT/moiDZ/main/"+encode(w.relative),w.name).cssClass("preview-image"));
        else if(TEXT.contains(w.ext)){String value=null;try{value=readText(w.path,512*1024);}catch(IOException ignored){}if(value!=null){
            if(w.ext.equals("md"))body.add(markdown(w.route,value));
            else {
                if(w.ext.equals("json")&&local&&value.contains("\"excalidraw\""))body.add(group(paragraph("Схема Excalidraw — упрощённый просмотр"),group().attr("data-excalidraw",download).cssClass("diagram-preview")));
                if(w.ext.equals("drawio")&&local)body.add(group(paragraph("Схема Draw.io — просмотр незапакованных диаграмм"),group().attr("data-drawio",download).cssClass("diagram-preview")));
                body.add(button("Копировать код").cssClass("action copy-code").attr("data-copy","code"));
                body.add(code(value,w.ext.equals("py")));
            }
        }else body.add(paragraph("Предпросмотр недоступен. Скачайте оригинал."));}
        else if(w.ext.equals("docx")){try{body.add(docx(w.path));}catch(Exception e){body.add(paragraph("Не удалось извлечь текст. Скачайте DOCX."));}}
        else if(Set.of("xlsx","pptx","zip").contains(w.ext)){try{body.add(ArchiveFeatures.preview(w.path,w.ext));}catch(Exception e){body.add(paragraph("Предпросмотр недоступен. Скачайте оригинал."));}}
        else body.add(paragraph("Для этого формата доступно скачивание оригинала."));
        page(w.route,w.name,"subjects",body.toArray(Element[]::new));
    }
    static final Pattern PY=Pattern.compile("#[^\\n]*|\\b(?:def|class|if|else|elif|for|while|return|import|from|in|not|and|or|True|False|None|try|except|with|as|break|continue|pass|print|input|range)\\b");
    static Element code(String s,boolean py){
        var rows=new ArrayList<Element>();int i=0;
        for(String line:s.split("\\R",-1)){
            var parts=new ArrayList<Element>();int pos=0;
            if(py){var m=PY.matcher(line);while(m.find()){parts.add(span(line.substring(pos,m.start())));parts.add(span(m.group()).cssClass(m.group().startsWith("#")?"comment":"keyword"));pos=m.end();}}
            parts.add(span(line.substring(pos)));
            rows.add(group(span(Integer.toString(++i)).cssClass("line-no").attr("aria-hidden","true"),inlineGroup(parts.toArray(Element[]::new)).cssClass("source-line")).cssClass("code-line"));
        }return group(rows.toArray(Element[]::new)).cssClass("code-sheet").attr("tabindex","0").attr("aria-label","Исходный код");
    }
    static Element docx(Path path)throws Exception{
        try(var zip=new ZipFile(path.toFile())){
            var entry=zip.getEntry("word/document.xml");if(entry==null||entry.getSize()>4*1024*1024)throw new IOException();
            var factory=DocumentBuilderFactory.newInstance();factory.setNamespaceAware(true);factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl",true);factory.setAttribute(XMLConstants.ACCESS_EXTERNAL_DTD,"");factory.setAttribute(XMLConstants.ACCESS_EXTERNAL_SCHEMA,"");
            try(var in=zip.getInputStream(entry)){
                byte[] xml=in.readNBytes(4*1024*1024+1);if(xml.length>4*1024*1024)throw new IOException();
                var doc=factory.newDocumentBuilder().parse(new ByteArrayInputStream(xml));var paras=doc.getElementsByTagNameNS("http://schemas.openxmlformats.org/wordprocessingml/2006/main","p");
                var rows=new ArrayList<Element>();rows.add(small("ТЕКСТ ДОКУМЕНТА / БЕЗ ИСХОДНОЙ ВЁРСТКИ"));
                for(int i=0;i<paras.getLength();i++){var nodes=((org.w3c.dom.Element)paras.item(i)).getElementsByTagNameNS("http://schemas.openxmlformats.org/wordprocessingml/2006/main","t");var out=new StringBuilder();for(int j=0;j<nodes.getLength();j++)out.append(nodes.item(j).getTextContent());rows.add(paragraph(out.toString()));}
                return group(rows.toArray(Element[]::new)).cssClass("reader");
            }
        }
    }
    String resolve(String route,String value,boolean image)throws IOException{
        if(value.startsWith("https://"))return image?null:value;
        if(value.contains(":")||value.startsWith("/")||value.contains("\\")||value.startsWith("#"))return null;
        Path p=Path.of(URLDecoder.decode(value.replace("+","%2B"),StandardCharsets.UTF_8)).normalize();if(p.isAbsolute()||p.startsWith(".."))return null;
        String relative=p.toString().replace(File.separatorChar,'/'),target=routes.get(relative);
        if(!image&&target!=null)return pageUrl(b(route)+target);
        if(!image&&relative.equals("README.md"))return pageUrl(b(route)+"readme");
        if(!image&&relative.equals("INCIDENTS.md"))return pageUrl(b(route)+"diagnostics");
        if(image){
            if(!relative.startsWith("assets/"))return null;
            Path src=root.resolve(p);String e=ext(relative);
            if(!regular(src)||!src.toRealPath().startsWith(root)||Files.size(src)>2*1024*1024||(!IMG.contains(e)&&!e.equals("svg")))return null;
            if(e.equals("svg"))return "https://raw.githubusercontent.com/PaCcBeTu3aKaT/moiDZ/main/"+encode(relative);
            String name="readme/"+hash(relative)+"."+e;
            if(assets.add(name))site.asset(name,Files.readAllBytes(src));
            return b(route)+"assets/"+name;
        }
        return GH+"/"+(Files.isDirectory(root.resolve(p))?"tree":"blob")+"/main/"+encode(relative);
    }
    static final Pattern INLINE=Pattern.compile("(!?)\\[([^\\]]*)\\]\\(([^)]+)\\)|\\*\\*([^*]+)\\*\\*|"+(char)96+"([^"+(char)96+"]+)"+(char)96);
    List<Element> inline(String route,String line){
        var parts=new ArrayList<Element>();var m=INLINE.matcher(line);int pos=0;
        while(m.find()){parts.add(span(line.substring(pos,m.start())));try{if(m.group(2)!=null){boolean img=m.group(1).equals("!");String u=resolve(route,m.group(3),img);parts.add(u==null?span(m.group(2)):img?image(u,m.group(2)):link(m.group(2),u));}else if(m.group(4)!=null)parts.add(emphasis(m.group(4)));else parts.add(inlineCode(m.group(5)));}catch(Exception e){parts.add(span(m.group()));}pos=m.end();}
        parts.add(span(line.substring(pos)));return parts;
    }
    Element markdown(String route,String text){
        var rows=new ArrayList<Element>();boolean comment=false;
        for(String line:text.split("\\R")){
            if(line.startsWith("<!--")){comment=!line.contains("-->");continue;}if(comment){if(line.contains("-->"))comment=false;continue;}
            if(line.isBlank())continue;
            if(line.startsWith("# ")){rows.add(subheading(line.substring(2)));continue;}
            if(line.startsWith("## ")){rows.add(subheading(line.substring(3)));continue;}
            if(line.startsWith("### ")){rows.add(subsectionTitle(inline(route,line.substring(4)).toArray(Element[]::new)));continue;}
            if(line.startsWith("|")){if(line.matches("[|:\\- ]+"))continue;var cells=new ArrayList<Element>();for(String c:line.substring(1).split("\\|"))cells.add(group(inline(route,c.strip()).toArray(Element[]::new)));rows.add(group(cells.toArray(Element[]::new)).cssClass("md-row"));continue;}
            if(line.startsWith("<img ")){var m=Pattern.compile("src=\"([^\"]+)\"").matcher(line);if(m.find())try{String u=resolve(route,m.group(1),true);if(u!=null)rows.add(image(u,"Изображение README"));}catch(Exception ignored){}continue;}
            if(line.equals("---"))continue;
            rows.add(textGroup(inline(route,line.startsWith("> ")?line.substring(2):line).toArray(Element[]::new)));
        }return group(rows.toArray(Element[]::new)).cssClass("reader");
    }
    void document(String route,String title,String file)throws IOException{
        Path p=root.resolve(file);String text=regular(p)?readText(p,512*1024):null;
        page(route,title,route,small("ДОКУМЕНТАЦИЯ"),heading(title),text==null?paragraph("Документ недоступен."):markdown(route,text),link("Оригинал на GitHub ↗",GH+"/blob/main/"+file));
    }
    void search()throws IOException{
        var entries=new ArrayList<Element>();
        for(var s:subjects)for(var batches:List.of(s.hw,s.cw))for(var batch:batches)for(var w:batch.works){
            String key=s.name+" "+batch.name+" "+w.relative;
            if(TEXT.contains(w.ext)&&w.size<=16*1024)try{key+=" "+Files.readString(w.path);}catch(IOException ignored){}
            entries.add(listItem(link(s.name+" / "+batch.name+" / "+w.name,pageUrl("../"+w.route))).attr("data-search",key).attr("data-sort-name",w.name).attr("data-sort-date",date(batch.name).toString()));
        }
        page("search","Поиск","search",small("УКАЗАТЕЛЬ"),heading("Поиск работ"),group(label("Название, дата, предмет или фрагмент кода","catalog-query"),node(Tag.INPUT).id("catalog-query").attr("type","search"),small("Все учебные файлы").id("search-status").attr("aria-live","polite")).cssClass("search-control"),list(entries.toArray(Element[]::new)).cssClass("work-list sortable-batches"));
    }
    void build(Path out)throws IOException{
        index();home();for(var s:subjects)subject(s);document("readme","README","README.md");document("diagnostics","Диагностика","INCIDENTS.md");search();
        page("settings","Настройки","settings",small("ПАРАМЕТРЫ"),heading("Настройки"),ArchiveFeatures.settings());
        page("history","История изменений","history",small("ЖУРНАЛ"),heading("История изменений"),ArchiveFeatures.history(root,subjects));
        try(var stream=Files.walk(themeAssets)){for(Path p:stream.filter(Main::regular).toList())site.asset(rel(themeAssets,p),Files.readAllBytes(p));}
        site.asset("archive.js",Files.readAllBytes(source.resolve("archive.js")));
        site.build(out);
        try(var stream=Files.walk(out)){for(Path p:stream.filter(x->x.toString().endsWith(".html")).toList()){
            String base="../".repeat(out.relativize(p).getNameCount()-1),html=Files.readString(p);
            Files.writeString(p,html.replace("</body>","<script src=\""+base+"assets/archive.js\" defer></script></body>"));
        }}
        System.out.println("Generated "+subjects.size()+" subjects, "+subjects.stream().mapToInt(s->count(s.hw)+count(s.cw)).sum()+" study files.");
    }
    public static void main(String[] args)throws IOException{
        if(args.length!=4)throw new IllegalArgumentException("Main ROOT SOURCE THEME_ASSETS OUTPUT");
        Path root=Path.of(args[0]).toRealPath(),out=Path.of(args[3]).toAbsolutePath().normalize();
        if(Files.exists(out))try(var s=Files.list(out)){if(s.findAny().isPresent())throw new IOException("Output must be empty");}
        new Main(root,Path.of(args[1]).toRealPath(),Path.of(args[2]).toRealPath()).build(out);
    }
}