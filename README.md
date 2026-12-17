# Java LLD Practice

Start with one small library problem and demonstrate your solution from `main`.

## 01 Library Catalog

Build a catalog that stores books. Each book has an integer ID and a title.

- Add a book to the catalog.
- Reject an existing ID and keep the original book.
- Find a book by ID. Report `Book not found` when the ID is missing.

| Action | Expected result |
| --- | --- |
| Add `101`, `Java Basics` | Book added |
| Add `102`, `LLD Guide` | Book added |
| Add `101`, `Another Title` | Duplicate ID rejected |
| Find `101` | `Java Basics` |
| Find `999` | `Book not found` |
