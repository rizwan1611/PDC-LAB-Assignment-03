import mpi.*;
import java.util.Arrays;

/**
 * Question 2: Verifies niodev cluster execution, JVM heap metrics, and CLI args.
 */
public class ClusterConfigDemo {
    public static void main(String[] args) throws MPIException {
        String[] userArgs = MPI.Init(args);
        int rank = MPI.COMM_WORLD.Rank();
        int size = MPI.COMM_WORLD.Size();
        String node = MPI.Get_processor_name();
