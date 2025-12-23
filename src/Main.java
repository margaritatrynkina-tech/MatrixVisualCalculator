//import java.util.Scanner;
//
//
//public class MatrixCalculator {
//    private static Scanner scanner = new Scanner(System.in);
//    public static void main(String[] args) {
//
//        System.out.println("КАЛЬКУЛЯТОР МАТРИЦ");
//
//        while (true) {
//            showMenu();
//            int choice = getIntInput("Выберите операцию: ");
//
//            switch (choice) {
//                case 1 -> addMatrices();
//                case 2 -> subtractMatrices();
//                case 3 -> multiplyMatrices();
//                case 4 -> multiplyByScalar();
//                case 5 -> calculateDeterminant();
//                //case 6 -> calculateInverse();
//                case 0 -> {
//                    System.out.println("До свидания!");
//                    return;
//                }
//                default -> System.out.println("Неверный выбор");
//            }
//            System.out.println();
//        }
//    }
//
//    private static void showMenu() {
//        System.out.println("1. Сложение матриц");
//        System.out.println("2. Вычитание матриц");
//        System.out.println("3. Умножение матриц");
//        System.out.println("4. Умножение на скаляр");
//        System.out.println("5. Определитель матрицы");
////        System.out.println("6. Обратная матрица");
//        System.out.println("0. Выход");
//    }
//
//    // Основные методы будут добавлены ниже
//    // Ввод целого числа
//    private static int getIntInput(String message) {
//        System.out.print(message);
//        while (!scanner.hasNextInt()) {
//            System.out.print("Введите целое число: ");
//            scanner.next();
//        }
//        return scanner.nextInt();
//    }
//
//    // Ввод вещественного числа
//    private static double getDoubleInput(String message) {
//        System.out.print(message);
//        while (!scanner.hasNextDouble()) {
//            System.out.print("Введите число: ");
//            scanner.next();
//        }
//        return scanner.nextDouble();
//    }
//
//    // Создание матрицы
//    private static double[][] createMatrix(int rows, int cols) {
//        double[][] matrix = new double[rows][cols];
//        System.out.println("Введите элементы матрицы:");
//        for (int i = 0; i < rows; i++) {
//            for (int j = 0; j < cols; j++) {
//                matrix[i][j] = getDoubleInput("Элемент [" + (i+1) + "][" + (j+1) + "]: ");
//            }
//        }
//        return matrix;
//    }
//
//    // Вывод матрицы
//    private static void printMatrix(double[][] matrix) {
//        for (double[] row : matrix) {
//            for (double element : row) {
//                System.out.printf("%8.2f", element);
//            }
//            System.out.println();
//        }
//    }
//
//    // Проверка совместимости для сложения/вычитания
//    private static boolean areMatricesCompatibleForAddSub(double[][] A, double[][] B) {
//        return A.length == B.length && A[0].length == B[0].length;
//    }
//
//    // Проверка совместимости для умножения
//    private static boolean areMatricesCompatibleForMultiply(double[][] A, double[][] B) {
//        return A[0].length == B.length;
//    }
//    private static void addMatrices() {
//        System.out.println("\n=== СЛОЖЕНИЕ МАТРИЦ ===");
//        int rows = getIntInput("Количество строк: ");
//        int cols = getIntInput("Количество столбцов: ");
//
//        System.out.println("Матрица A:");
//        double[][] A = createMatrix(rows, cols);
//
//        System.out.println("Матрица B:");
//        double[][] B = createMatrix(rows, cols);
//
//        if (!areMatricesCompatibleForAddSub(A, B)) {
//            System.out.println("Матрицы должны быть одного размера");
//            return;
//        }
//
//        double[][] result = new double[rows][cols];
//        for (int i = 0; i < rows; i++) {
//            for (int j = 0; j < cols; j++) {
//                result[i][j] = A[i][j] + B[i][j];
//            }
//        }
//
//        System.out.println("\nРезультат A + B:");
//        printMatrix(result);
//    }
//    private static void subtractMatrices() {
//        System.out.println("\n=== ВЫЧИТАНИЕ МАТРИЦ ===");
//        int rows = getIntInput("Количество строк: ");
//        int cols = getIntInput("Количество столбцов: ");
//
//        System.out.println("Матрица A:");
//        double[][] A = createMatrix(rows, cols);
//
//        System.out.println("Матрица B:");
//        double[][] B = createMatrix(rows, cols);
//
//        if (!areMatricesCompatibleForAddSub(A, B)) {
//            System.out.println("Матрицы должны быть одного размера");
//            return;
//        }
//
//        double[][] result = new double[rows][cols];
//        for (int i = 0; i < rows; i++) {
//            for (int j = 0; j < cols; j++) {
//                result[i][j] = A[i][j] - B[i][j];
//            }
//        }
//
//        System.out.println("\nРезультат A - B:");
//        printMatrix(result);
//    }
//    private static void multiplyMatrices() {
//        System.out.println("\n=== УМНОЖЕНИЕ МАТРИЦ ===");
//        int rowsA = getIntInput("Строк матрицы A: ");
//        int colsA = getIntInput("Столбцов матрицы A: ");
//        int rowsB = getIntInput("Строк матрицы B: ");
//        int colsB = getIntInput("Столбцов матрицы B: ");
//
//        if (colsA != rowsB) {
//            System.out.println("Число столбцов A должно равняться числу строк B, число строк - числу столбцов");
//            return;
//        }
//
//        System.out.println("Матрица A:");
//        double[][] A = createMatrix(rowsA, colsA);
//
//        System.out.println("Матрица B:");
//        double[][] B = createMatrix(rowsB, colsB);
//
//        double[][] result = new double[rowsA][colsB];
//        for (int i = 0; i < rowsA; i++) {
//            for (int j = 0; j < colsB; j++) {
//                for (int k = 0; k < colsA; k++) {
//                    result[i][j] += A[i][k] * B[k][j];
//                }
//            }
//        }
//
//        System.out.println("\nРезультат A × B:");
//        printMatrix(result);
//    }
//    private static void multiplyByScalar() {
//        System.out.println("\n=== УМНОЖЕНИЕ НА СКАЛЯР ===");
//        int rows = getIntInput("Количество строк: ");
//        int cols = getIntInput("Количество столбцов: ");
//
//        System.out.println("Матрица:");
//        double[][] matrix = createMatrix(rows, cols);
//        double scalar = getDoubleInput("Скаляр: ");
//
//        double[][] result = new double[rows][cols];
//        for (int i = 0; i < rows; i++) {
//            for (int j = 0; j < cols; j++) {
//                result[i][j] = matrix[i][j] * scalar;
//            }
//        }
//
//        System.out.println("\nРезультат умножения на " + scalar + ":");
//        printMatrix(result);
//    }
//
//    private static void calculateDeterminant() {
//        System.out.println("\n=== ОПРЕДЕЛИТЕЛЬ МАТРИЦЫ ===");
//        int size = getIntInput("Размер матрицы: ");
//
//        if (size != 2 && size != 3) {
//            System.out.println("Поддерживаются только матрицы 2x2 и 3x3");
//            return;
//        }
//
//        double[][] matrix = createMatrix(size, size);
//        double determinant;
//
//        if (size == 2) {
//            determinant = matrix[0][0] * matrix[1][1] - matrix[0][1] * matrix[1][0];
//        } else {
//            determinant = matrix[0][0] * (matrix[1][1] * matrix[2][2] - matrix[1][2] * matrix[2][1])
//                    - matrix[0][1] * (matrix[1][0] * matrix[2][2] - matrix[1][2] * matrix[2][0])
//                    + matrix[0][2] * (matrix[1][0] * matrix[2][1] - matrix[1][1] * matrix[2][0]);
//        }
//
//        System.out.printf("\nОпределитель матрицы: %.2f\n", determinant);
//    }