# Campus Service Request Manager (CSRMS)

<img src="src/icons/CSRMS_LOGO.png" alt="CSRMS logo" width="270">

A Java desktop application developed for the Object-Oriented Programming course at the University of Nicosia. CSRMS provides a graphical interface for submitting and managing campus service requests.

## Features

- Submit room booking, equipment loan and technical support requests.
- Search requests by ID, type or status.
- Add notes to requests.
- View, cancel and update requests through administrator mode.
- Navigate the application through a Swing interface with custom icons.

## Technologies and design

Java 25, Java Swing and AWT. The project demonstrates encapsulation, inheritance, abstraction and polymorphism through an abstract service request class, specialized request types, a management interface and enums.

[View the UML class diagram](docs/class-diagram.png).

## Run the application

Install Java 25 or later. Download [CSRMS.jar](dist/CSRMS.jar) and launch it with:

```bash
java -jar CSRMS.jar
```

The demonstration administrator password is `1234`. This is a local educational prototype with a hard-coded password.

## Build from source

Import the `src` directory as an Eclipse Java 25 project, preserving the package and icon directories. Run `csrms.CSRMS_GUI` as a Java application.

## Academic context

University of Nicosia · BSc Computer Science · Object-Oriented Programming (Java).
