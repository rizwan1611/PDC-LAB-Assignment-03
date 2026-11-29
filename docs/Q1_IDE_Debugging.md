# Question 1: IDE Setup & Multicore/Remote Debugging

## 1. System Prerequisites & Plugin Installation
- Configured JDK 1.8 and MPJ_HOME environment variables.
- Copied MPJ Debugger JAR into Eclipse plugins directory and launched as Administrator.

## 2. Project Build Path & Multicore Configuration
- Linked mpj.jar to Classpath.
- Configured MPJ Express Application with -np 4 and -dev multicore.

## 3. Local JDWP Debugging Workflow
- Enabled debug port 8000 under MPJ Parameters.
- Inspected individual process threads using Step Into, Step Over, and Step Return.
