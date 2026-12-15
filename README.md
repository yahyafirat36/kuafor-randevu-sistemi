# Hair Salon Appointment System

A Java Swing desktop app for managing appointments at a hair salon. Enter the customer's name, date, time, staff member and service to book an appointment. Selected appointments can be cancelled and moved to a cancellation history, and two bookings at the same date and time are blocked. The interface is in Turkish.

## Classes

- `kisi` (person): abstract base class for `musteri` (customer) and `calisan` (staff member)
- `Hizmet` (service): implements the `Ucretlendirilebilir` (billable) interface
- `Randevu` (appointment): links a customer, a staff member and a service
- `MainGUI`: the user interface and entry point

## Getting started

The source files are saved in Windows-1254 (Turkish) encoding.

```bash
cd kuaför
javac -encoding windows-1254 -d out *.java
java -cp out kuaför.MainGUI
```

In Eclipse, import the project and run the `MainGUI` class.

## Tech stack

Java, Swing, object-oriented design (inheritance, abstract classes, interfaces)
