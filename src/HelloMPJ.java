import mpi.*;

/**
 * Question 1: Verifies MPJ Express multicore setup, processor name, and timing.
 */
public class HelloMPJ {
    public static void main(String[] args) throws MPIException {
        MPI.Init(args);
        double startTime = MPI.Wtime();
        int rank = MPI.COMM_WORLD.Rank();
        int size = MPI.COMM_WORLD.Size();
        String host = MPI.Get_processor_name();
        System.out.println("Hello from MPJ Process Rank " + rank + " of " + size + " on host " + host);
        double elapsedMs = (MPI.Wtime() - startTime) * 1000.0;
        if (rank == 0) { System.out.printf("Root execution time: %.3f ms%n", elapsedMs); }
        MPI.Finalize();
    }
}
