# Translating iTube

User-facing phone strings live in:

- `smarttubetv/src/stmobile/res/values/strings_mobile.xml` (English)
- `smarttubetv/src/stmobile/res/values/strings_settings.xml` (English settings)
- `smarttubetv/src/stmobile/res/values-*/` (localized translations)
- `common/src/main/res/values-*/strings.xml` (shared strings)

## Guidelines

- Keep **iTube**, **YouTube**, **SponsorBlock**, **DeArrow**, and **Return YouTube Dislike** unchanged.
- Preserve format placeholders such as `%1$s` and `%2$d`, and keep `%%` escaped as a literal percent sign.
- Use `<plurals>` and `getQuantityString` for counts, and mark non-translatable technical strings with `translatable="false"`.
- Verify string formatting and placeholder integrity locally with:

```sh
./gradlew :smarttubetv:lintStmobileDebug -PtranslationLint
```
