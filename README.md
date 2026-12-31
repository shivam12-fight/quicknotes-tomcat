# QuickNotes

A small notes application built with Java Servlets and JSP for Apache Tomcat.

## Requirements

- Java 17 or newer
- Maven 3.8+
- Apache Tomcat 9

## Build

From the project directory, run:

```powershell
mvn clean package
```

The deployable WAR is created at `target/quicknotes-tomcat.war`.

## Deploy to Tomcat

Copy `target/quicknotes-tomcat.war` into Tomcat's `webapps` directory and start
Tomcat. Open `http://localhost:8080/quicknotes-tomcat/`.

The app supports adding and deleting notes. Notes are held in memory, so they
are shared by users of this application and are cleared when Tomcat restarts.