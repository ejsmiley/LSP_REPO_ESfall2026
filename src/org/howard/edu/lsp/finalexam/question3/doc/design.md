{\rtf1\ansi\ansicpg1252\cocoartf2868
\cocoatextscaling0\cocoaplatform0{\fonttbl\f0\fswiss\fcharset0 Helvetica;}
{\colortbl;\red255\green255\blue255;}
{\*\expandedcolortbl;;}
\margl1440\margr1440\vieww11520\viewh8400\viewkind0
\pard\tx720\tx1440\tx2160\tx2880\tx3600\tx4320\tx5040\tx5760\tx6480\tx7200\tx7920\tx8640\pardirnatural\partightenfactor0

\f0\fs24 \cf0 # Part B \'97 Proposed Improved Design Using CRC Cards\
\
The redesign introduces small, focused classes. Each CRC card lists the\
class, its responsibilities, and its collaborators.\
\
---\
\
**Class:** Reservation\
\
**Responsibilities:**\
- Hold the reservation data: requester, facility, hours.\
- Know its own total cost (delegating rate and discount to collaborators).\
- Provide the data needed for confirmation, persistence, and notification.\
\
**Collaborators:** Facility, Requester\
\
---\
\
**Class:** Facility\
\
**Responsibilities:**\
- Represent a facility and its type.\
- Provide its hourly rate.\
- Be extendable to new facility types without changing callers.\
\
**Collaborators:** (none)\
\
---\
\
**Class:** Requester\
\
**Responsibilities:**\
- Represent the requester: name, email, type.\
- Provide the discount multiplier for its type.\
\
**Collaborators:** (none)\
\
---\
\
**Class:** ReservationPricing\
\
**Responsibilities:**\
- Compute the total cost of a reservation from hours, facility rate, and\
  requester discount.\
- Apply the discount policy consistently.\
\
**Collaborators:** Reservation, Facility, Requester\
\
---\
\
**Class:** ReservationConfirmation\
\
**Responsibilities:**\
- Build the confirmation text for a reservation (requester, facility,\
  hours, total).\
\
**Collaborators:** Reservation\
\
---\
\
**Class:** ReservationRepository\
\
**Responsibilities:**\
- Persist a reservation record.\
- Hide the storage mechanism (file, database, etc.) from callers.\
\
**Collaborators:** Reservation\
\
---\
\
**Class:** FileReservationRepository\
\
**Responsibilities:**\
- Implement ReservationRepository by appending to `reservations.txt`\
  in the existing CSV-like format.\
\
**Collaborators:** Reservation\
\
---\
\
**Class:** NotificationService\
\
**Responsibilities:**\
- Notify the requester that a reservation is confirmed.\
- Hide the notification channel from callers.\
\
**Collaborators:** Requester\
\
---\
\
**Class:** ConsoleNotificationService\
\
**Responsibilities:**\
- Implement NotificationService by printing the confirmation message to\
  the console.\
\
**Collaborators:** Requester\
\
---\
\
**Class:** ReservationProcessor\
\
**Responsibilities:**\
- Coordinate the reservation workflow: price it, build the confirmation,\
  persist it, and notify the requester.\
- Delegate each step to the appropriate collaborator.\
- Provide the current timestamp for the record.\
\
**Collaborators:** Reservation, ReservationPricing,\
ReservationConfirmation, ReservationRepository, NotificationService}