# Question 3: MPI Lifecycle, Communicators & Ping-Pong Messaging

## 1. Three-Stage MPI Lifecycle & Six Core Routines
- Initialization: MPI_INIT, MPI_COMM_SIZE, MPI_COMM_RANK.
- Communication: Blocking MPI_SEND and MPI_RECV.
- Finalization: MPI_FINALIZE.

## 2. Point-to-Point vs. Collective & Predefined Communicators
- Point-to-point connects two processes; collective operations involve all ranks.
- Explained MPI_COMM_WORLD, MPI_COMM_SELF, and MPI_COMM_NULL.

## 3. Ping-Pong Execution Logic
- Process 0 and Process 1 iteratively exchange and increment a counter from 0 to 10.
