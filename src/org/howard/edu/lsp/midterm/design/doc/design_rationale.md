# Evolving Requirements and Design Rationale

**Two storage options:** `RegistrationRepository` becomes an interface with `FileRegistrationRepository` and `DatabaseRegistrationRepository` implementations. `RegistrationService` depends on the interface, so the deployment environment picks the implementation without touching domain code.

**Two notification channels:** `NotificationService` becomes an interface with `EmailNotificationService` and `SmsNotificationService` implementations. `RegistrationService` depends on the interface, not the concrete channel.

**Key decision:** `RegistrationService` owns the orchestration responsibility (when to calculate, persist, and notify). This is important because orchestration is the only responsibility that spans all collaborators, and keeping it out of `Registration` lets `Registration` stay a passive value object. The choice of which repository and which notification channel is a deployment concern, not a domain concern, so it belongs on `RegistrationService`.

**CRC changes:** `RegistrationRepository` and `NotificationService` become interfaces with two implementations each; `Registration` drops persistence/notification responsibilities; `RegistrationService` is added as the orchestrator.
