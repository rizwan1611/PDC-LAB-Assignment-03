import mpi.*;
import java.util.Arrays;

/**
 * Question 4: Collective Scatter & Gather data doubling with checksum validation.
 */
public class ScatterGatherDouble {
    public static void main(String[] args) throws MPIException {
        MPI.Init(args);
        int rank = MPI.COMM_WORLD.Rank();
        int size = MPI.COMM_WORLD.Size();
        final int UNIT_SIZE = 4;
        final int ROOT = 0;
        if (size != 4) {
            if (rank == ROOT) { System.out.println("Error: Run with exactly 4 processes (-np 4)."); }
            MPI.Finalize();
            return;
        }
        int[] sendData = new int[size * UNIT_SIZE];
        int[] gatheredResult = new int[size * UNIT_SIZE];
        int[] recvChunk = new int[UNIT_SIZE];
        int initialSum = 0;
        if (rank == ROOT) {
            for (int i = 0; i < sendData.length; i++) {
                sendData[i] = i + 1;
                initialSum += sendData[i];
            }
            System.out.println("Root initial dataset: " + Arrays.toString(sendData) + " (Sum: " + initialSum + ")");
        }
        double t0 = MPI.Wtime();
        MPI.COMM_WORLD.Scatter(sendData, 0, UNIT_SIZE, MPI.INT, recvChunk, 0, UNIT_SIZE, MPI.INT, ROOT);
        for (int i = 0; i < UNIT_SIZE; i++) { recvChunk[i] *= 2; }
        System.out.println("Rank " + rank + " doubled chunk: " + Arrays.toString(recvChunk));
        MPI.COMM_WORLD.Gather(recvChunk, 0, UNIT_SIZE, MPI.INT, gatheredResult, 0, UNIT_SIZE, MPI.INT, ROOT);
        double elapsedMs = (MPI.Wtime() - t0) * 1000.0;
        if (rank == ROOT) {
            int gatheredSum = Arrays.stream(gatheredResult).sum();
            System.out.println("Root gathered final result: " + Arrays.toString(gatheredResult) + " (Sum: " + gatheredSum + ", Verified: " + (gatheredSum == initialSum * 2) + ")");
            System.out.printf("Collective Scatter-Compute-Gather completed in %.3f ms%n", elapsedMs);
        }
        MPI.Finalize();
    }
}
