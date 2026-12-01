import mpi.*;

/**
 * Question 1: Verifies MPJ Express multicore setup, processor name, and timing.
 */
public class HelloMPJ {
    public static void main(String[] args) throws MPIException {
        MPI.Init(args);
        double startTime = MPI.Wtime();
