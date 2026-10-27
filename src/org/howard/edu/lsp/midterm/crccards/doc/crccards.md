#CRC Collaboration explanation

Library collaborates with Book because Library must coordinate borrowing and
returning operations: it locates a Book by ISBN and delegates the actual
state change to the Book via `borrowBook()` and `returnBook()`. Book does
not collaborate with Library because Book only maintains its own data and
availability state; it has no responsibility for knowing which collection
holds it, so the dependency is one-directional. Library enforces the
three-book borrowing limit because that limit is a collection-level
business rule: a single Book has no way to know how many other books are
currently borrowed, so the rule can only be enforced by the class that
maintains the collection of books.
