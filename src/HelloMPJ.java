import mpi.*;

public class HelloMPJ {
    public static void main(String[] args) throws MPIException {
        MPI.Init(args);
        int rank = MPI.COMM_WORLD.Rank();
        int size = MPI.COMM_WORLD.Size();
        System.out.println("Hello from MPJ Process Rank " + rank + " of " + size);
        MPI.Finalize();
    }
}
