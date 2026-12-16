from html.parser import HTMLParser
from pathlib import Path
from urllib.parse import urlsplit, unquote
import sys

root = Path(sys.argv[1]).resolve()

class Links(HTMLParser):
    def __init__(self):
        super().__init__()
        self.links = []
    def handle_starttag(self, tag, attrs):
        self.links.extend(value for key, value in attrs if key in ("href", "src") and value)

pages = list(root.rglob("*.html"))
assert len(pages) > 10, "No archive pages"
errors = []
for page in pages:
    parser = Links()
    parser.feed(page.read_text(encoding="utf-8"))
    for link in parser.links:
        url = urlsplit(link)
        if url.scheme or url.netloc or not url.path:
            continue
        target = (page.parent / unquote(url.path)).resolve()
        if not target.is_relative_to(root) or not target.is_file():
            errors.append(f"{page.relative_to(root)}: {link}")
assert not errors, "\n".join(errors)
assert not (root / "tools").exists()
assert not (root / ".github").exists()
assert not (root / ".linotype-engine").exists()
assert (root / ".nojekyll").is_file()
print(f"Verified {len(pages)} HTML pages and local links")
