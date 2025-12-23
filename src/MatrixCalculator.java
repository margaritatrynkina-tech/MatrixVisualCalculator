//import java.util.Scanner;
//import javax.swing.*;
////import javax.swing.border.EmptyBorder;
////import javax.swing.border.TitledBorder;
////import javax.swing.table.DefaultTableModel;
////
////import java.awt.*;
////import java.awt.event.ActionEvent;
////import java.awt.event.ActionListener;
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
//
////    private static void calculateInverse() {
////        System.out.println("\n=== ОБРАТНАЯ МАТРИЦА ===");
////
////        double[][] matrix = createMatrix(2, 2);
////        double determinant = matrix[0][0] * matrix[1][1] - matrix[0][1] * matrix[1][0];
////
////        if (determinant == 0) {
////            System.out.println("Обратной матрицы не существует (определитель = 0)");
////            return;
////        }
////
////        double[][] inverse = new double[2][2];
////        inverse[0][0] = matrix[1][1] / determinant;
////        inverse[0][1] = -matrix[0][1] / determinant;
////        inverse[1][0] = -matrix[1][0] / determinant;
////        inverse[1][1] = matrix[0][0] / determinant;
////
////        System.out.println("\nОбратная матрица:");
////        printMatrix(inverse);
////    }
////
//}




//import java.io.*;
//import java.util.*;
//import java.awt.datatransfer.*;
//import javax.swing.JFileChooser;
//import javax.swing.*;//создание окон и кнопок
//import javax.swing.border.*;//рамки и границы компонентов
//import java.awt.*;//основная графическая библиотека
//import java.awt.event.*;//обработка событий
//import java.awt.geom.*;//2д графика
//import java.text.DecimalFormat;//формирование чисел
//
//public class MatrixVisualCalculator extends JFrame {
//    // Основные компоненты интерфейса
//    private JTabbedPane tabbedPane;//панель с вкладками
//    private JPanel inputPanel;
//    private JPanel resultPanel;
//    private JPanel visualizationPanel;//графики
//
//    // Поля для матриц
//    private JTextField[][] matrixAFields;
//    private JTextField[][] matrixBFields;
//    private JTextField[][] resultFields;
//    private JTextField scalarField;//ввод числа
//
//    // Элементы управления
//    private JComboBox<String> operationComboBox;//список операций
//    private JSpinner rowsASpinner, colsASpinner, rowsBSpinner, colsBSpinner;//стрелочки спинеры
//    private JTextArea explanationArea;//пояснения
//
//    private DrawingPanel drawingPanel;//графики
//
//    // Цвета для визуального оформления
//    private final Color MATRIX_A_COLOR = new Color(70, 130, 180);
//    private final Color MATRIX_B_COLOR = new Color(220, 20, 60);
//    private final Color RESULT_COLOR = new Color(34, 139, 34);
//
//    public MatrixVisualCalculator() {
//        initializeUI();//инициализация пользовательского интерфейса
//        setupEventListeners();//настраивает обработчики соьытий
//    }
//
//    //интерфейс
//    private void initializeUI() {
//        setTitle("КАЛЬКУЛЯТОР МАТРИЦ");
//        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//        setSize(1200, 800);
//        setLocationRelativeTo(null);//размещение по центру
//
//        ImageIcon icon = new ImageIcon("converted_image (1).png");//иконка
//        setIconImage(icon.getImage());//иконка
//
//        // Основная панель с вкладками
//        tabbedPane = new JTabbedPane();
//
//        // Вкладка операций
//        JPanel operationsPanel = createOperationsPanel();
//        tabbedPane.addTab("Операции", operationsPanel);
//
//        // Вкладка визуализации
//        visualizationPanel = createVisualizationPanel();
//        tabbedPane.addTab("Визуализация", visualizationPanel);
//
//        add(tabbedPane);//добавление на главное окно панель с вкладками
//
//        // Инициализация с матрицами 2x2
//        updateMatrixInputs(2, 2, 2, 2);
//    }
//
//    //поанель операций
//    private JPanel createOperationsPanel() {
//        JPanel panel = new JPanel(new BorderLayout(10, 10));
//        panel.setBorder(new EmptyBorder(10, 10, 10, 10));//отступы
//
//        // Панель ввода
//        inputPanel = createInputPanel();
//        panel.add(inputPanel, BorderLayout.NORTH);//в верхнюю часть
//
//        // Панель результатов
//        resultPanel = createResultPanel();
//        panel.add(resultPanel, BorderLayout.CENTER);
//
//        // Область объяснений
//        explanationArea = new JTextArea(6, 50);
//        explanationArea.setEditable(false);//нельзя редактировать
//        explanationArea.setLineWrap(true);//перенос строк
//        explanationArea.setWrapStyleWord(true);//перенос по словам
//        explanationArea.setBorder(new TitledBorder("Теоритическая часть"));
//        explanationArea.setFont(new Font("Monospaced", Font.PLAIN, 12));//размер текста
//        explanationArea.setBackground(new Color(240, 240, 240));//фон
//
//        //панель прокручивается
//        JScrollPane explanationScrollPane = new JScrollPane(explanationArea);
//        panel.add(explanationScrollPane, BorderLayout.SOUTH);//нижняя часть
//
//        return panel;
//    }
//
//    //панель ввода данных
//    private JPanel createInputPanel() {
//        JPanel panel = new JPanel();
//        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
//        panel.setBorder(new TitledBorder("Ввод данных"));
//
//        // Панель управления
//        JPanel controlPanel = new JPanel(new FlowLayout());
//
//        // Выбор операции
//        String[] operations = {
//                "Сложение матриц",
//                "Вычитание матриц",
//                "Умножение матриц",
//                "Умножение на скаляр",
//                "Определитель матрицы A",
//                "Транспонирование матрицы A"
//        };
//
//        operationComboBox = new JComboBox<>(operations);//список
//
//        // Спиннеры для выбора размеров матриц
//        SpinnerNumberModel model = new SpinnerNumberModel(2, 1, 6, 1);
//        rowsASpinner = new JSpinner(model);
//        colsASpinner = new JSpinner(model);
//        rowsBSpinner = new JSpinner(model);
//        colsBSpinner = new JSpinner(model);
//
//        // Добавляем компоненты на панель управления
//        controlPanel.add(new JLabel("Операция:"));
//        controlPanel.add(operationComboBox);//список
//        controlPanel.add(new JLabel("Матрица A:"));
//        controlPanel.add(new JLabel("Строки:"));
//        controlPanel.add(rowsASpinner);
//        controlPanel.add(new JLabel("Столбцы:"));
//        controlPanel.add(colsASpinner);
//        controlPanel.add(new JLabel("Матрица B:"));
//        controlPanel.add(new JLabel("Строки:"));
//        controlPanel.add(rowsBSpinner);
//        controlPanel.add(new JLabel("Столбцы:"));
//        controlPanel.add(colsBSpinner);
//
//        // Создаем кнопку вычисления
//        JButton calculateButton = new JButton("Вычислить");
//        calculateButton.addActionListener(e -> calculate());
//        controlPanel.add(calculateButton);
//
//        // Создаем кнопку очистки
//        JButton clearButton = new JButton("Очистить");
//        clearButton.addActionListener(e -> clearMatrices());
//        controlPanel.add(clearButton);
//
//// Панель для работы с файлам
//        JButton saveAButton = new JButton("Сохранить A");
//        saveAButton.addActionListener(e -> saveMatrixToFile('A'));
//        controlPanel.add(saveAButton);
//
//        JButton loadAButton = new JButton("Загрузить A");
//        loadAButton.addActionListener(e -> loadMatrixFromFile('A'));
//        controlPanel.add(loadAButton);
//
//        JButton saveBButton = new JButton("Сохранить B");
//        saveBButton.addActionListener(e -> saveMatrixToFile('B'));
//        controlPanel.add(saveBButton);
//
//        JButton loadBButton = new JButton("Загрузить B");
//        loadBButton.addActionListener(e -> loadMatrixFromFile('B'));
//        controlPanel.add(loadBButton);
//
//        JButton saveAllButton = new JButton("Сохранить все");
//        saveAllButton.addActionListener(e -> saveAllMatrices());
//        controlPanel.add(saveAllButton);
//
//
//        private void saveMatrixToFile(char matrixType) {
//            JFileChooser fileChooser = new JFileChooser();
//            fileChooser.setDialogTitle("Сохранить матрицу");
//
//            if (fileChooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
//                try {
//                    File file = fileChooser.getSelectedFile();
//                    if (!file.getName().endsWith(".txt")) {
//                        file = new File(file.getAbsolutePath() + ".txt");
//                    }
//
//                    double[][] matrix;
//                    String matrixName;
//
//                    if (matrixType == 'A') {
//                        matrix = getMatrixFromFields(matrixAFields);
//                        matrixName = "Матрица A";
//                    } else {
//                        matrix = getMatrixFromFields(matrixBFields);
//                        matrixName = "Матрица B";
//                    }
//
//                    FileManager.saveMatrixToFile(matrix, file.getAbsolutePath());
//                    JOptionPane.showMessageDialog(this,
//                            matrixName + " успешно сохранена в файл: " + file.getName(),
//                            "Успех", JOptionPane.INFORMATION_MESSAGE);
//
//                } catch (IOException ex) {
//                    JOptionPane.showMessageDialog(this,
//                            "Ошибка при сохранении файла: " + ex.getMessage(),
//                            "Ошибка", JOptionPane.ERROR_MESSAGE);
//                }
//            }
//        }
//
//        private void loadMatrixFromFile(char matrixType) {
//            JFileChooser fileChooser = new JFileChooser();
//            fileChooser.setDialogTitle("Загрузить матрицу");
//
//            if (fileChooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
//                try {
//                    File file = fileChooser.getSelectedFile();
//                    double[][] matrix = FileManager.loadMatrixFromFile(file.getAbsolutePath());
//
//                    // Обновляем размеры спиннеров
//                    if (matrixType == 'A') {
//                        rowsASpinner.setValue(matrix.length);
//                        colsASpinner.setValue(matrix[0].length);
//                        updateMatrixInputs(matrix.length, matrix[0].length,
//                                (int)rowsBSpinner.getValue(), (int)colsBSpinner.getValue());
//                        fillMatrixFields(matrixAFields, matrix);
//                    } else {
//                        rowsBSpinner.setValue(matrix.length);
//                        colsBSpinner.setValue(matrix[0].length);
//                        updateMatrixInputs((int)rowsASpinner.getValue(), (int)colsASpinner.getValue(),
//                                matrix.length, matrix[0].length);
//                        fillMatrixFields(matrixBFields, matrix);
//                    }
//
//                    JOptionPane.showMessageDialog(this,
//                            "Матрица успешно загружена из файла: " + file.getName(),
//                            "Успех", JOptionPane.INFORMATION_MESSAGE);
//
//                } catch (IOException | NumberFormatException ex) {
//                    JOptionPane.showMessageDialog(this,
//                            "Ошибка при загрузке файла: " + ex.getMessage(),
//                            "Ошибка", JOptionPane.ERROR_MESSAGE);
//                }
//            }
//        }
//
//        private void fillMatrixFields(JTextField[][] fields, double[][] matrix) {
//            for (int i = 0; i < fields.length; i++) {
//                for (int j = 0; j < fields[0].length; j++) {
//                    if (i < matrix.length && j < matrix[0].length) {
//                        fields[i][j].setText(String.format("%.2f", matrix[i][j]));
//                    }
//                }
//            }
//        }
//
//        private void saveAllMatrices() {
//            JFileChooser fileChooser = new JFileChooser();
//            fileChooser.setDialogTitle("Сохранить все матрицы");
//
//            if (fileChooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
//                try {
//                    File file = fileChooser.getSelectedFile();
//                    if (!file.getName().endsWith(".mat")) {
//                        file = new File(file.getAbsolutePath() + ".mat");
//                    }
//
//                    double[][] matrixA = getMatrixFromFields(matrixAFields);
//                    double[][] matrixB = getMatrixFromFields(matrixBFields);
//
//                    FileManager.saveMatricesToFile(matrixA, matrixB, file.getAbsolutePath());
//                    JOptionPane.showMessageDialog(this,
//                            "Все матрицы успешно сохранены в файл: " + file.getName(),
//                            "Успех", JOptionPane.INFORMATION_MESSAGE);
//
//                } catch (IOException ex) {
//                    JOptionPane.showMessageDialog(this,
//                            "Ошибка при сохранении файла: " + ex.getMessage(),
//                            "Ошибка", JOptionPane.ERROR_MESSAGE);
//                }
//            }
//        }
//
//
//        // Добавляем панель управления на основную панель
//        panel.add(controlPanel);
//
//        // Создаем и добавляем панель матриц
//        JPanel matricesPanel = createMatricesPanel();
//        panel.add(matricesPanel);
//
//        return panel;
//    }
//
//
//    //панель матриц
//    private JPanel createMatricesPanel() {
//        JPanel panel = new JPanel(new GridLayout(1, 3, 20, 10));
//
//        // Панель для матрицы A
//        JPanel matrixAPanel = new JPanel(new BorderLayout());
//        matrixAPanel.setBorder(new TitledBorder("Матрица A"));
//        panel.add(matrixAPanel);
//
//        // Панель для матрицы B
//        JPanel matrixBPanel = new JPanel(new BorderLayout());
//        matrixBPanel.setBorder(new TitledBorder("Матрица B"));
//        panel.add(matrixBPanel);
//
//        // Панель для скаляра
//        JPanel scalarPanel = new JPanel(new BorderLayout());
//        scalarPanel.setBorder(new TitledBorder("Скаляр"));
//        scalarField = new JTextField("1.0", 10);//ачальное значение 1
//        scalarPanel.add(scalarField, BorderLayout.CENTER);
//        panel.add(scalarPanel);
//
//        return panel;
//    }
//
//    private JPanel createResultPanel() {
//        JPanel panel = new JPanel(new BorderLayout(10, 10));
//        panel.setBorder(new TitledBorder("Результат"));
//        return panel;
//    }
//
//    //визуализация
//    private JPanel createVisualizationPanel() {
//        JPanel panel = new JPanel(new BorderLayout());
//
//        //панельдля рисования
//        drawingPanel = new DrawingPanel();
//        drawingPanel.setPreferredSize(new Dimension(800, 600));
//        drawingPanel.setBackground(Color.WHITE);
////должна прокручиваться, но  не обязана
//        JScrollPane scrollPane = new JScrollPane(drawingPanel);
//        scrollPane.setBorder(new TitledBorder("Геометрическая визуализация"));
//
//        // Панель управления визуализацией
//        JPanel controlPanel = new JPanel(new FlowLayout());
//        JButton refreshVizButton = new JButton("Обновить визуализацию");
//        refreshVizButton.addActionListener(e -> updateVisualization());
//
//        controlPanel.add(refreshVizButton);
//
//        panel.add(controlPanel, BorderLayout.NORTH);
//        panel.add(scrollPane, BorderLayout.CENTER);
//
//        return panel;
//    }
//
//    private void setupEventListeners() {
//        // При изменении размеров матриц обновляем поля ввода
//        rowsASpinner.addChangeListener(e -> updateMatrixSizes());
//        colsASpinner.addChangeListener(e -> updateMatrixSizes());
//        rowsBSpinner.addChangeListener(e -> updateMatrixSizes());
//        colsBSpinner.addChangeListener(e -> updateMatrixSizes());
//
//        // При изменении операции обновляем интерфейс
//        operationComboBox.addActionListener(e -> updateUIForOperation());
//    }
//
//    private void updateMatrixSizes() {
//        int rowsA = (int) rowsASpinner.getValue();
//        int colsA = (int) colsASpinner.getValue();
//        int rowsB = (int) rowsBSpinner.getValue();
//        int colsB = (int) colsBSpinner.getValue();
//
//        updateMatrixInputs(rowsA, colsA, rowsB, colsB);
//    }
//
//    private void updateMatrixInputs(int rowsA, int colsA, int rowsB, int colsB) {
//        // Находим панель матриц
//        JPanel matricesPanel = (JPanel) inputPanel.getComponent(1);
//
//        // Обновляем матрицу A
//        JPanel matrixAPanel = (JPanel) matricesPanel.getComponent(0);
//        matrixAPanel.removeAll();
//        JPanel matrixAGrid = createMatrixGrid(rowsA, colsA, MATRIX_A_COLOR);
//        matrixAPanel.add(matrixAGrid, BorderLayout.CENTER);
//
//        // Обновляем матрицу B
//        JPanel matrixBPanel = (JPanel) matricesPanel.getComponent(1);
//        matrixBPanel.removeAll();
//        JPanel matrixBGrid = createMatrixGrid(rowsB, colsB, MATRIX_B_COLOR);
//        matrixBPanel.add(matrixBGrid, BorderLayout.CENTER);
//
//        inputPanel.revalidate();
//        inputPanel.repaint();
//    }
//
//    private JPanel createMatrixGrid(int rows, int cols, Color color) {
//        JPanel panel = new JPanel(new GridLayout(rows, cols, 2, 2));
//        panel.setBorder(new LineBorder(color, 2));
//
//        if (color == MATRIX_A_COLOR) {
//            matrixAFields = new JTextField[rows][cols];
//            for (int i = 0; i < rows; i++) {
//                for (int j = 0; j < cols; j++) {
//                    matrixAFields[i][j] = new JTextField(4);
//                    matrixAFields[i][j].setText(i == j ? "1" : "0");
//                    matrixAFields[i][j].setHorizontalAlignment(JTextField.CENTER);
//                    panel.add(matrixAFields[i][j]);
//                }
//            }
//        } else {
//            matrixBFields = new JTextField[rows][cols];
//            for (int i = 0; i < rows; i++) {
//                for (int j = 0; j < cols; j++) {
//                    matrixBFields[i][j] = new JTextField(4);
//                    matrixBFields[i][j].setText(i == j ? "1" : "0");
//                    matrixBFields[i][j].setHorizontalAlignment(JTextField.CENTER);
//                    panel.add(matrixBFields[i][j]);
//                }
//            }
//        }
//
//        return panel;
//    }
//
//    private void updateUIForOperation() {
//        String operation = (String) operationComboBox.getSelectedItem();
//
//        if (operation.equals("Умножение на скаляр") ||
//                operation.equals("Определитель матрицы A") ||
//                operation.equals("Транспонирование матрицы A")) {
//            rowsBSpinner.setEnabled(false);
//            colsBSpinner.setEnabled(false);
//        } else {
//            rowsBSpinner.setEnabled(true);
//            colsBSpinner.setEnabled(true);
//        }
//    }
//
//    private void calculate() {
//        try {
//            String operation = (String) operationComboBox.getSelectedItem();
//            double[][] matrixA = getMatrixFromFields(matrixAFields);
//            double[][] matrixB = getMatrixFromFields(matrixBFields);
//            double scalar = Double.parseDouble(scalarField.getText());
//
//            double[][] result = null;
//            String explanation = "";
//
//            switch (operation) {
//                case "Сложение матриц":
//                    if (areMatricesCompatibleForAddSub(matrixA, matrixB)) {
//                        result = addMatrices(matrixA, matrixB);
//                        explanation = "Сложение матриц: A + B = C\n" +
//                                "Каждый элемент результирующей матрицы равен сумме соответствующих элементов матриц A и B.";
//                    } else {
//                        showError("Матрицы должны быть одного размера для сложения!");
//                        return;
//                    }
//                    break;
//
//                case "Вычитание матриц":
//                    if (areMatricesCompatibleForAddSub(matrixA, matrixB)) {
//                        result = subtractMatrices(matrixA, matrixB);
//                        explanation = "Вычитание матриц: A - B = C\n" +
//                                "Каждый элемент результирующей матрицы равен разности соответствующих элементов матриц A и B.";
//                    } else {
//                        showError("Матрицы должны быть одного размера для вычитания!");
//                        return;
//                    }
//                    break;
//
//                case "Умножение матриц":
//                    if (areMatricesCompatibleForMultiply(matrixA, matrixB)) {
//                        result = multiplyMatrices(matrixA, matrixB);
//                        explanation = "Умножение матриц: A × B = C\n" +
//                                "Элемент C[i][j] = Σ(A[i][k] * B[k][j]) для k от 0 до n-1";
//                    } else {
//                        showError("Число столбцов матрицы A должно равняться числу строк матрицы B!");
//                        return;
//                    }
//                    break;
//
//                case "Умножение на скаляр":
//                    result = multiplyByScalar(matrixA, scalar);
//                    explanation = "Умножение на скаляр: k × A = C\n" +
//                            "Каждый элемент матрицы A умножается на скаляр k.";
//                    break;
//
//                case "Определитель матрицы A":
//                    if (matrixA.length == matrixA[0].length) {
//                        double det = calculateDeterminant(matrixA);
//                        explanation = "Определитель матрицы A: det(A) = " + String.format("%.4f", det) +
//                                "\nОпределитель характеризует масштабирование площади/объема при линейном преобразовании.";
//                        showResult(new double[][]{{det}}, "Определитель");
//                    } else {
//                        showError("Матрица должна быть квадратной для вычисления определителя!");
//                        return;
//                    }
//                    break;
//
//                case "Транспонирование матрицы A":
//                    result = transposeMatrix(matrixA);
//                    explanation = "Транспонирование: A^T = C\n" +
//                            "Строки становятся столбцами, столбцы - строками.";
//                    break;
//            }
//
//            if (result != null) {
//                showResult(result, "Результат");
//                explanationArea.setText(explanation);
//                updateVisualization();
//                tabbedPane.setSelectedIndex(1);
//            }
//
//        } catch (NumberFormatException e) {
//            showError("Пожалуйста, введите корректные числовые значения!");
//        } catch (Exception e) {
//            showError("Ошибка при вычислении: " + e.getMessage());
//        }
//    }
//
//    private double[][] getMatrixFromFields(JTextField[][] fields) {
//        int rows = fields.length;
//        int cols = fields[0].length;
//        double[][] matrix = new double[rows][cols];
//
//        for (int i = 0; i < rows; i++) {
//            for (int j = 0; j < cols; j++) {
//                String text = fields[i][j].getText().trim();
//                if (text.isEmpty()) {
//                    matrix[i][j] = 0;
//                } else {
//                    matrix[i][j] = Double.parseDouble(text);
//                }
//            }
//        }
//
//        return matrix;
//    }
//
//    private void showResult(double[][] result, String title) {
//        resultPanel.removeAll();
//
//        JPanel resultMatrixPanel = new JPanel(new BorderLayout());
//        resultMatrixPanel.setBorder(new TitledBorder(title));
//
//        JPanel resultGrid = new JPanel(new GridLayout(result.length, result[0].length, 2, 2));
//        resultGrid.setBorder(new LineBorder(RESULT_COLOR, 2));
//
//        resultFields = new JTextField[result.length][result[0].length];
//        DecimalFormat df = new DecimalFormat("#0.#####");
//
//        for (int i = 0; i < result.length; i++) {
//            for (int j = 0; j < result[0].length; j++) {
//                resultFields[i][j] = new JTextField(6);
//                resultFields[i][j].setText(df.format(result[i][j]));
//                resultFields[i][j].setEditable(false);
//                resultFields[i][j].setHorizontalAlignment(JTextField.CENTER);
//                resultFields[i][j].setBackground(new Color(240, 255, 240));
//                resultGrid.add(resultFields[i][j]);
//            }
//        }
//
//        resultMatrixPanel.add(resultGrid, BorderLayout.CENTER);
//        resultPanel.add(resultMatrixPanel, BorderLayout.CENTER);
//
//        resultPanel.revalidate();
//        resultPanel.repaint();
//    }
//
//    private void updateVisualization() {
//        if (drawingPanel != null) {
//            drawingPanel.setMatrices(
//                    getMatrixFromFields(matrixAFields),
//                    getMatrixFromFields(matrixBFields),
//                    resultFields != null ? getMatrixFromFields(resultFields) : null,
//                    (String) operationComboBox.getSelectedItem()
//            );
//            drawingPanel.repaint();
//        }
//    }
//
//    private void clearMatrices() {
//        clearMatrixFields(matrixAFields);
//        clearMatrixFields(matrixBFields);
//        scalarField.setText("1.0");
//        resultPanel.removeAll();
//        resultPanel.revalidate();
//        resultPanel.repaint();
//        explanationArea.setText("");
//    }
//
//    private void clearMatrixFields(JTextField[][] fields) {
//        if (fields != null) {
//            for (int i = 0; i < fields.length; i++) {
//                for (int j = 0; j < fields[i].length; j++) {
//                    fields[i][j].setText(i == j ? "1" : "0");
//                }
//            }
//        }
//    }
//
//    private void showError(String message) {
//        JOptionPane.showMessageDialog(this, message, "Ошибка", JOptionPane.ERROR_MESSAGE);
//    }
//
//    // МАТЕМАТИЧЕСКИЕ ОПЕРАЦИИ (ваш код!)
//    private double[][] addMatrices(double[][] A, double[][] B) {
//        int rows = A.length;
//        int cols = A[0].length;
//        double[][] result = new double[rows][cols];
//
//        for (int i = 0; i < rows; i++) {
//            for (int j = 0; j < cols; j++) {
//                result[i][j] = A[i][j] + B[i][j];
//            }
//        }
//
//        return result;
//    }
//
//    private double[][] subtractMatrices(double[][] A, double[][] B) {
//        int rows = A.length;
//        int cols = A[0].length;
//        double[][] result = new double[rows][cols];
//
//        for (int i = 0; i < rows; i++) {
//            for (int j = 0; j < cols; j++) {
//                result[i][j] = A[i][j] - B[i][j];
//            }
//        }
//
//        return result;
//    }
//
//    private double[][] multiplyMatrices(double[][] A, double[][] B) {
//        int rowsA = A.length;
//        int colsA = A[0].length;
//        int colsB = B[0].length;
//        double[][] result = new double[rowsA][colsB];
//
//        for (int i = 0; i < rowsA; i++) {
//            for (int j = 0; j < colsB; j++) {
//                for (int k = 0; k < colsA; k++) {
//                    result[i][j] += A[i][k] * B[k][j];
//                }
//            }
//        }
//
//        return result;
//    }
//
//    private double[][] multiplyByScalar(double[][] matrix, double scalar) {
//        int rows = matrix.length;
//        int cols = matrix[0].length;
//        double[][] result = new double[rows][cols];
//
//        for (int i = 0; i < rows; i++) {
//            for (int j = 0; j < cols; j++) {
//                result[i][j] = matrix[i][j] * scalar;
//            }
//        }
//
//        return result;
//    }
//
//    private double calculateDeterminant(double[][] matrix) {
//        int n = matrix.length;
//
//        if (n == 1) return matrix[0][0];
//        if (n == 2) return matrix[0][0] * matrix[1][1] - matrix[0][1] * matrix[1][0];
//
//        double determinant = 0;
//        for (int i = 0; i < n; i++) {
//            double[][] minor = getMinor(matrix, 0, i);
//            determinant += matrix[0][i] * Math.pow(-1, i) * calculateDeterminant(minor);
//        }
//
//        return determinant;
//    }
//
//    private double[][] getMinor(double[][] matrix, int row, int col) {
//        int n = matrix.length;
//        double[][] minor = new double[n-1][n-1];
//
//        int r = 0;
//        for (int i = 0; i < n; i++) {
//            if (i == row) continue;
//            int c = 0;
//            for (int j = 0; j < n; j++) {
//                if (j == col) continue;
//                minor[r][c] = matrix[i][j];
//                c++;
//            }
//            r++;
//        }
//
//        return minor;
//    }
//
//    private double[][] transposeMatrix(double[][] matrix) {
//        int rows = matrix.length;
//        int cols = matrix[0].length;
//        double[][] result = new double[cols][rows];
//
//        for (int i = 0; i < rows; i++) {
//            for (int j = 0; j < cols; j++) {
//                result[j][i] = matrix[i][j];
//            }
//        }
//
//        return result;
//    }
//
//    private boolean areMatricesCompatibleForAddSub(double[][] A, double[][] B) {
//        return A.length == B.length && A[0].length == B[0].length;
//    }
//
//    private boolean areMatricesCompatibleForMultiply(double[][] A, double[][] B) {
//        return A[0].length == B.length;
//    }
//
//    // ВНУТРЕННИЙ КЛАСС ДЛЯ ВИЗУАЛИЗАЦИИ
//    class DrawingPanel extends JPanel {
//        private double[][] matrixA;
//        private double[][] matrixB;
//        private double[][] result;
//        private String operation;
//
//        public void setMatrices(double[][] A, double[][] B, double[][] res, String op) {
//            this.matrixA = A;
//            this.matrixB = B;
//            this.result = res;
//            this.operation = op;
//        }
//
//        @Override
//        protected void paintComponent(Graphics g) {
//            super.paintComponent(g);
//            Graphics2D g2d = (Graphics2D) g;
//            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
//
//            int width = getWidth();
//            int height = getHeight();
//
//            // Заголовок
//            g2d.setFont(new Font("Arial", Font.BOLD, 16));
//            g2d.setColor(Color.BLACK);
//            g2d.drawString("Геометрическая интерпретация: " + operation, 20, 30);
//
//            // Визуализация для 2D матриц
//            if (matrixA != null && matrixA.length == 2 && matrixA[0].length == 2) {
//                draw2DTransformation(g2d, width, height);
//            } else {
//                g2d.setFont(new Font("Arial", Font.PLAIN, 14));
//                g2d.drawString("Визуализация доступна для 2x2 матриц", width/2 - 100, height/2);
//                drawMatrixRepresentation(g2d, width, height);
//            }
//        }
//
//        private void draw2DTransformation(Graphics2D g2d, int width, int height) {
//            int centerX = width / 2;
//            int centerY = height / 2;
//            int scale = 50;
//
//            // Исходные векторы базиса
//            Point2D.Double[] basisVectors = {
//                    new Point2D.Double(1, 0),
//                    new Point2D.Double(0, 1)
//            };
//
//            // Преобразованные векторы
//            Point2D.Double[] transformedVectorsA = transformVectors(basisVectors, matrixA);
//
//            // Рисуем исходный базис
//            g2d.setColor(Color.GRAY);
//            g2d.setStroke(new BasicStroke(1, BasicStroke.CAP_BUTT, BasicStroke.JOIN_BEVEL, 0, new float[]{5}, 0));
//            drawBasis(g2d, centerX, centerY, basisVectors, scale, "Исходный базис");
//
//            // Рисуем преобразование A
//            g2d.setColor(MATRIX_A_COLOR);
//            g2d.setStroke(new BasicStroke(1));
//            drawBasis(g2d, centerX, centerY, transformedVectorsA, scale, "Матрица A");
//
//            // Подписи
//            g2d.setColor(Color.BLACK);
//            g2d.setFont(new Font("Arial", Font.PLAIN, 12));
//            g2d.drawString("Стрелки показывают преобразование базисных векторов", 20, height - 60);
//            g2d.drawString("Красный - вектор i, Синий - вектор j", 20, height - 40);
//        }
//
//        private Point2D.Double[] transformVectors(Point2D.Double[] vectors, double[][] matrix) {
//            Point2D.Double[] result = new Point2D.Double[vectors.length];
//            for (int i = 0; i < vectors.length; i++) {
//                double x = matrix[0][0] * vectors[i].x + matrix[0][1] * vectors[i].y;
//                double y = matrix[1][0] * vectors[i].x + matrix[1][1] * vectors[i].y;
//                result[i] = new Point2D.Double(x, y);
//            }
//            return result;
//        }
//
//        private void drawBasis(Graphics2D g2d, int centerX, int centerY,
//                               Point2D.Double[] vectors, int scale, String label) {
//            // Вектор i (красный)
//            g2d.setColor(Color.RED);
//            int x1 = centerX + (int)(vectors[0].x * scale);
//            int y1 = centerY - (int)(vectors[0].y * scale);
//            g2d.drawLine(centerX, centerY, x1, y1);
//            g2d.fillOval(x1-3, y1-3, 6, 6);
//            g2d.drawString("i", x1 + 5, y1);
//
//            // Вектор j (синий)
//            g2d.setColor(Color.BLUE);
//            int x2 = centerX + (int)(vectors[1].x * scale);
//            int y2 = centerY - (int)(vectors[1].y * scale);
//            g2d.drawLine(centerX, centerY, x2, y2);
//            g2d.fillOval(x2-3, y2-3, 6, 6);
//            g2d.drawString("j", x2 + 5, y2);
//
//            // Подпись
//            g2d.setColor(Color.BLACK);
//            g2d.drawString(label, centerX - 30, centerY + 100);
//        }
//
//        private void drawMatrixRepresentation(Graphics2D g2d, int width, int height) {
//            int startX = 50;
//            int startY = 100;
//            int cellSize = 40;
//
//            // Рисуем матрицу A
//            if (matrixA != null) {
//                drawMatrix(g2d, matrixA, "Матрица A", startX, startY, cellSize, MATRIX_A_COLOR);
//            }
//
//            // Рисуем матрицу B
//            if (matrixB != null && !"Умножение на скаляр".equals(operation) &&
//                    !"Определитель матрицы A".equals(operation) &&
//                    !"Транспонирование матрицы A".equals(operation)) {
//                drawMatrix(g2d, matrixB, "Матрица B", startX + 300, startY, cellSize, MATRIX_B_COLOR);
//            }
//
//            // Рисуем результат
//            if (result != null) {
//                drawMatrix(g2d, result, "Результат", startX + 150, startY + 200, cellSize, RESULT_COLOR);
//            }
//        }
//
//        private void drawMatrix(Graphics2D g2d, double[][] matrix, String title,
//                                int startX, int startY, int cellSize, Color color) {
//            g2d.setColor(color);
//            g2d.setFont(new Font("Arial", Font.BOLD, 14));
//            g2d.drawString(title, startX, startY - 10);
//
//            int rows = matrix.length;
//            int cols = matrix[0].length;
//
//            // Рисуем скобки
//            g2d.setStroke(new BasicStroke(2));
//            g2d.drawLine(startX, startY, startX, startY + rows * cellSize);
//            g2d.drawLine(startX + cols * cellSize + 10, startY,
//                    startX + cols * cellSize + 10, startY + rows * cellSize);
//
//            // Рисуем элементы
//            g2d.setFont(new Font("Arial", Font.PLAIN, 12));
//            DecimalFormat df = new DecimalFormat("0.##");
//            for (int i = 0; i < rows; i++) {
//                for (int j = 0; j < cols; j++) {
//                    int x = startX + j * cellSize + 15;
//                    int y = startY + i * cellSize + 25;
//                    g2d.drawString(df.format(matrix[i][j]), x, y);
//                }
//            }
//        }
//
//    }
//
//    // ГЛАВНЫЙ МЕТОД ДЛЯ ЗАПУСКА
//    public static void main(String[] args) {
//        SwingUtilities.invokeLater(() -> {
//            try {
//                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
//            } catch (Exception e) {
//                e.printStackTrace();
//            }
//
//            MatrixVisualCalculator calculator = new MatrixVisualCalculator();
//            calculator.setVisible(true);
//        });
//    }
//
//    private void saveMatrixToFile(char matrixType) {
//        JFileChooser fileChooser = new JFileChooser();
//        fileChooser.setDialogTitle("Сохранить матрицу");
//
//        int result = fileChooser.showSaveDialog(this);
//        if (result == JFileChooser.APPROVE_OPTION) {
//            try {
//                java.io.File file = fileChooser.getSelectedFile();
//                String filePath = file.getAbsolutePath();
//
//                // Добавляем расширение .txt если его нет
//                if (!filePath.toLowerCase().endsWith(".txt")) {
//                    filePath += ".txt";
//                    file = new java.io.File(filePath);
//                }
//
//                double[][] matrix;
//                String matrixName;
//
//                if (matrixType == 'A') {
//                    matrix = getMatrixFromFields(matrixAFields);
//                    matrixName = "Матрица A";
//                } else {
//                    matrix = getMatrixFromFields(matrixBFields);
//                    matrixName = "Матрица B";
//                }
//
//                FileManager.saveMatrixToFile(matrix, filePath);
//                javax.swing.JOptionPane.showMessageDialog(this,
//                        matrixName + " успешно сохранена в файл: " + file.getName(),
//                        "Успех", javax.swing.JOptionPane.INFORMATION_MESSAGE);
//
//            } catch (java.io.IOException ex) {
//                javax.swing.JOptionPane.showMessageDialog(this,
//                        "Ошибка при сохранении файла: " + ex.getMessage(),
//                        "Ошибка", javax.swing.JOptionPane.ERROR_MESSAGE);
//            }
//        }
//    }
//
//    private void loadMatrixFromFile(char matrixType) {
//        JFileChooser fileChooser = new JFileChooser();
//        fileChooser.setDialogTitle("Загрузить матрицу");
//
//        int result = fileChooser.showOpenDialog(this);
//        if (result == JFileChooser.APPROVE_OPTION) {
//            try {
//                java.io.File file = fileChooser.getSelectedFile();
//                double[][] matrix = FileManager.loadMatrixFromFile(file.getAbsolutePath());
//
//                // Обновляем размеры спиннеров
//                if (matrixType == 'A') {
//                    rowsASpinner.setValue(matrix.length);
//                    colsASpinner.setValue(matrix[0].length);
//                    updateMatrixInputs(matrix.length, matrix[0].length,
//                            (int)rowsBSpinner.getValue(), (int)colsBSpinner.getValue());
//                    fillMatrixFields(matrixAFields, matrix);
//                } else {
//                    rowsBSpinner.setValue(matrix.length);
//                    colsBSpinner.setValue(matrix[0].length);
//                    updateMatrixInputs((int)rowsASpinner.getValue(), (int)colsASpinner.getValue(),
//                            matrix.length, matrix[0].length);
//                    fillMatrixFields(matrixBFields, matrix);
//                }
//
//                javax.swing.JOptionPane.showMessageDialog(this,
//                        "Матрица успешно загружена из файла: " + file.getName(),
//                        "Успех", javax.swing.JOptionPane.INFORMATION_MESSAGE);
//
//            } catch (java.io.IOException | NumberFormatException ex) {
//                javax.swing.JOptionPane.showMessageDialog(this,
//                        "Ошибка при загрузке файла: " + ex.getMessage(),
//                        "Ошибка", javax.swing.JOptionPane.ERROR_MESSAGE);
//            }
//        }
//    }
//
//    private void fillMatrixFields(JTextField[][] fields, double[][] matrix) {
//        for (int i = 0; i < fields.length; i++) {
//            for (int j = 0; j < fields[0].length; j++) {
//                if (i < matrix.length && j < matrix[0].length) {
//                    fields[i][j].setText(String.format("%.2f", matrix[i][j]));
//                }
//            }
//        }
//    }
//
//    private void saveAllMatrices() {
//        JFileChooser fileChooser = new JFileChooser();
//        fileChooser.setDialogTitle("Сохранить все матрицы");
//
//        int result = fileChooser.showSaveDialog(this);
//        if (result == JFileChooser.APPROVE_OPTION) {
//            try {
//                java.io.File file = fileChooser.getSelectedFile();
//                String filePath = file.getAbsolutePath();
//
//                // Добавляем расширение .mat если его нет
//                if (!filePath.toLowerCase().endsWith(".mat")) {
//                    filePath += ".mat";
//                    file = new java.io.File(filePath);
//                }
//
//                double[][] matrixA = getMatrixFromFields(matrixAFields);
//                double[][] matrixB = getMatrixFromFields(matrixBFields);
//
//                FileManager.saveMatricesToFile(matrixA, matrixB, filePath);
//                javax.swing.JOptionPane.showMessageDialog(this,
//                        "Все матрицы успешно сохранены в файл: " + file.getName(),
//                        "Успех", javax.swing.JOptionPane.INFORMATION_MESSAGE);
//
//            } catch (java.io.IOException ex) {
//                javax.swing.JOptionPane.showMessageDialog(this,
//                        "Ошибка при сохранении файла: " + ex.getMessage(),
//                        "Ошибка", javax.swing.JOptionPane.ERROR_MESSAGE);
//            }
//        }
//    }
//}

