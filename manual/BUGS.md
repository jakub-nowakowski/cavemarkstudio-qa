# Known issues

All five are in demos, none of them blocks a visitor.

**Status, 20 December 2026: fixed and retested on a local copy, not yet uploaded to the live website.**
The scenarios keep the `@known-issue` tag, and fail against the live website, until the upload.

| ID | Product | Severity | Steps | Expected | Actual | Test |
|---|---|---|---|---|---|---|
| BUG-01 | PULSAR | Minor | Put a product in the cart, fill in the order form, type only spaces as the name, place the order | The form asks for a name | Order is accepted and the page thanks "Marku", a placeholder name | SHOP-16 |
| BUG-02 | Klika | Minor | Create a profile with the nickname of an existing member, "Zuza" | The nickname is refused | Profile is created; two people are marked "(Ty)" in the group | KLIKA-10 |
| BUG-03 | Bąbelik | Medium | Send the contact form empty, without consent | The form asks for data and consent | Empty form is accepted | BABEL-04 |
| BUG-04 | BOXWERK | Minor | One module on each floor, tick "Taras na dachu" | The terrace cannot be ticked | It is ticked, while the summary says "brak" | BOX-06 |
| BUG-05 | BOXWERK | Cosmetic | Look at the area below the drawing | "14,6 m²" | "14,6 M²" (capital letters forced by the style) | BOX-07 |
