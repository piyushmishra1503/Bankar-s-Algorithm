import java.util.*;

public class BankersAlgorithm {

    static int n = 5; // Number of processes
    static int m = 3; // Number of resources (Machines)

    public static void main(String[] args) {

        // Allocation Matrix
        int allocation[][] = {
            {0, 1, 0},
            {2, 0, 0},
            {3, 0, 2},
            {2, 1, 1},
            {0, 0, 2}
        };

        // Maximum Matrix
        int max[][] = {
            {7, 5, 3},
            {3, 2, 2},
            {9, 0, 2},
            {2, 2, 2},
            {4, 3, 3}
        };

        // Available Resources
        int available[] = {3, 3, 2};

        int need[][] = new int[n][m];

        // Calculate Need Matrix
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                need[i][j] = max[i][j] - allocation[i][j];
            }
        }

        // Print Need Matrix
        System.out.println("Need Matrix:");
        for (int i = 0; i < n; i++) {
            System.out.println(Arrays.toString(need[i]));
        }

        // Safety Algorithm
        boolean finish[] = new boolean[n];
        int safeSeq[] = new int[n];
        int work[] = Arrays.copyOf(available, m);

        int count = 0;

        while (count < n) {
            boolean found = false;

            for (int i = 0; i < n; i++) {
                if (!finish[i]) {

                    int j;
                    for (j = 0; j < m; j++) {
                        if (need[i][j] > work[j])
                            break;
                    }

                    if (j == m) {
                        for (int k = 0; k < m; k++) {
                            work[k] += allocation[i][k];
                        }

                        safeSeq[count++] = i;
                        finish[i] = true;
                        found = true;
                    }
                }
            }

            if (!found) {
                System.out.println("System is NOT in safe state!");
                return;
            }
        }

        // Print Safe Sequence
        System.out.println("\nSystem is in SAFE state.");
        System.out.print("Safe Sequence: ");

        for (int i = 0; i < n; i++) {
            System.out.print("P" + safeSeq[i]);
            if (i != n - 1)
                System.out.print(" -> ");
        }
    }
}
