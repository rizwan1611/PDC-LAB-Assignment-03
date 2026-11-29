import mpi.*;
import java.util.Arrays;

public class ClusterConfigDemo {
    public static void main(String[] args) throws MPIException {
        String[] userArgs = MPI.Init(args);
        int rank = MPI.COMM_WORLD.Rank();
        int size = MPI.COMM_WORLD.Size();
        long maxHeapMB = Runtime.getRuntime().maxMemory() / (1024 * 1024);
        System.out.println("Rank " + rank + "/" + size + " | Max JVM Heap: " + maxHeapMB + " MB | User Args: " + Arrays.toString(userArgs));
        MPI.Finalize();
    }
}
