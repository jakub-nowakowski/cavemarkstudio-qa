# Test report, 20 December 2026

Automated run against https://cavemarkstudio.com, desktop Chrome and a 390 × 844 phone emulation.

| Area | Passed | Failed (known issues) |
|---|---|---|
| Blog demo "Dziennik Olivii" | 6 | 0 |
| CaveMarkStudio website | 37 | 0 |
| Closed community demo "Klika" | 11 | 1 |
| Mobile app demo "Rumianek" | 7 | 0 |
| Nursery website demo "Bąbelik" | 9 | 1 |
| Product configurator demo "BOXWERK" | 12 | 2 |
| Shop demo PULSAR | 28 | 1 |
| **Total** | **110** | **5** |

All 110 regression scenarios passed. The 5 failures are the open bugs described in [BUGS.md](BUGS.md).

**Retest of fixes, the same day, local copy with fixes:** 115 passed, 0 failed, including all five bugs and one new
scenario (KLIKA-12). The live-only 404 scenario was not part of this run.

**Do the tests catch bugs?** Before this run, eight faults were put into a separate local copy of the website
(wrong free delivery threshold, courier price, LED price, unescaped HTML in a post, skipped invitation code check,
missing image, broken menu link, removed guard). Seven of them were caught. The eighth, a removed guard in the Klika challenge, changed nothing a user could see, so its scenario rightly passed.

**Not done yet:** manual cases without automation, real phones, Safari and Firefox.
