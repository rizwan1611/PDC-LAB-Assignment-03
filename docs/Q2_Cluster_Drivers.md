# Question 2: Cluster Execution, Drivers, Native JNI & Daemons

## 1. Communication Device Drivers
- niodev: Pure Java NIO TCP sockets.
- hybdev: Shared memory intra-node + niodev inter-node.
- native: JNI wrapper delegating to native C/C++ MPI libraries.

## 2. Compiling nativempjdev.dll in Visual Studio
- Created x64 Dynamic Library (.dll) project, added JNI C/H files, configured JDK and MS-MPI include/lib directories, linked msmpi.lib, and deployed to MPJ_HOME/lib.

## 3. Cluster Daemon Administration
- Managed daemons using mpjboot machines, mpjinfo, mpjclean machines, and mpjhalt machines.

## 4. JVM Memory, CLI Arguments, and Logging
- Passed -Xmx/-Xms heap options via mpjrun, parsed user args from MPI.Init(args), and enabled DEBUG logging in scripts, log4j.properties, and wrapper.conf.
