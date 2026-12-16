package ru.astronika.website;

import ru.astronika.linotype.web.Css;

/** Approved drawing-sheet theme. All rules are assembled by Linotype. */
final class FormTheme {
    static Css stylesheet() {
        var css = new Css();
        css.fontFace("PT Sans","fonts/PTSans-Regular.ttf",400,false)
            .fontFace("PT Sans","fonts/PTSans-Bold.ttf",700,false)
            .fontFace("PT Sans","fonts/PTSans-Italic.ttf",400,true)
            .fontFace("PT Sans","fonts/PTSans-BoldItalic.ttf",700,true);
        css.rule(":root",
            "--bg", "#E7E4D9",
            "--ink", "#303D3F",
            "--muted", "#506365",
            "--line", "#b6c3c0",
            "--grid", "rgba(55,95,95,.035)",
            "--accent", "#93411f",
            "--panel", "#e5e8df",
            "color-scheme", "light");
        css.rule(":root[data-theme=dark]",
            "--bg", "#191D20",
            "--ink", "#CED1C8",
            "--muted", "#a2b3b5",
            "--line", "#3a5257",
            "--grid", "rgba(90,170,160,.055)",
            "--accent", "#ff8a4c",
            "--panel", "#1b2529",
            "color-scheme", "dark");
        css.rule(":root[data-theme=blue]",
            "--bg", "#203e51",
            "--ink", "#D1DCD9",
            "--muted", "#b7cdd7",
            "--line", "#557689",
            "--grid", "rgba(170,210,220,.04)",
            "--accent", "#F2AC75",
            "--panel", "#294a5c",
            "color-scheme", "dark");
        css.rule("*",
            "box-sizing", "border-box");
        css.rule("body",
            "margin", "0",
            "background", "var(--bg)",
            "color", "var(--ink)",
            "font", "16px/1.6 \"PT Sans\",Arial,sans-serif",
            "background-image", "linear-gradient(var(--grid) 1px,transparent 1px),linear-gradient(90deg,var(--grid) 1px,transparent 1px)",
            "background-size", "20px 20px");
        css.rule(".wrap",
            "max-width", "1040px",
            "margin", "auto",
            "padding", "0 24px");
        css.rule("a",
            "color", "inherit",
            "text-decoration", "none");
        css.rule("a:hover",
            "text-decoration", "underline",
            "text-underline-offset", "4px");
        css.rule("button",
            "font", "inherit",
            "color", "inherit",
            "cursor", "pointer");
        css.rule("a:focus-visible,button:focus-visible",
            "outline", "2px solid var(--accent)",
            "outline-offset", "4px");
        css.rule(".skip",
            "position", "absolute",
            "left", "8px",
            "top", "-100px",
            "background", "var(--bg)",
            "padding", "8px",
            "z-index", "5");
        css.rule(".skip:focus",
            "top", "8px");
        css.rule("small",
            "font", "11px/1.5 \"PT Mono\",monospace",
            "letter-spacing", "1px",
            "color", "var(--muted)");
        css.rule("header",
            "display", "flex",
            "align-items", "center",
            "gap", "12px",
            "padding", "24px 6px 16px");
        css.rule(".brand",
            "display", "flex",
            "align-items", "center",
            "gap", "12px");
        css.rule(".brand-logo",
            "width", "44px",
            "height", "44px");
        css.rule(".brand strong",
            "display", "block",
            "font-size", "23px",
            "letter-spacing", "3px",
            "line-height", "1.2");
        css.rule(".brand small",
            "display", "block",
            "font-size", "10px");
        css.rule(".themes",
            "margin-left", "auto",
            "display", "flex",
            "gap", "8px");
        css.rule(".themes button",
            "width", "28px",
            "height", "32px",
            "border", "0",
            "background", "transparent",
            "position", "relative",
            "padding", "0");
        css.rule(".themes button:before",
            "content", "\"\"",
            "position", "absolute",
            "inset", "7px 5px",
            "background", "#E7E4D9",
            "border", "1px solid #718183");
        css.rule(".themes button[data-theme=dark]:before",
            "background", "#191D20");
        css.rule(".themes button[data-theme=blue]:before",
            "background", "#203e51");
        css.rule(".themes button[aria-pressed=true]:after",
            "content", "\"\"",
            "position", "absolute",
            "bottom", "0",
            "left", "5px",
            "right", "5px",
            "height", "2px",
            "background", "var(--accent)");
        css.rule("nav",
            "display", "flex",
            "gap", "28px",
            "flex-wrap", "wrap",
            "border-bottom", "1px solid var(--line)",
            "padding", "0 6px");
        css.rule("nav a",
            "padding", "10px 0",
            "border-bottom", "2px solid transparent");
        css.rule("nav a[aria-current=page]",
            "border-color", "var(--accent)");
        css.rule(".sheet",
            "margin", "22px 0",
            "border", "1px solid var(--line)",
            "padding", "clamp(20px,4vw,48px)",
            "position", "relative");
        css.rule(".sheet:before,.sheet:after",
            "content", "\"+\"",
            "font", "19px monospace",
            "position", "absolute",
            "color", "var(--muted)",
            "background", "var(--bg)",
            "line-height", "12px");
        css.rule(".sheet:before",
            "left", "-6px",
            "top", "-6px");
        css.rule(".sheet:after",
            "right", "-6px",
            "bottom", "-6px");
        css.rule("h1",
            "font-size", "clamp(34px,6vw,65px)",
            "font-weight", "500",
            "line-height", "1.04",
            "letter-spacing", "-1.6px",
            "margin", "12px 0 16px");
        css.rule("h2",
            "font-size", "25px",
            "font-weight", "500",
            "margin", "0");
        css.rule("h3",
            "font-size", "19px",
            "margin", "0",
            "font-weight", "600");
        css.rule("p",
            "color", "var(--muted)",
            "margin", "8px 0 15px");
        css.rule(".intro",
            "display", "grid",
            "grid-template-columns", "1.5fr 1fr",
            "gap", "30px",
            "align-items", "center",
            "border-bottom", "1px solid var(--line)",
            "padding-bottom", "30px");
        css.rule(".intro p",
            "max-width", "440px");
        css.rule(".under",
            "border-bottom", "1px solid var(--accent)",
            "padding-bottom", "4px");
        css.rule("figure",
            "margin", "0",
            "max-width", "285px",
            "justify-self", "center");
        css.rule("figure img",
            "width", "100%",
            "display", "block");
        css.rule("figcaption",
            "font", "10px monospace",
            "color", "var(--muted)",
            "letter-spacing", "1px");
        css.rule(".section-heading",
            "display", "flex",
            "align-items", "baseline",
            "justify-content", "space-between",
            "gap", "12px",
            "margin", "26px 0 8px");
        css.rule(".product",
            "display", "grid",
            "grid-template-columns", "45px 1fr auto",
            "align-items", "center",
            "gap", "15px",
            "border-bottom", "1px solid var(--line)",
            "padding", "15px 0");
        css.rule(".product p",
            "font-size", "14px",
            "margin", "2px 0");
        css.rule(".status",
            "color", "var(--accent)",
            "letter-spacing", ".3px");
        css.rule(".more",
            "font-size", "13px",
            "white-space", "nowrap");
        css.rule(".stamp",
            "display", "grid",
            "grid-template-columns", "1fr 1.5fr",
            "border-top", "1px solid var(--line)",
            "margin-top", "32px",
            "font-size", "13px");
        css.rule(".stamp>div",
            "display", "grid",
            "padding", "12px 0",
            "align-content", "start");
        css.rule(".stamp>div+div",
            "border-left", "1px solid var(--line)",
            "padding-left", "16px");
        css.rule(".spec",
            "margin", "28px 0");
        css.rule(".spec div",
            "display", "grid",
            "grid-template-columns", "1fr 1.5fr",
            "border-bottom", "1px solid var(--line)",
            "padding", "12px 0",
            "gap", "15px");
        css.rule(".spec dt",
            "color", "var(--muted)");
        css.rule(".spec dd",
            "margin", "0");
        css.rule("footer",
            "display", "flex",
            "align-items", "center",
            "justify-content", "space-between",
            "padding", "0 6px 26px",
            "font-size", "13px");
        css.media("(max-width:520px)", m -> {
            m.rule("body",
                "font-size", "15px");
            m.rule(".wrap",
                "padding", "0 12px");
            m.rule("header",
                "padding", "16px 2px 12px",
                "gap", "4px");
            m.rule(".brand",
                "gap", "7px");
            m.rule(".brand-logo",
                "width", "32px",
                "height", "32px");
            m.rule(".brand strong",
                "font-size", "17px",
                "letter-spacing", "2px");
            m.rule(".brand small",
                "font-size", "8px",
                "letter-spacing", ".3px");
            m.rule(".themes",
                "gap", "0");
            m.rule(".themes button",
                "width", "23px");
            m.rule("nav",
                "gap", "16px",
                "padding", "0 2px",
                "font-size", "13px");
            m.rule(".sheet",
                "margin", "14px 0",
                "padding", "16px");
            m.rule(".intro",
                "grid-template-columns", "minmax(0,1.3fr) minmax(0,.8fr)",
                "gap", "10px",
                "padding-bottom", "22px");
            m.rule(".intro h1",
                "font-size", "clamp(27px,7vw,37px)");
            m.rule(".intro p",
                "font-size", "13px");
            m.rule("figcaption",
                "font-size", "8px");
            m.rule(".product",
                "grid-template-columns", "30px minmax(0,1fr) auto",
                "gap", "8px");
            m.rule(".product h3",
                "font-size", "17px");
            m.rule(".product p",
                "font-size", "12px");
            m.rule(".more",
                "font-size", "11px");
            m.rule(".section-heading h2",
                "font-size", "21px");
            m.rule(".section-heading small",
                "white-space", "nowrap");
            m.rule(".stamp",
                "font-size", "11px");
            m.rule(".stamp small",
                "font-size", "9px");
            m.rule(".spec",
                "font-size", "13px");
        });
        css.media("(max-width:350px)", m -> {
            m.rule(".intro",
                "grid-template-columns", "1fr");
            m.rule("figure",
                "max-width", "150px");
            m.rule(".brand small",
                "display", "none");
            m.rule(".product",
                "grid-template-columns", "26px 1fr");
            m.rule(".more",
                "grid-column", "2");
            m.rule(".stamp",
                "grid-template-columns", "1fr");
            m.rule(".stamp>div+div",
                "border-left", "0",
                "border-top", "1px solid var(--line)",
                "padding-left", "0");
        });
        css.rule(".brand-logo", "flex-shrink", "0");
        css.rule(".product-description", "max-width", "720px");
        css.rule(".body-links", "display", "flex", "gap", "18px", "flex-wrap", "wrap", "margin-top", "18px");
        css.rule(".body-links a, .doc-link", "text-decoration", "underline", "text-underline-offset", "4px");
        css.rule(".doc-section", "margin-top", "26px");
        css.rule(".doc-section li", "margin-bottom", "8px");
        css.rule("pre", "white-space", "pre-wrap", "overflow-wrap", "anywhere", "background", "var(--panel)", "padding", "16px", "font-size", "13px");
        css.rule(".theme-label", "position", "absolute", "width", "1px", "height", "1px", "overflow", "hidden", "clip-path", "inset(50%)");
        css.rule(".themes button", "min-height", "32px");
        css.rule(".product h3 a", "overflow-wrap", "anywhere");
        css.rule(".product > div", "min-width", "0");
        css.rule(".footer-links", "display", "flex", "gap", "16px", "flex-wrap", "wrap");
        css.rule("figure img", "height", "auto");
        css.rule(".diagram-dark, .diagram-blue", "display", "none");
        css.rule(":root[data-theme=dark] .diagram-paper, :root[data-theme=blue] .diagram-paper", "display", "none");
        css.rule(":root[data-theme=dark] .diagram-dark, :root[data-theme=blue] .diagram-blue", "display", "block", "filter", "none");
        css.media("(max-width: 420px)", m -> {
            m.rule("header", "flex-wrap", "wrap");
            m.rule(".themes button", "width", "32px");
            m.rule(".footer-links", "gap", "10px");
        });
        css.rule("html","scrollbar-gutter","stable");
        css.rule(".wrap","min-height","100vh","display","flex","flex-direction","column");
        css.rule(".sheet","flex","1");
        css.rule(".sheet:before,.sheet:after","display","block","width","12px","height","12px","font-size","0","line-height","0","background","linear-gradient(var(--muted),var(--muted)) center / 12px 1px no-repeat,linear-gradient(var(--muted),var(--muted)) center / 1px 12px no-repeat","pointer-events","none");
        css.rule(".sheet:before","left","-6.5px","top","-6.5px");
        css.rule(".sheet:after","right","-6.5px","bottom","-6.5px");
        css.rule("header","view-transition-name","masthead");
        css.rule("nav","view-transition-name","navigation");
        css.rule("nav a","position","relative");
        css.rule("nav a[aria-current=page]","border-color","transparent");
        css.rule(".nav-indicator","position","absolute","height","2px","bottom","-2px","left","0","right","0","background","var(--accent)","view-transition-name","nav-indicator");
        css.rule(".themes","position","relative","--theme-step","36px");
        css.rule(".themes button[aria-pressed=true]:after","display","none");
        css.rule(".theme-indicator","position","absolute","height","2px","bottom","0","left","5px","width","18px","background","var(--accent)","pointer-events","none","transition","transform 250ms ease");
        css.rule(":root[data-theme=dark] .theme-indicator","transform","translateX(var(--theme-step))");
        css.rule(":root[data-theme=blue] .theme-indicator","transform","translateX(calc(2 * var(--theme-step)))");
        css.media("(max-width:520px)",m->m.rule(".themes","--theme-step","23px"));
        css.media("(max-width:420px)",m->m.rule(".themes","--theme-step","32px"));
        css.rule("body,.sheet,header,nav,a,button,p,small","transition","background-color 250ms ease,color 250ms ease,border-color 250ms ease");
        css.rule(".sheet","view-transition-name","drawing-sheet");
        css.rule("::view-transition-old(root),::view-transition-new(root),::view-transition-old(masthead),::view-transition-new(masthead),::view-transition-old(navigation),::view-transition-new(navigation)","animation-duration","1ms");
        css.rule("::view-transition-group(nav-indicator)","animation-duration","300ms");
        css.rule("::view-transition-old(drawing-sheet)","animation","sheet-away 300ms ease both");
        css.rule("::view-transition-new(drawing-sheet)","animation","sheet-in 300ms ease both");
        css.keyframes("sheet-away",f->f.rule("to","transform","translateX(-104%)","opacity","0"));
        css.keyframes("sheet-in",f->f.rule("from","transform","translateX(104%)","opacity","0"));
        css.keyframes("diagram-appear",f->f.rule("from","opacity","0").rule("to","opacity","1"));
        css.rule(".intro figure","animation","diagram-appear 700ms ease both");
        css.keyframes("sheet-away-back",f->f.rule("to","transform","translateX(104%)","opacity","0"));
        css.keyframes("sheet-in-back",f->f.rule("from","transform","translateX(-104%)","opacity","0"));
        css.rule(":root:active-view-transition-type(backwards)::view-transition-old(drawing-sheet)","animation","sheet-away-back 300ms ease both");
        css.rule(":root:active-view-transition-type(backwards)::view-transition-new(drawing-sheet)","animation","sheet-in-back 300ms ease both");
        css.rule(":root[data-seen=yes] .intro figure","animation","none");
        css.rule(":root[data-scale=small] .sheet h1","font-size","clamp(28px,5vw,56px)");
        css.rule(":root[data-scale=large] .sheet h1","font-size","clamp(38px,7vw,72px)");
        css.pageTransitions();
        css.rule(":root[data-grid=off]","--grid","transparent");
        css.rule(":root[data-grid=strong]","--grid","rgba(120,145,145,.13)");
        css.rule(":root[data-scale=small] .sheet","font-size","14px");
        css.rule(":root[data-scale=large] .sheet","font-size","19px");
        css.rule(":root[data-motion=off] *,:root[data-motion=off] *:before,:root[data-motion=off] *:after","animation-duration","0s","transition-duration","0s");
        css.rule(":root[data-motion=off]::view-transition-group(*),:root[data-motion=off]::view-transition-old(*),:root[data-motion=off]::view-transition-new(*)","animation-duration","0s");
        css.media("(prefers-reduced-motion: reduce)",m->{
            m.rule("*,*:before,*:after","animation-duration","0s","transition-duration","0s");
            m.rule("::view-transition-group(*),::view-transition-old(*),::view-transition-new(*)","animation-duration","0s");
        });
        css.rule(".action","display","inline-block","padding","10px 18px","background","var(--ink)","color","var(--bg)","border","1px solid var(--ink)","text-decoration","none");
        css.rule(".form-field","display","grid","gap","6px","margin","16px 0");
        css.rule(".form-field input,.form-field textarea,.form-field select","font","inherit","color","var(--ink)","background","var(--panel)","border","1px solid var(--line)","padding","10px","width","100%");
        css.rule(".choices","display","flex","flex-wrap","wrap","gap","12px","margin","12px 0");
        css.rule(".choices button","background","transparent","border","1px solid var(--line)","padding","8px 12px");
        css.rule(".choices button[aria-pressed=true]","border-color","var(--accent)","color","var(--accent)");
        css.rule(".drawing-stack","display","grid");
        css.rule(".drawing-stack img","grid-area","1 / 1","width","100%","height","auto");
        css.rule(".intro .drawing-layer","animation","diagram-appear 360ms ease both");
        css.rule(".intro .layer-1","animation-delay","150ms");
        css.rule(".intro .layer-2","animation-delay","320ms");
        css.rule(".intro .layer-3","animation-delay","490ms");
        css.rule(".intro figure:has(.drawing-stack)","animation","none");
        css.rule(":root[data-seen=yes] .drawing-layer,:root[data-motion=off] .drawing-layer","animation","none");
        css.media("(prefers-reduced-motion: reduce)",m->m.rule(".drawing-layer","animation","none"));
        css.rule(".product-intro figure","max-width","205px");
        css.rule(".product-intro figcaption","letter-spacing",".3px","font-size","9px");
        css.rule(".stamp-engine","font-size","11px","text-decoration","underline","text-underline-offset","3px");
        // Independent archive theme: no Astronika product map.
        // Phone layout: keep the complete text navigation and the same drawing sheet.
        css.media("(max-width:600px)", m -> {
            m.rule("html","scrollbar-gutter","auto");
            m.rule("body","font-size","16px","background-size","16px 16px");
            m.rule(".wrap","padding","0 14px","min-width","0");
            m.rule("header","display","grid","grid-template-columns","minmax(0,1fr) auto","gap","8px","padding","14px 0 8px");
            m.rule(".brand","min-width","0","gap","8px");
            m.rule(".brand-logo","width","36px","height","36px");
            m.rule(".brand strong","font-size","18px","letter-spacing","1.5px");
            m.rule(".brand small","display","block","font-size","8px","letter-spacing",".25px");
            m.rule(".themes","gap","0","--theme-step","44px");
            m.rule(".themes button","width","44px","height","44px","min-height","44px");
            m.rule(".themes button:before","inset","13px");
            m.rule(".theme-indicator","left","13px","bottom","2px","width","18px");
            m.rule("nav","display","grid","grid-template-columns","repeat(6,minmax(0,1fr))","gap","0","padding","0","font-size","14px");
            m.rule("nav a","grid-column","span 2","display","flex","align-items","center","justify-content","center","text-align","center","min-height","44px","padding","9px 3px","line-height","1.3","min-width","0");
            m.rule("nav a:nth-child(n+4)","grid-column","span 3");
            m.rule(".nav-indicator","bottom","0","left","8px","right","8px");
            m.rule(".sheet","min-width","0","margin","16px 0","padding","20px 16px","overflow-wrap","break-word");
            m.rule("h1,.intro h1","font-size","clamp(34px,9vw,44px)","letter-spacing","-1px","line-height","1.1");
            m.rule("h2,.section-heading h2","font-size","23px");
            m.rule(".intro","grid-template-columns","minmax(0,1fr)","gap","16px","padding-bottom","22px");
            m.rule(".intro p","font-size","inherit");
            m.rule(".intro figure,.product-intro figure","width","min(190px,75%)","max-width","190px","justify-self","center");
            m.rule("figcaption,.product-intro figcaption","font-size","10px","letter-spacing",".3px","text-align","center");
            m.rule(".section-heading","margin","24px 0 10px","gap","8px");
            m.rule(".section-heading small","font-size","9px","white-space","normal","text-align","right");
            m.rule(".product","grid-template-columns","30px minmax(0,1fr)","gap","3px 12px","padding","14px 0");
            m.rule(".product h3","font-size","19px");
            m.rule(".product p","font-size","14px");
            m.rule(".product .more","grid-column","2","min-height","44px","display","inline-flex","align-items","center","justify-self","start","font-size","14px");
            m.rule(".body-links","display","grid","grid-template-columns","minmax(0,1fr)","gap","0");
            m.rule(".body-links a,.action","min-height","44px","display","inline-flex","align-items","center");
            m.rule(".spec","font-size","inherit","margin","20px 0");
            m.rule(".spec div","grid-template-columns","minmax(0,1fr)","gap","4px","padding","10px 0");
            m.rule(".stamp","grid-template-columns","minmax(0,1fr)","font-size","12px","margin-top","24px");
            m.rule(".stamp small","font-size","10px");
            m.rule(".stamp>div+div","border-left","0","border-top","1px solid var(--line)","padding-left","0");
            m.rule("footer","flex-direction","column","align-items","flex-start","gap","4px","padding","0 2px 18px");
            m.rule(".footer-links","gap","4px 16px");
            m.rule(".footer-links a","display","inline-flex","align-items","center","min-height","44px");
            m.rule(".choices","gap","8px");
            m.rule(".choices button","min-height","44px","padding","8px 12px");
            m.rule(".connection-diagram,.diagram-scroll","min-width","0","max-width","100%");
            m.rule(".diagram-scroll","max-height","min(55vh,420px)","overflow","auto","border","1px solid var(--line)");
            m.rule("#technology .diagram-tools button","min-height","44px","min-width","44px","padding","8px 10px");
            m.rule("#technology .diagram-tools","gap","6px");
            m.rule(".diagram-node","touch-action","pan-x pan-y");
            m.rule("pre","padding","12px","font-size","12px");
        });
        css.media("(max-width:380px)", m -> {
            m.rule("header","grid-template-columns","minmax(0,1fr)","gap","0");
            m.rule(".themes","justify-self","end","margin-left","0");
            m.rule(".wrap","padding","0 12px");
            m.rule(".sheet","padding","18px 14px");
            m.rule("nav","font-size","13px");
        });
        return css;
    }
}
