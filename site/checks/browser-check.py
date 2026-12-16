from pathlib import Path
from http.server import SimpleHTTPRequestHandler, ThreadingHTTPServer
from functools import partial
from threading import Thread
from playwright.sync_api import sync_playwright
import sys

root=Path(sys.argv[1]).resolve()
server=ThreadingHTTPServer(("127.0.0.1",0),partial(SimpleHTTPRequestHandler,directory=root))
Thread(target=server.serve_forever,daemon=True).start()
base=f"http://127.0.0.1:{server.server_port}/"
pages=sorted(root.rglob("*.html"))
representative=[root/"index.html",root/"readme/index.html",root/"search/index.html",root/"settings/index.html",root/"history/index.html"]
for needle in ("code-sheet","pdf-placeholder","diagram-preview","sortable-batches","reader"):
    candidate=next((p for p in pages if needle in p.read_text(encoding="utf-8")),None)
    if candidate and candidate not in representative:representative.append(candidate)
try:
    with sync_playwright() as pw:
        browser=pw.chromium.launch()
        for width in (320,360,390,430,600,768,1024,1920):
            context=browser.new_context(viewport={"width":width,"height":844},is_mobile=width<=600,has_touch=width<=600)
            page=context.new_page()
            errors=[]
            page.on("pageerror",lambda e:errors.append(str(e)))
            for path in (pages if width==320 else representative):
                url=base+path.relative_to(root).as_posix()
                response=page.goto(url,wait_until="domcontentloaded")
                assert response and response.ok,url
                page.evaluate("document.fonts.ready")
                assert page.locator("main h1").is_visible(),url
                dimensions=page.evaluate("({scroll:document.documentElement.scrollWidth,client:document.documentElement.clientWidth})")
                assert dimensions["scroll"]<=dimensions["client"]+1,(width,url,dimensions)
                if width<=600:
                    for target in page.locator("nav a,.themes button").all():
                        b=target.bounding_box()
                        assert b and b["height"]>=43.5 and b["width"]>=43.5,(width,url,b)
            page.goto(base+"settings/index.html")
            page.get_by_role("button",name="Синька",exact=True).click()
            assert page.locator("html").get_attribute("data-theme")=="blue"
            page.get_by_role("button",name="Усиленная",exact=True).click()
            assert page.locator("html").get_attribute("data-grid")=="strong"
            page.get_by_role("button",name="Компактная",exact=True).click()
            assert page.locator("html").get_attribute("data-density")=="compact"
            page.goto(base+"search/index.html")
            assert page.locator("html").get_attribute("data-theme")=="blue"
            assert page.locator("html").get_attribute("data-density")=="compact"
            page.locator("#catalog-query").fill("07.12.2026")
            assert page.locator("[data-search]:visible").count()>0
            page.locator("#catalog-query").fill("UNMATCHABLE-123456")
            assert page.locator("[data-search]:visible").count()==0
            assert not errors,errors
            context.close()
            print(f"PASS {width}px")
        browser.close()
finally:
    server.shutdown()
    server.server_close()
