#!/usr/bin/env python3
"""Rules checked on every push. Run it yourself before pushing: python3 tools/check_rules.py"""
import os, re, subprocess, sys

errors = []
props = {}
for line in open("part.properties", encoding="utf-8"):
    if "=" in line and not line.strip().startswith("#"):
        k, v = line.split("=", 1)
        props[k.strip()] = v.strip()
code = props.get("code", "").lower()
sid = props.get("studentId", "")
if os.environ.get("GITHUB_REPOSITORY", "").endswith("/NovaLabPart"):
    print("Template repository: nothing to check.")
    sys.exit(0)
if not re.fullmatch(r"[a-z]{2}\d", code):
    errors.append("part.properties: code must be your part code in lower case, for example tb2.")
if not re.fullmatch(r"[A-Za-z]{2}\d{6}", sid) or sid == "SE000000":
    errors.append("part.properties: studentId must be your student id, for example SE180123.")

# Core files must stay exactly as in the template (the first commit of the repo).
root = subprocess.run(["git", "rev-list", "--max-parents=0", "HEAD"], capture_output=True, text=True).stdout.split()
CORE = ("src/java/lab/core/", "web/core/", "web/login.jsp", "web/css/", "web/WEB-INF/web.xml", "sql/000_core_create.sql",
        "src/java/lab/ex/", "web/ex/", "docs/ex/", "tools/", ".github/", "lib/")
# nbproject/ and build.xml are not checked: NetBeans rewrites them when the project is opened on another machine.
if root:
    changed = subprocess.run(["git", "diff", "--name-only", root[-1], "HEAD"], capture_output=True, text=True).stdout.split()
    for f in changed:
        if f.startswith(CORE):
            errors.append(f"{f}: core file changed. Restore it; ask the lecturer if the core needs a fix.")

def files(folder, ext):
    out = []
    for d, _, names in os.walk(folder):
        out += [os.path.join(d, n) for n in names if n.endswith(ext)]
    return out

for f in files(f"src/java/lab/{code}", ".java") if code else []:
    text = open(f, encoding="utf-8", errors="ignore").read()
    if "createStatement(" in text:
        errors.append(f"{f}: use PreparedStatement, not createStatement.")
    for i, line in enumerate(text.splitlines(), 1):
        if re.search(r"(SELECT|INSERT|UPDATE|DELETE)\b", line, re.I) and re.search(r'"\s*\+\s*[A-Za-z_(]', line):
            errors.append(f"{f}:{i}: SQL built by joining strings; use ? parameters.")
    if "DriverManager.getConnection" in text:
        errors.append(f"{f}: get connections only through lab.core.util.DBUtil.")
    if re.search(r"javax\.mail|smtp", text, re.I):
        errors.append(f"{f}: sending e-mail is not allowed; use NotificationService.")
    if re.search(r'password\s*=\s*"[^"]+"', text, re.I):
        errors.append(f"{f}: password written in code.")

prefix = code.upper() + "_"
for f in [x for x in files("sql", ".sql") if os.path.basename(x).startswith(code + "_")] if code else []:
    text = open(f, encoding="utf-8", errors="ignore").read()
    for name in re.findall(r"CREATE\s+TABLE\s+\[?(\w+)", text, re.I):
        if not name.upper().startswith(prefix):
            errors.append(f"{f}: table {name} must start with {prefix}.")
    for verb, name in re.findall(r"(ALTER|DROP|DELETE\s+FROM|UPDATE)\s+(?:TABLE\s+)?\[?(\w+)", text, re.I):
        if name.upper().startswith("CORE_"):
            errors.append(f"{f}: {verb} on core table {name} is not allowed.")

if errors:
    print("Rule check failed:")
    for e in errors:
        print("  -", e)
    sys.exit(1)
print(f"Rule check passed for part {code.upper()} of {sid}.")
