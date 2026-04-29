import java.util.Scanner;

public class N1 {
    public static void main(String[] args) {
        int N = 9;
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите количество строк -> ");
        int R = Integer.parseInt(scanner.nextLine());
        System.out.print("Введите количество столбцов -> ");
        int C = Integer.parseInt(scanner.nextLine());
        int[][] array = new int[R][C];

        for (int i = R-1; i >= 0; i--){
            if ((R-1-i)%2==0) {
                for (int j = C-1; j >= 0; j--) {
                    array[i][j] = N++;
                }
            } else {
                for (int j = 0; j < C; j++) {
                    array[i][j] = N++;
                }
            }

        }

        System.out.println();
        for (int i = 0; i < R; i++) {
            for (int j = 0; j < C; j++) {
                System.out.print(array[i][j]);
                if (j < C - 1) {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}