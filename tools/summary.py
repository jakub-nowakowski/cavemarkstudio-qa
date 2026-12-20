"""Prints a short summary of the last run (target/cucumber-reports/cucumber.json)."""
import json
import sys

sys.stdout.reconfigure(encoding="utf-8")
report = json.load(open("target/cucumber-reports/cucumber.json", encoding="utf-8"))
passed = failed = 0
times = []
for feature in report:
    for scenario in feature["elements"]:
        if scenario["type"] != "scenario":
            continue
        results = scenario["steps"] + scenario.get("after", [])
        times.append((sum(r["result"].get("duration", 0) for r in results) / 1e9, scenario["name"]))
        broken = [r for r in results if r["result"]["status"] != "passed"]
        if not broken:
            passed += 1
            continue
        failed += 1
        step = broken[0]
        error = step["result"].get("error_message", step["result"]["status"]).split("\n")[0][:220]
        print(f"FAIL {feature['name']} / {scenario['name']}\n     {step.get('name', 'hook')}\n     {error}")
print(f"PASSED {passed}, FAILED {failed}")
if "--slow" in sys.argv:
    for seconds, name in sorted(times, reverse=True)[:8]:
        print(f"{seconds:6.1f} s  {name}")
