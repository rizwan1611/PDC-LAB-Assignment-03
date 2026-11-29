import mpi.*;
import java.util.Arrays;

/**
 * Question 4: Scatters 16 integers across 4 ranks, doubles each element locally,
 * and gathers the transformed chunks back to the root process.
 */
public class ScatterGatherDouble {
    public static void main(String[] args) throws MPIException {
        MPI.Init(args);
        int rank = MPI.COMM_WORLD.Rank();
        int size = MPI.COMM_WORLD.Size();
        final int UNIT_SIZE = 4;
        final int ROOT = 0;

        if (size != 4) {
            if (rank == ROOT) {
                System.out.println("Error: Run with exactly 4 processes (-np 4).");
            }
            MPI.Finalize();
            return;
        }

        int[] sendData = new int[size * UNIT_SIZE];
        int[] gatheredResult = new int[size * UNIT_SIZE];
        int[] recvChunk = new int[UNIT_SIZE];

        if (rank == ROOT) {
            for (int i = 0; i < sendData.length; i++) {
                sendData[i] = i + 1;
            }
            System.out.println("Root initial dataset: " + Arrays.toString(sendData));
        }

        MPI.COMM_WORLD.Scatter(sendData, 0, UNIT_SIZE, MPI.INT,
                               recvChunk, 0, UNIT_SIZE, MPI.INT, ROOT);

        for (int i = 0; i < UNIT_SIZE; i++) {
            recvChunk[i] *= 2;
        }
        System.out.println("Rank " + rank + " doubled chunk: " + Arrays.toString(recvChunk));

        MPI.COMM_WORLD.Gather(recvChunk, 0, UNIT_SIZE, MPI.INT,
                              gatheredResult, 0, UNIT_SIZE, MPI.INT, ROOT);

        if (rank == ROOT) {
            System.out.println("Root gathered final result: " + Arrays.toString(gatheredResult));
        }
        MPI.Finalize();
    }
}