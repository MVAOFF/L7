import java.util.Scanner;

public class N2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите размерность матрицы -> ");
        int V = Integer.parseInt(scanner.nextLine()); // Ввод размерности
        int[][] array = new int[V][V];
        String[] arrays;

        for (int i = 0; i != V; i++) {
            String text = (scanner.nextLine()) + " "; // Ввод строки
            arrays = text.split(" ");
            for (int j = 0; j != V; j++) {
                int space = text.indexOf(' ');

                if (arrays.length < V) { // Обработка недостаточного ввода
                    System.out.println("Please, try again");
                    j--;
                    text = (scanner.nextLine()) + " ";
                    arrays = text.split(" ");
                    continue;
                }
                String number = text.substring(0, space); // Число, которое обрабатываем
                text = text.substring(space + 1); // Удаление обработанной части
                array[i][j] = Integer.parseInt(number);
            }
        }
        for (int j = 0; j != V; j++) {
            int answer = array[0][j];
            for (int i = 1; i != V; i++) {
                answer = answer - array[i][j];
            }
            System.out.println(answer);
        }
    }
}