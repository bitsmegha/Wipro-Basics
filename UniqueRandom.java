import java.util.Random;

public class UniqueRandom {
    public static void main(String[] args) {
        int[] A = new int[9];
        Random rand = new Random();

        for (int i = 0; i < A.length; i++) {
            int num;
            boolean duplicate;

            do {
                num = rand.nextInt(90) + 10; // Generates 10 to 99
                duplicate = false;

                for (int j = 0; j < i; j++) {
                    if (A[j] == num) {
                        duplicate = true;
                        break;
                    }
                }
            } while (duplicate);

            A[i] = num;
        }

        System.out.println("Unique Random Numbers:");
        for (int n : A) {
            System.out.print(n + " ");
        }
    }
}
