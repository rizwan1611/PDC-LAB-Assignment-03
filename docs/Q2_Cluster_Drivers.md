# Question 2: Cluster Execution, Drivers, Native JNI & Daemons

## 1. Communication Device Drivers
- niodev: Pure Java NIO TCP sockets.
- hybdev: Shared memory intra-node + niodev inter-node.
- native: JNI wrapper delegating to native C/C++ MPI libraries.
