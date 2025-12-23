//import javax.swing.*;
//import javax.swing.border.*;
//import java.awt.*;
//import java.awt.event.*;
//import java.awt.geom.*;
//import java.text.DecimalFormat;
//
//public class MatrixVisualCalculator extends JFrame {
//    private JTabbedPane tabbedPane;
//    private JPanel inputPanel;
//    private JPanel resultPanel;
//    private JPanel visualizationPanel;
//
//    private JTextField[][] matrixAFields;
//    private JTextField[][] matrixBFields;
//    private JTextField[][] resultFields;
//    private JTextField scalarField;
//
//    private JComboBox<String> operationComboBox;
//    private JSpinner rowsASpinner, colsASpinner, rowsBSpinner, colsBSpinner;
//    private JTextArea explanationArea;
//
//    private DrawingPanel drawingPanel;
//
//    private final Color MATRIX_A_COLOR = new Color(70, 130, 180);
//    private final Color MATRIX_B_COLOR = new Color(220, 20, 60);
//    private final Color RESULT_COLOR = new Color(34, 139, 34);
//
//    public MatrixVisualCalculator() {
//        initializeUI();
//        setupEventListeners();
//    }
//
//    private void initializeUI() {
//        setTitle("Визуальный калькулятор матриц - Исследование линейной алгебры");
//        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//        setSize(1400, 900);
//        setLocationRelativeTo(null);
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
//        add(tabbedPane);
//
//        // Инициализация с матрицами 2x2
//        updateMatrixInputs(2, 2, 2, 2);
//    }
//
//    private JPanel createOperationsPanel() {
//        JPanel panel = new JPanel(new BorderLayout(10, 10));
//        panel.setBorder(new EmptyBorder(10, 10, 10, 10));
//
//        // Панель ввода
//        inputPanel = createInputPanel();
//        panel.add(inputPanel, BorderLayout.NORTH);
//
//        // Панель результатов
//        resultPanel = createResultPanel();
//        panel.add(resultPanel, BorderLayout.CENTER);
//
//        // Область объяснений
//        explanationArea = new JTextArea(8, 50);
//        explanationArea.setEditable(false);
//        explanationArea.setLineWrap(true);
//        explanationArea.setWrapStyleWord(true);
//        explanationArea.setBorder(new TitledBorder("Объяснение операции"));
//        explanationArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
//        explanationArea.setBackground(new Color(240, 240, 240));
//
//        JScrollPane explanationScrollPane = new JScrollPane(explanationArea);
//        panel.add(explanationScrollPane, BorderLayout.SOUTH);
//
//        return panel;
//    }
//
//    private JPanel createInputPanel() {
//        JPanel panel = new JPanel(new BorderLayout(10, 10));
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
//        operationComboBox = new JComboBox<>(operations);
//        operationComboBox.addActionListener(e -> updateUIForOperation());
//
//        // Спиннеры для размеров матриц
//        SpinnerNumberModel model = new SpinnerNumberModel(2, 1, 6, 1);
//        rowsASpinner = new JSpinner(model);
//        colsASpinner = new JSpinner(model);
//        rowsBSpinner = new JSpinner(model);
//        colsBSpinner = new JSpinner(model);
//
//        rowsASpinner.addChangeListener(e -> updateMatrixSizes());
//        colsASpinner.addChangeListener(e -> updateMatrixSizes());
//        rowsBSpinner.addChangeListener(e -> updateMatrixSizes());
//        colsBSpinner.addChangeListener(e -> updateMatrixSizes());
//
//        controlPanel.add(new JLabel("Операция:"));
//        controlPanel.add(operationComboBox);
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
//        // Кнопка вычисления
//        JButton calculateButton = new JButton("Вычислить");
//        calculateButton.addActionListener(e -> calculate());
//        controlPanel.add(calculateButton);
//
//        // Кнопка очистки
//        JButton clearButton = new JButton("Очистить");
//        clearButton.addActionListener(e -> clearMatrices());
//        controlPanel.add(clearButton);
//
//        panel.add(controlPanel, BorderLayout.NORTH);
//
//        // Панели матриц
//        JPanel matricesPanel = new JPanel(new GridLayout(1, 3, 20, 10));
//
//        // Матрица A
//        JPanel matrixAPanel = new JPanel(new BorderLayout());
//        matrixAPanel.setBorder(new TitledBorder("Матрица A"));
//        matricesPanel.add(matrixAPanel);
//
//        // Матрица B
//        JPanel matrixBPanel = new JPanel(new BorderLayout());
//        matrixBPanel.setBorder(new TitledBorder("Матрица B"));
//        matricesPanel.add(matrixBPanel);
//
//        // Скаляр
//        JPanel scalarPanel = new JPanel(new BorderLayout());
//        scalarPanel.setBorder(new TitledBorder("Скаляр"));
//        scalarField = new JTextField("1.0", 10);
//        scalarPanel.add(scalarField, BorderLayout.CENTER);
//        matricesPanel.add(scalarPanel);
//
//        panel.add(matricesPanel, BorderLayout.CENTER);
//
//        return panel;
//    }
//
//    private JPanel createResultPanel() {
//        JPanel panel = new JPanel(new BorderLayout(10, 10));
//        panel.setBorder(new TitledBorder("Результаты"));
//
//        // Панель матрицы результата
//        JPanel resultMatrixPanel = new JPanel(new BorderLayout());
//        resultMatrixPanel.setBorder(new TitledBorder("Результирующая матрица"));
//        panel.add(resultMatrixPanel, BorderLayout.CENTER);
//
//        return panel;
//    }
//
//    private JPanel createVisualizationPanel() {
//        JPanel panel = new JPanel(new BorderLayout());
//
//        drawingPanel = new DrawingPanel();
//        drawingPanel.setPreferredSize(new Dimension(800, 600));
//        drawingPanel.setBackground(Color.WHITE);
//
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
//        // Автоматическое обновление при изменении операции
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
//        // Обновление панели матрицы A
//        JPanel matrixAPanel = (JPanel) ((JPanel) inputPanel.getComponent(1)).getComponent(0);
//        matrixAPanel.removeAll();
//        JPanel matrixAGrid = createMatrixGrid(rowsA, colsA, MATRIX_A_COLOR);
//        matrixAPanel.add(matrixAGrid, BorderLayout.CENTER);
//
//        // Обновление панели матрицы B
//        JPanel matrixBPanel = (JPanel) ((JPanel) inputPanel.getComponent(1)).getComponent(1);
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
//        switch (operation) {
//            case "Умножение на скаляр":
//            case "Определитель матрицы A":
//            case "Транспонирование матрицы A":
//                rowsBSpinner.setEnabled(false);
//                colsBSpinner.setEnabled(false);
//                break;
//            default:
//                rowsBSpinner.setEnabled(true);
//                colsBSpinner.setEnabled(true);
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
//                tabbedPane.setSelectedIndex(1); // Переключаем на вкладку визуализации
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
//    // Математические операции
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
//    // Класс для визуализации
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
//                    new Point2D.Double(1, 0), // i
//                    new Point2D.Double(0, 1)  // j
//            };
//
//            // Преобразованные векторы
//            Point2D.Double[] transformedVectorsA = transformVectors(basisVectors, matrixA);
//            Point2D.Double[] transformedVectorsResult = result != null ?
//                    transformVectors(transformedVectorsA, matrixB) : transformedVectorsA;
//
//            // Рисуем исходный базис
//            g2d.setColor(Color.GRAY);
//            g2d.setStroke(new BasicStroke(1, BasicStroke.CAP_BUTT, BasicStroke.JOIN_BEVEL, 0, new float[]{5}, 0));
//            drawBasis(g2d, centerX, centerY, basisVectors, scale, "Исходный базис");
//
//            // Рисуем преобразование A
//            g2d.setColor(MATRIX_A_COLOR);
//            g2d.setStroke(new BasicStroke(2));
//            drawBasis(g2d, centerX, centerY, transformedVectorsA, scale, "Матрица A");
//
//            // Рисуем результат если есть
//            if (transformedVectorsResult != null && !"Определитель матрицы A".equals(operation)) {
//                g2d.setColor(RESULT_COLOR);
//                g2d.setStroke(new BasicStroke(3));
//                drawBasis(g2d, centerX, centerY, transformedVectorsResult, scale, "Результат");
//            }
//
//            // Рисуем единичную окружность и ее преобразование
//            drawUnitCircleAndTransform(g2d, centerX, centerY, scale);
//
//            // Подписи
//            g2d.setColor(Color.BLACK);
//            g2d.setFont(new Font("Arial", Font.PLAIN, 12));
//            g2d.drawString("Стрелки показывают преобразование базисных векторов", 20, height - 60);
//            g2d.drawString("Эллипс показывает преобразование единичной окружности", 20, height - 40);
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
//        private void drawUnitCircleAndTransform(Graphics2D g2d, int centerX, int centerY, int scale) {
//            // Исходная единичная окружность
//            g2d.setColor(Color.LIGHT_GRAY);
//            g2d.setStroke(new BasicStroke(1));
//            g2d.drawOval(centerX - scale, centerY - scale, scale * 2, scale * 2);
//
//            // Преобразованная окружность (эллипс)
//            if (matrixA != null) {
//                g2d.setColor(new Color(255, 165, 0, 128)); // Оранжевый с прозрачностью
//                drawTransformedCircle(g2d, centerX, centerY, scale, matrixA);
//            }
//        }
//
//        private int prevX, prevY;
//
//        private void drawTransformedCircle(Graphics2D g2d, int centerX, int centerY, int scale, double[][] matrix) {
//            int points = 100;
//            for (int i = 0; i < points; i++) {
//                double angle = 2 * Math.PI * i / points;
//                double x = Math.cos(angle);
//                double y = Math.sin(angle);
//
//                double tx = matrix[0][0] * x + matrix[0][1] * y;
//                double ty = matrix[1][0] * x + matrix[1][1] * y;
//
//                int px = centerX + (int)(tx * scale);
//                int py = centerY - (int)(ty * scale);
//
//                if (i == 0) {
//                    g2d.drawOval(px-2, py-2, 4, 4);
//                    prevX = px;
//                    prevY = py;
//                } else {
//                    g2d.drawLine(prevX, prevY, px, py);
//                    prevX = px;
//                    prevY = py;
//                }
//            }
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
//    }
//
//    public static void main(String[] args) {
//        SwingUtilities.invokeLater(() -> {
//            try {
//                // Исправленная строка - используем системный Look and Feel
//                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
//            } catch (Exception e) {
//                e.printStackTrace();
//            }
//
//            MatrixVisualCalculator calculator = new MatrixVisualCalculator();
//            calculator.setVisible(true);
//        });
//    }
//}