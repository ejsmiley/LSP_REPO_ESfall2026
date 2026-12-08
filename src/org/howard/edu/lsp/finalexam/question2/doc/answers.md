{\rtf1\ansi\ansicpg1252\cocoartf2868
\cocoatextscaling0\cocoaplatform0{\fonttbl\f0\fswiss\fcharset0 Helvetica;}
{\colortbl;\red255\green255\blue255;}
{\*\expandedcolortbl;;}
\margl1440\margr1440\vieww11520\viewh8400\viewkind0
\pard\tx720\tx1440\tx2160\tx2880\tx3600\tx4320\tx5040\tx5760\tx6480\tx7200\tx7920\tx8640\pardirnatural\partightenfactor0

\f0\fs24 \cf0 # Question 2 \'97 Object-Oriented Design and Refactoring\
\
## Part C \'97 Design Explanation and Justification\
\
### Patterns Used (2 points)\
\
I used two patterns: **Factory Method** and **Singleton**.\
\
**Factory Method (document creation).**\
- `DocumentCreator` is the abstract creator. It declares the factory\
  method `createDocument()`.\
- `PdfDocumentCreator`, `WordDocumentCreator`, and `TextDocumentCreator`\
  are concrete creators. Each overrides `createDocument()` to return its\
  own `Document`.\
- `DocumentGenerator` uses a `DocumentCreator` but never decides which\
  document type to build. The type decision is made by choosing the\
  creator.\
- There is no `if/else` on document type anywhere in the generation path.\
\
**Singleton (shared registry).**\
- `DocumentRegistry` has a private constructor and a single static\
  instance returned by `getInstance()`.\
- Every generator calls `DocumentRegistry.getInstance()`, so all of them\
  share one count.\
- Outside code cannot create another registry, because the constructor\
  is private.\
\
### Design Justification (2 points)\
\
- **Separates creation from use.** `DocumentGenerator` only calls\
  `creator.generate()`; it does not know how a document is built. In the\
  original, generation and type selection were tangled in one `if/else`.\
- **Open for extension.** Adding a document type means adding one\
  `DocumentCreator` subclass. No existing creator and no `generate()`\
  method changes.\
- **One shared count.** The Singleton guarantees exactly one registry,\
  which fixes the original bug where each generator had its own registry\
  and showed a separate count.\
- **Accurate counting.** `DocumentCreator.generate()` records the document\
  only after `createDocument()` succeeds, so each success counts exactly\
  once and failures do not count.\
\
### How They Work Together (1 point)\
\
`DocumentGenerator` depends on the abstract `DocumentCreator` (Factory\
Method) and on the singleton `DocumentRegistry` only through\
`getInstance()`. The factory controls *what* is created; the singleton\
controls *where the count lives*. Because the registry is global and the\
creators are independent, any number of generators share one accurate\
count while each generator stays focused on one document type.\
\
## Part D \'97 Requirements Evolution\
\
To add **HTML** and **CSV** formats:\
\
**Add:**\
- `HtmlDocumentCreator extends DocumentCreator` \'97 overrides\
  `createDocument()` to return `new Document("Generating HTML document")`.\
- `CsvDocumentCreator extends DocumentCreator` \'97 overrides\
  `createDocument()` to return `new Document("Generating CSV document")`.\
\
**Modify:**\
- Nothing in the existing classes. `DocumentCreator`,\
  `DocumentGenerator`, `Document`, and `DocumentRegistry` stay the same.\
\
**Shared registry stays shared:**\
- The new creators inherit `generate()`, which already calls\
  `DocumentRegistry.getInstance().recordDocument()`. So HTML and CSV\
  documents automatically use the same application-wide count. No change\
  to `DocumentRegistry` is needed.\
\
**Tests to add:**\
- One test per new creator verifying its message.\
- Extend the count test to include the new formats.\
\
This shows the design is easy to extend: new formats are new creator\
classes, and the singleton keeps the single shared count without change.}