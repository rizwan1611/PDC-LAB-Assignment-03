# MPJ Express Parallel & Distributed Computing Assignment

## Overview
Implementation and documentation of MPJ Express setup, cluster administration, point-to-point messaging, and collective operations.

## Environment
- JDK: Eclipse Adoptium JDK 1.8 (8u512)
- Framework: MPJ Express v0.44
- IDE: Eclipse IDE with MPJ Debugger Plugin

## Project Structure
- src/: Java MPI programs
- config/: Cluster host configuration
- docs/: Technical write-ups
- screenshots/: Execution evidence

## Performance & Integrity Enhancements
- Added \MPI.Wtime()\ latency measurements across Q1, Q3, and Q4.
- Added hostname discovery (\MPI.Get_processor_name()\) and root checksum verification in Q4.
