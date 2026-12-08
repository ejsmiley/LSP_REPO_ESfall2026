{\rtf1\ansi\ansicpg1252\cocoartf2868
\cocoatextscaling0\cocoaplatform0{\fonttbl\f0\fswiss\fcharset0 Helvetica;}
{\colortbl;\red255\green255\blue255;}
{\*\expandedcolortbl;;}
\margl1440\margr1440\vieww11520\viewh8400\viewkind0
\pard\tx720\tx1440\tx2160\tx2880\tx3600\tx4320\tx5040\tx5760\tx6480\tx7200\tx7920\tx8640\pardirnatural\partightenfactor0

\f0\fs24 \cf0 # Question 1 \'97 Object-Oriented Design and Refactoring\
\
## Part C \'97 Design Explanation and Justification\
\
### A. Pattern Identification\
\
I used the **Strategy** pattern.\
\
- `PaymentStrategy` is the interface. It has one method,\
  `processPayment(double amount)`.\
- `CreditCardPaymentStrategy`, `PayPalPaymentStrategy`, and\
  `BankTransferPaymentStrategy` are the concrete strategies. Each one\
  handles a single payment method.\
- `PaymentProcessor` is the context. It holds a `PaymentStrategy` field\
  and its `processPayment()` method just calls\
  `strategy.processPayment(amount)`.\
\
The client picks a behavior at runtime with `setPaymentType(String)`,\
which sets the strategy field. That is why the same `PaymentProcessor`\
object can switch payment types. The `processPayment()` method has no\
if/else on payment type \'97 the only string comparison is in\
`setPaymentType()`.\
\
### B. Design Justification\
\
I chose Strategy because the assignment needs interchangeable payment\
behaviors that can be picked at runtime, and new behaviors must be\
addable without changing the old ones. That is exactly what Strategy is\
for.\
\
How it improves the original:\
\
- **No type conditional in processPayment().** It is now one delegation\
  line. Selection logic moved to `setPaymentType()`.\
- **Each behavior is separate.** Each payment message is in its own\
  class, so changing one cannot break the others.\
- **Runtime switching works.** One `PaymentProcessor` instance can switch\
  types using `setPaymentType()`. The tests\
  `testSwitchingPaymentTypes` and `testSwitchBackToOriginalPaymentType`\
  check this.\
- **Easy to extend.** A new payment method means a new strategy class\
  plus one branch in `setPaymentType()`. Existing strategies and\
  `processPayment()` do not change.\
- **Behavior is preserved.** Each strategy returns the exact original\
  message. `"$" + amount` keeps the original number formatting, including\
  `$0.0` and `$-10.0`, and no amount validation was added.\
\
## Part D \'97 Requirements Evolution\
\
To add **Apple Pay** and **Google Pay**:\
\
**Add:**\
- `ApplePayPaymentStrategy implements PaymentStrategy`\
- `GooglePayPaymentStrategy implements PaymentStrategy`\
\
**Modify:**\
- `PaymentProcessor.setPaymentType(String)` \'97 add branches for\
  `"APPLEPAY"` and `"GOOGLEPAY"`.\
\
**Do not change:**\
- `PaymentStrategy` interface\
- The three existing strategy classes\
- `PaymentProcessor.processPayment(double)`\
\
**Tests to add:**\
- One test per new strategy.\
- Update the switching/case-insensitivity tests to include the new names.\
\
So only the selection mapping and the new strategy classes change, which\
shows the Strategy pattern makes the design easy to extend.}