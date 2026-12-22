# CaveMarkStudio QA

Manual and automated tests of [cavemarkstudio.com](https://cavemarkstudio.com) and every demo published on it.

**Java 17+ · Selenium 4 · Cucumber (Gherkin) · JUnit 5 · Maven**

| Product | Tests | What is covered |
|---|---|---|
| Website | `website.feature` | pages, menu, offer tiles, links, 404, phone layout |
| Dziennik Olivii (blog) | `blog.feature` | list, reading order, wrong addresses |
| PULSAR (shop) | `shop.feature` | catalogue, prices, cart, delivery costs, order form |
| Klika (community) | `community.feature` | joining, posts, stickers, challenge, profile |
| Bąbelik (nursery) | `nursery.feature` | content, navigation, contact form |
| BOXWERK (configurator) | `configurator.feature` | price, area, lead time, drawing, enquiry |
| Rumianek (mobile app) | `mobile-app.feature` | first start, search, cart, order, accessibility, emergency screen |
| Legal and privacy | `legal.feature` | terms, privacy policy, no Google requests before a click, security headers, HTTPS |

- Manual test cases (in Polish): [manual/TESTY-MANUALNE.md](manual/TESTY-MANUALNE.md)
- Bug log: [manual/BUGS.md](manual/BUGS.md)
- Last run: [manual/TEST-REPORT.md](manual/TEST-REPORT.md)

A manual case and its automated scenario share one number, e.g. `SHOP-10` and `@SHOP-10`.

## Run

You need a JDK 17 or newer and Chrome. Maven is downloaded by the wrapper.

```bash
./mvnw test                                             # everything except known issues
./mvnw test "-Dcucumber.filter.tags=@smoke"             # quick check
./mvnw test "-Dcucumber.filter.tags=@shop"              # one product
./mvnw test "-Dcucumber.filter.tags=@SHOP-10"           # one case
./mvnw test "-Dheadless=false" "-Dthreads=1"            # watch the browser
./mvnw test "-DbaseUrl=http://localhost:8770"           # another copy of the website
```

On Windows use `.\mvnw.cmd`. In IntelliJ IDEA pick a ready configuration from the Run menu.
The report with screenshots of failures is in `target/cucumber-reports/cucumber.html`.

## Rules

- Each scenario starts with a clean browser and does not depend on another one.
- Only made-up data goes into forms. Demos send nothing and take no payments.
- Two threads by default, because the tests run against a live website on shared hosting.
- A confirmed bug gets an entry in `BUGS.md` and a scenario tagged `@known-issue`, which fails until the bug is fixed.
- Customer accounts and everything behind a login are out of scope of this public repository.
