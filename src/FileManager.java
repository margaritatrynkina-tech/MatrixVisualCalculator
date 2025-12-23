import java.io.*;
import java.util.*;

public class FileManager {

    // Сохранение матрицы в файл
    public static void saveMatrixToFile(double[][] matrix, String filename) throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            writer.println(matrix.length + " " + matrix[0].length);
            for (double[] row : matrix) {
                for (int j = 0; j < row.length; j++) {
                    writer.print(row[j]);
                    if (j < row.length - 1) writer.print(" ");
                }
                writer.println();
            }
        }
    }

    // Загрузка матрицы из файла
    public static double[][] loadMatrixFromFile(String filename) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String firstLine = reader.readLine();
            if (firstLine == null) {
                throw new IOException("Файл пуст");
            }

            if (firstLine.trim().matches("\\d+\\s+\\d+")) {
                String[] dimensions = firstLine.trim().split("\\s+");
                int rows = Integer.parseInt(dimensions[0]);
                int cols = Integer.parseInt(dimensions[1]);

                return readMatrix(reader, rows, cols);
            }
            else {
                // Возвращаемся к началу файла
                return loadMatrixAutoDetect(filename);
            }
        }
    }

    private static double[][] loadMatrixAutoDetect(String filename) throws IOException {
        List<double[]> rowsList = new ArrayList<>();
        int maxCols = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;

            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue; // Пропускаем пустые строки

                // Разбиваем строку на числа (поддерживаем разные разделители)
                String[] tokens = line.split("\\s+|,\\s*|;\\s*|\\|\\s*");
                double[] row = new double[tokens.length];

                for (int i = 0; i < tokens.length; i++) {
                    try {
                        row[i] = Double.parseDouble(tokens[i].replace(",", "."));
                    } catch (NumberFormatException e) {
                        row[i] = 0; // Заменяем нечисловые значения на 0
                    }
                }

                rowsList.add(row);
                maxCols = Math.max(maxCols, tokens.length);
            }
        }

        // Создаем матрицу
        int rows = rowsList.size();
        double[][] matrix = new double[rows][maxCols];

        for (int i = 0; i < rows; i++) {
            double[] row = rowsList.get(i);
            // Копируем только если row.length > 0
            if (row.length > 0) {
                System.arraycopy(row, 0, matrix[i], 0, Math.min(row.length, maxCols));
            }
        }

        return matrix;
    }

    private static double[][] readMatrix(BufferedReader reader, int rows, int cols) throws IOException {
        double[][] matrix = new double[rows][cols];

        for (int i = 0; i < rows; i++) {
            String line = reader.readLine();
            if (line == null) {
                throw new IOException("Недостаточно строк в файле");
            }

            String[] values = line.trim().split("\\s+|,\\s*");
            for (int j = 0; j < Math.min(cols, values.length); j++) {
                try {
                    matrix[i][j] = Double.parseDouble(values[j].replace(",", "."));
                } catch (NumberFormatException e) {
                    matrix[i][j] = 0; // Заменяем нечисловые значения на 0
                }
            }
        }

        return matrix;
    }

    // Сохранение обоих матриц
    public static void saveMatricesToFile(double[][] matrixA, double[][] matrixB,
                                          String filename) throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            // Сохраняем матрицу A
            writer.println("MATRIX_A");
            writer.println(matrixA.length + " " + matrixA[0].length);
            writeMatrix(writer, matrixA);

            // Сохраняем матрицу B
            writer.println("MATRIX_B");
            writer.println(matrixB.length + " " + matrixB[0].length);
            writeMatrix(writer, matrixB);
        }
    }

    private static void writeMatrix(PrintWriter writer, double[][] matrix) {
        for (double[] row : matrix) {
            for (int j = 0; j < row.length; j++) {
                writer.print(String.format(Locale.US, "%.4f", row[j]));
                if (j < row.length - 1) writer.print(" ");
            }
            writer.println();
        }
    }
}