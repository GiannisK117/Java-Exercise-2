import java.util.Scanner;

import java.util.Arrays;

class Main {

    public static void main(String[] args) {

        int hnumber, rnumber;
        Scanner sc = new Scanner(System.in);

        String horseNames[];
        int horseSpeed[];
        int horsePoints[];
        int results[][];

        do {
            System.out.println("Type the number of horses (>= 3): ");
            hnumber = sc.nextInt();
        } while (hnumber < 3);

        do {
            System.out.println("Type the number of races (>= 3): ");
            rnumber = sc.nextInt();
        } while (rnumber < 3);

        horseNames = new String[hnumber];
        horseSpeed = new int[hnumber];
        horsePoints = new int[hnumber];
        results = new int[hnumber][rnumber];

        for (int i = 0; i < horsePoints.length; i++) {
            horsePoints[i] = 0;
        }

        for (int i = 0; i < hnumber; i++) {

            sc.nextLine(); // keybuffer problem
            do {
                System.out.println("Type the name of the horse no (" + (i + 1) + "/" + hnumber + "): ");
                horseNames[i] = sc.nextLine();
            } while (horseNames[i].length() < 2);

            do {
                System.out.println("Type the average speed (km/h) of the horse no " + (i + 1) + "/" + hnumber + "): ");
                horseSpeed[i] = sc.nextInt();
            } while (horseSpeed[i] <= 0);
        }

        System.out.println("\nraces starting\n");

        for (int i = 0; i < rnumber; i++) {
            for (int j = 0; j < hnumber; j++) {
                System.out.println("------------------- race " + (j + 1));
                do {
                    System.out.println("Type the participation time (seconds) of horse " + horseNames[j] + " for the "
                            + (i + 1) + " race: ");
                    results[i][j] = sc.nextInt();
                } while (results[i][j] <= 0);
            }
        }

        for (int r = 0; r < rnumber; r++) {
            int temp[] = results[r];
            Arrays.sort(temp); // sort each row (races)
            for (int i = 0; i < rnumber; i++) {
                for (int j = 0; j < hnumber; j++) {
                    if (temp[0] == results[i][j]) {
                        horsePoints[j] += 10;

                    } else if (temp[1] == results[i][j]) {

                        horsePoints[j] += 7;

                    } else if (temp[2] == results[i][j]) {

                        horsePoints[j] += 5;

                    }
                }

            }

            System.out.println("\nRESULTS\n");
            System.out.println("Race " + (r + 1) + ": ");
            System.out.println("Horse " + horseNames[r] + " has " + temp[r] + " points.");
        }
    }
}
