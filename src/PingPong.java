import mpi.*;

/**
 * Question 3: Point-to-point Ping-Pong counter (0 to 10) with round-trip timing.
 */
public class PingPong {
    public static void main(String[] args) throws MPIException {
        MPI.Init(args);
        int rank = MPI.COMM_WORLD.Rank();
        int size = MPI.COMM_WORLD.Size();
        if (size != 2) {
            if (rank == 0) { System.out.println("Error: PingPong requires exactly 2 processes (-np 2)."); }
            MPI.Finalize();
            return;
        }
        int[] counter = new int[] { 0 };
        final int LIMIT = 10;
        final int TAG = 100;
        double startTime = MPI.Wtime();
        while (counter[0] < LIMIT) {
            if (rank == 0) {
                MPI.COMM_WORLD.Send(counter, 0, 1, MPI.INT, 1, TAG);
                System.out.println("Process 0 sent counter = " + counter[0] + " to Process 1");
                MPI.COMM_WORLD.Recv(counter, 0, 1, MPI.INT, 1, TAG);
                System.out.println("Process 0 received counter = " + counter[0] + " from Process 1");
            } else if (rank == 1) {
                MPI.COMM_WORLD.Recv(counter, 0, 1, MPI.INT, 0, TAG);
                counter[0] += 1;
                System.out.println("Process 1 incremented counter to " + counter[0] + " and sending back");
                MPI.COMM_WORLD.Send(counter, 0, 1, MPI.INT, 0, TAG);
            }
        }
        double totalMs = (MPI.Wtime() - startTime) * 1000.0;
        if (rank == 0) {
            System.out.printf("Threshold of %d reached in %.3f ms (Avg RTT: %.3f ms). Terminating cleanly.%n", LIMIT, totalMs, totalMs / LIMIT);
        }
        MPI.Finalize();
    }
}
