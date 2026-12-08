{\rtf1\ansi\ansicpg1252\cocoartf2868
\cocoatextscaling0\cocoaplatform0{\fonttbl\f0\fswiss\fcharset0 Helvetica;}
{\colortbl;\red255\green255\blue255;}
{\*\expandedcolortbl;;}
\margl1440\margr1440\vieww11520\viewh8400\viewkind0
\pard\tx720\tx1440\tx2160\tx2880\tx3600\tx4320\tx5040\tx5760\tx6480\tx7200\tx7920\tx8640\pardirnatural\partightenfactor0

\f0\fs24 \cf0 # Part C \'97 Justification of Proposed Design\
\
The proposed design improves on the original `ReservationProcessor` by\
addressing each deficiency identified in Part A.\
\
## Encapsulation\
\
The original exposed six public fields. In the new design, data lives in\
`Reservation`, `Facility`, and `Requester`, each of which controls its own\
state. Callers interact through behavior (e.g.,\
`ReservationPricing` computes cost) rather than by reaching into fields.\
\
## Single Responsibility\
\
Each CRC card has one clear job:\
- `Facility` and `Requester` model domain data.\
- `ReservationPricing` owns pricing and discount rules.\
- `ReservationConfirmation` builds output text.\
- `ReservationRepository` (and `FileReservationRepository`) own\
  persistence.\
- `NotificationService` (and `ConsoleNotificationService`) own\
  notification.\
- `ReservationProcessor` only coordinates.\
\
In the original, all of these were responsibilities of one class, so any\
change touched that class. Now a change to the file format affects only\
`FileReservationRepository`, and a change to the discount policy affects\
only `ReservationPricing`.\
\
## Polymorphism instead of conditionals\
\
The two `if/else` chains in the original are replaced by polymorphic\
collaborators. `Facility` provides its own rate, and `Requester` provides\
its own discount multiplier. New facility types or requester types are\
added as new classes without editing existing conditionals, satisfying the\
Open/Closed Principle. This directly removes the type-code smell\
identified in Part A.\
\
## Decoupled infrastructure\
\
The original hardcoded `new FileWriter("reservations.txt", true)` and\
`System.out`. The new design puts these behind the `ReservationRepository`\
and `NotificationService` interfaces, with `FileReservationRepository` and\
`ConsoleNotificationService` as implementations. The processor depends on\
the abstractions, not on specific I/O, so storage or notification can be\
swapped without touching business logic (Dependency Inversion).\
\
## Separated abstraction levels\
\
Pricing (domain logic) is now in `ReservationPricing`, while persistence\
and notification are in their own collaborators. This separates domain\
rules from infrastructure, so pricing can be tested without triggering\
file writes or console output \'97 fixing the mixed-abstraction and\
testability problems from Part A.\
\
## Better cohesion and reusability\
\
Each class is small and focused, so each piece can be reused and tested\
independently. `ReservationPricing` can be reused by any caller that needs\
a cost; `FileReservationRepository` can be replaced or reused elsewhere.\
The original offered no such reuse because everything was locked inside\
one method.\
\
## Domain-aligned model\
\
The new design introduces `Reservation`, `Facility`, and `Requester`,\
which reflect the actual problem domain. This makes the design easier to\
understand and extend as the university adds features, which was the\
stated goal of the evaluation.\
\
Overall, the CRC-based design preserves the original functionality while\
distributing responsibilities across cohesive, loosely coupled classes\
that are open to extension and easy to test.}