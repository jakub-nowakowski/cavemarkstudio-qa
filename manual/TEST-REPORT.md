# Test report, 20 December 2026

Automated run against https://cavemarkstudio.com, desktop Chrome and a 390 × 844 phone emulation.

| Area | Passed | Failed |
|---|---|---|
| Blog demo "Dziennik Olivii" | 6 | 0 |
| CaveMarkStudio website | 37 | 0 |
| Closed community demo "Klika" | 13 | 0 |
| Mobile app demo "Rumianek" | 7 | 0 |
| Nursery website demo "Bąbelik" | 10 | 0 |
| Product configurator demo "BOXWERK" | 14 | 0 |
| Shop demo PULSAR | 29 | 0 |
| **Total** | **116** | **0** |

The first run that day found five bugs (110 passed, 5 failed). They were fixed, uploaded and retested; see [BUGS.md](BUGS.md).

**Do the tests catch bugs?** Before the first run, eight faults were put into a separate local copy of the website
(wrong free delivery threshold, courier price, LED price, unescaped HTML in a post, skipped invitation code check,
missing image, broken menu link, removed guard). Seven of them were caught. The eighth, a removed guard in the Klika challenge, changed nothing a user could see, so its scenario rightly passed.

**Not done yet:** manual cases without automation, real phones, Safari and Firefox.
