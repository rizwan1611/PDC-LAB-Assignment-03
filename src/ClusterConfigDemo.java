import mpi.*;
import java.util.Arrays;

public class ClusterConfigDemo {
    public static void main(String[] args) throws MPIException {
        String[] userArgs = MPI.Init(args);
        int rank = MPI.COMM_WORLD.Rank();
        int size = MPI.COMM_WORLD.Size();
        long maxHeapMB = Runtime.getRuntime().maxMemory() / (1024 * 1024);
