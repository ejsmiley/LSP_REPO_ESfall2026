{\rtf1\ansi\ansicpg1252\cocoartf2868
\cocoatextscaling0\cocoaplatform0{\fonttbl\f0\fswiss\fcharset0 Helvetica;}
{\colortbl;\red255\green255\blue255;}
{\*\expandedcolortbl;;}
\margl1440\margr1440\vieww11520\viewh8400\viewkind0
\pard\tx720\tx1440\tx2160\tx2880\tx3600\tx4320\tx5040\tx5760\tx6480\tx7200\tx7920\tx8640\pardirnatural\partightenfactor0

\f0\fs24 \cf0 # Part A \'97 Object-Oriented Design Evaluation\
\
The `ReservationProcessor` class is a single "god class" that does\
everything: it stores the request data, computes the price, applies a\
discount, prints a confirmation, writes to a file, and "sends" an email.\
This violates several core object-oriented design principles.\
\
## 1. No encapsulation (public fields)\
\
All six fields (`requesterName`, `requesterEmail`, `facilityName`,\
`facilityType`, `requesterType`, `hours`) are `public`. Any other class can\
read or change them at any time, so the object has no control over its own\
state and no invariant can be protected. For example, `hours` could be set\
to a negative value after construction, and `facilityType` could be set to\
a value that `processReservation()` cannot handle. Encapsulation is the\
foundation of OO design, and it is entirely absent here.\
\
## 2. Single Responsibility Principle violation\
\
The class has many unrelated reasons to change:\
- pricing logic (hourly rates),\
- discount logic (requester type),\
- confirmation output (printing),\
- persistence (writing to `reservations.txt`),\
- notification (the "Sending confirmation" line),\
- timestamping.\
\
A change to the file format, the discount policy, or the notification\
method all force edits to the same class. Each of these is a separate\
responsibility and should live in a separate class.\
\
## 3. Hardcoded conditional logic instead of polymorphism\
\
Facility pricing is chosen by an `if/else if` chain on `facilityType`, and\
the discount is chosen by another chain on `requesterType`. This is the\
classic "conditional on type code" smell. Adding a new facility type or a\
new requester type means editing these methods again, which violates the\
Open/Closed Principle. A better design would model facility types and\
requester types as objects with their own pricing/discount behavior, so\
new types are added by adding classes rather than editing conditionals.\
\
## 4. Hardcoded, coupled infrastructure\
\
The class writes directly to `new FileWriter("reservations.txt", true)`\
and prints to `System.out`. The persistence location, the file format, and\
the output channel are all baked into the business logic. This tightly\
couples reservation processing to specific I/O mechanisms, making the\
class hard to test and hard to change (e.g., switching to a database or a\
different output format). These should be separate collaborator objects\
behind interfaces.\
\
## 5. Mixed levels of abstraction\
\
Pricing (a domain rule) sits in the same method as file writing and console\
printing (infrastructure concerns). Mixing domain logic with I/O in one\
method makes the code hard to read, reuse, and test, because the domain\
logic cannot be exercised without triggering the side effects.\
\
## 6. Poor cohesion and low reusability\
\
Because everything is in one method, no part of it can be reused\
independently. The pricing rule cannot be reused without also writing a\
file; the notification cannot be reused without also printing a\
confirmation. A well-designed set of small, focused classes would let each\
piece be reused and tested on its own.\
\
## 7. Weak model \'97 data and behavior are separated badly\
\
The class is both a data holder (the six public fields) and the processor.\
There is no `Reservation` value object, no `Facility` abstraction, and no\
`Requester` abstraction, even though the domain clearly has these concepts.\
The design does not reflect the problem domain, which makes it harder to\
extend as the university's needs grow.}