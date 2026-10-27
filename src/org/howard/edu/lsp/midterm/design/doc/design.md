# CRC Cards

## Class: Student
**Responsibilities:** Store student ID, name, email.
**Collaborators:** Registration, NotificationService

## Class: Course
**Responsibilities:** Store course code, credit hours, tuition rate.
**Collaborators:** Registration, TuitionCalculator

## Class: Registration
**Responsibilities:** Link a Student to a Course; record timestamp.
**Collaborators:** Student, Course

## Class: TuitionCalculator
**Responsibilities:** Calculate tuition for a Student/Course pair.
**Collaborators:** Course

## Class: RegistrationRepository
**Responsibilities:** Persist and retrieve Registrations.
**Collaborators:** Registration

## Class: NotificationService
**Responsibilities:** Send confirmation messages to a Student.
**Collaborators:** Student

## Class: RegistrationService
**Responsibilities:** Orchestrate the full registration workflow.
**Collaborators:** Registration, TuitionCalculator, RegistrationRepository, NotificationService
