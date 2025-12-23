import java.io.*;
import java.util.*;
import java.awt.datatransfer.*;
import javax.swing.JFileChooser;
import javax.swing.*;  // создание окон и кнопок
import javax.swing.border.*;  // рамки и границы компонентов
import java.awt.*;  // основная графическая библиотека
import java.awt.event.*;  // обработка событий
import java.awt.geom.*;  // 2D графика
import java.text.DecimalFormat;

public class MatrixVisualCalculator extends JFrame {
    // Основные компоненты интерфейса
    private JTabbedPane tabbedPane;//панель с вкладками
    private JPanel inputPanel;
    private JPanel resultPanel;
    private JPanel visualizationPanel;//графики

    // Поля для матриц
    private JTextField[][] matrixAFields;
    private JTextField[][] matrixBFields;
    private JTextField[][] resultFields;
    private JTextField scalarField;//ввод числа
    private JTextField powerField;

    // Элементы управления
    private JComboBox<String> operationComboBox;//список операций
    private JSpinner rowsASpinner, colsASpinner, rowsBSpinner, colsBSpinner;//стрелочки спинеры
    private JTextArea explanationArea;//пояснения

    // Константы для управления размерами
    private static final int MIN_MATRIX_SIZE = 1;
    private static final int MAX_MATRIX_SIZE = 20;
    private static final int DEFAULT_SIZE = 3;

    private DrawingPanel drawingPanel;//графики

    // Цвета для визуального оформления
    private final Color MATRIX_A_COLOR = new Color(70, 130, 180);
    private final Color MATRIX_B_COLOR = new Color(220, 20, 60);
    private final Color RESULT_COLOR = new Color(34, 139, 34);

    public MatrixVisualCalculator() {
        initializeUI();//инициализация пользовательского интерфейса
        setupEventListeners();//настраивает обработчики событий
        setupKeyboardShortcuts();
    }

    //интерфейс
    private void initializeUI() {
        setTitle("КАЛЬКУЛЯТОР МАТРИЦ");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1400, 900);
        setLocationRelativeTo(null);//размещение по центру

        ImageIcon icon = new ImageIcon("converted_image (1).png");//иконка
        setIconImage(icon.getImage());//иконка

        // Основная панель с вкладками
        tabbedPane = new JTabbedPane();

        // Вкладка операций
        JPanel operationsPanel = createOperationsPanel();
        tabbedPane.addTab("Операции", operationsPanel);

        // Вкладка визуализации
        visualizationPanel = createVisualizationPanel();
        tabbedPane.addTab("Визуализация", visualizationPanel);

        add(tabbedPane);//добавление на главное окно панель с вкладками

        // Инициализация
        updateMatrixInputs(DEFAULT_SIZE, DEFAULT_SIZE, DEFAULT_SIZE, DEFAULT_SIZE);
    }

    //панель операций
    private JPanel createOperationsPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(new EmptyBorder(10, 10, 10, 10));//отступы

        // Панель ввода
        inputPanel = createInputPanel();
        panel.add(inputPanel, BorderLayout.NORTH);//в верхнюю часть

        // Панель результатов
        resultPanel = createResultPanel();
        panel.add(resultPanel, BorderLayout.CENTER);

        // Область объяснений
        explanationArea = new JTextArea(6, 50);
        explanationArea.setEditable(false);//нельзя редактировать
        explanationArea.setLineWrap(true);//перенос строк
        explanationArea.setWrapStyleWord(true);//перенос по словам
        explanationArea.setBorder(new TitledBorder("Теоретическая часть"));
        explanationArea.setFont(new Font("Monospaced", Font.PLAIN, 12));//размер текста
        explanationArea.setBackground(new Color(240, 240, 240));//фон

        JScrollPane explanationScrollPane = new JScrollPane(explanationArea);
        JSplitPane bottomSplitPane = new JSplitPane(
                JSplitPane.VERTICAL_SPLIT,
                resultPanel,
                explanationScrollPane
        );
        bottomSplitPane.setResizeWeight(0.6);
        bottomSplitPane.setDividerLocation(400); // Начальная позиция разделителя
        bottomSplitPane.setOneTouchExpandable(true); // Кнопки для быстрого раскрытия

        // Главный SplitPane (ввод + результат/теория)
        JSplitPane mainSplitPane = new JSplitPane(
                JSplitPane.VERTICAL_SPLIT,
                inputPanel,
                bottomSplitPane
        );
        mainSplitPane.setResizeWeight(0.4);
        mainSplitPane.setDividerLocation(300);
        mainSplitPane.setOneTouchExpandable(true);

        panel.add(mainSplitPane, BorderLayout.CENTER);
        return panel;
    }

    //панель ввода данных
    private JPanel createInputPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(new TitledBorder("Ввод данных"));


        JPanel controlPanel = new JPanel(new WrapLayout(FlowLayout.LEFT, 5, 5));
        controlPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Выбор операции
        String[] operations = {
                "Сложение матриц",
                "Вычитание матриц",
                "Умножение матриц",
                "Умножение на скаляр",
                "Определитель матрицы A",
                "Транспонирование матрицы A",
                "Обратная матрица A",
                "Матрица A в степени n",
                "Ранг матрицы A",
                "Ступенчатый вид матрицы A"

        };

        operationComboBox = new JComboBox<>(operations);//список

        // Спиннеры для выбора размеров матриц
        SpinnerNumberModel rowsAModel = new SpinnerNumberModel(DEFAULT_SIZE, MIN_MATRIX_SIZE, MAX_MATRIX_SIZE, 1);
        SpinnerNumberModel colsAModel = new SpinnerNumberModel(DEFAULT_SIZE, MIN_MATRIX_SIZE, MAX_MATRIX_SIZE, 1);
        SpinnerNumberModel rowsBModel = new SpinnerNumberModel(DEFAULT_SIZE, MIN_MATRIX_SIZE, MAX_MATRIX_SIZE, 1);
        SpinnerNumberModel colsBModel = new SpinnerNumberModel(DEFAULT_SIZE, MIN_MATRIX_SIZE, MAX_MATRIX_SIZE, 1);
        rowsASpinner = new JSpinner(rowsAModel);
        colsASpinner = new JSpinner(colsAModel);
        rowsBSpinner = new JSpinner(rowsBModel);
        colsBSpinner = new JSpinner(colsBModel);

        // Добавляем компоненты на панель управления
        controlPanel.add(new JLabel("Операция:"));
        controlPanel.add(operationComboBox);//список
        controlPanel.add(new JLabel("Матрица A:"));
        controlPanel.add(new JLabel("Строки:"));
        controlPanel.add(rowsASpinner);
        controlPanel.add(new JLabel("Столбцы:"));
        controlPanel.add(colsASpinner);
        controlPanel.add(new JLabel("Матрица B:"));
        controlPanel.add(new JLabel("Строки:"));
        controlPanel.add(rowsBSpinner);
        controlPanel.add(new JLabel("Столбцы:"));
        controlPanel.add(colsBSpinner);

        // Создаем кнопку вычисления
        JButton calculateButton = new JButton("Вычислить");
        calculateButton.addActionListener(e -> calculate());
        controlPanel.add(calculateButton);

        // Создаем кнопку очистки
        JButton clearButton = new JButton("Очистить");
        clearButton.addActionListener(e -> clearMatrices());
        controlPanel.add(clearButton);

        // Кнопки для работы с файлами
        JButton saveAButton = new JButton("Сохранить A");
        saveAButton.addActionListener(e -> saveMatrixToFile('A'));
        controlPanel.add(saveAButton);

        JButton loadAButton = new JButton("Загрузить A");
        loadAButton.addActionListener(e -> loadMatrixFromFile('A'));
        controlPanel.add(loadAButton);

        JButton saveBButton = new JButton("Сохранить B");
        saveBButton.addActionListener(e -> saveMatrixToFile('B'));
        controlPanel.add(saveBButton);

        JButton loadBButton = new JButton("Загрузить B");
        loadBButton.addActionListener(e -> loadMatrixFromFile('B'));
        controlPanel.add(loadBButton);

        JButton saveAllButton = new JButton("Сохранить все");
        saveAllButton.addActionListener(e -> saveAllMatrices());
        controlPanel.add(saveAllButton);

        JButton copyResultButton = new JButton("Копировать результат");
        copyResultButton.addActionListener(e -> copyResultToClipboard());
        controlPanel.add(copyResultButton);

        JButton pasteToAButton = new JButton("Вставить в A");
        pasteToAButton.addActionListener(e -> pasteFromClipboard('A'));
        controlPanel.add(pasteToAButton);

        JButton pasteToBButton = new JButton("Вставить в B");
        pasteToBButton.addActionListener(e -> pasteFromClipboard('B'));
        controlPanel.add(pasteToBButton);

        // Добавляем панель управления на основную панель
        panel.add(controlPanel);

        // Создаем и добавляем панель матриц
        JPanel matricesPanel = createMatricesPanel();
        panel.add(matricesPanel);

        return panel;
    }

    //панель матриц
    private JPanel createMatricesPanel() {
        JPanel panel = new JPanel(new GridLayout(1, 4, 20, 10));

        // Панель для матрицы A
        JPanel matrixAPanel = new JPanel(new BorderLayout());
        matrixAPanel.setBorder(new TitledBorder("Матрица A"));
        panel.add(matrixAPanel);

        // Панель для матрицы B
        JPanel matrixBPanel = new JPanel(new BorderLayout());
        matrixBPanel.setBorder(new TitledBorder("Матрица B"));
        panel.add(matrixBPanel);

        // Панель для скаляра
        JPanel scalarPanel = new JPanel(new BorderLayout());
        scalarPanel.setBorder(new TitledBorder("Скаляр"));
        scalarField = new JTextField("1.0", 10);//начальное значение 1
        scalarPanel.add(scalarField, BorderLayout.CENTER);
        panel.add(scalarPanel);

        JPanel powerPanel = new JPanel(new BorderLayout());
        powerPanel.setBorder(new TitledBorder("Степень матрицы"));
        powerField = new JTextField("1", 5); // Добавляем новое поле
        powerPanel.add(powerField, BorderLayout.CENTER);
        panel.add(powerPanel);

        return panel;
    }

    private JPanel createResultPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(new TitledBorder("Результат"));
        return panel;
    }

    //визуализация
    private JPanel createVisualizationPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        //панель для рисования
        drawingPanel = new DrawingPanel();
        drawingPanel.setPreferredSize(new Dimension(800, 600));
        drawingPanel.setBackground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(drawingPanel);
        scrollPane.setBorder(new TitledBorder("Геометрическая визуализация"));

        // Панель управления визуализацией
        JPanel controlPanel = new JPanel(new FlowLayout());
        JButton refreshVizButton = new JButton("Обновить визуализацию");
        refreshVizButton.addActionListener(e -> updateVisualization());

        controlPanel.add(refreshVizButton);

        panel.add(controlPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private void setupEventListeners() {
        // При изменении размеров матриц обновляем поля ввода
        rowsASpinner.addChangeListener(e -> updateMatrixSizes());
        colsASpinner.addChangeListener(e -> updateMatrixSizes());
        rowsBSpinner.addChangeListener(e -> updateMatrixSizes());
        colsBSpinner.addChangeListener(e -> updateMatrixSizes());

        // При изменении операции обновляем интерфейс
        operationComboBox.addActionListener(e -> {
            updateUIForOperation();
            autoAdjustMatrixSizes();
        });
    }

    private void setupKeyboardShortcuts() {
        // Ctrl+Enter для вычисления
        KeyStroke calculateKey = KeyStroke.getKeyStroke(KeyEvent.VK_ENTER, InputEvent.CTRL_DOWN_MASK);
        getRootPane().registerKeyboardAction(e -> calculate(), calculateKey, JComponent.WHEN_IN_FOCUSED_WINDOW);

        // Ctrl+L для очистки
        KeyStroke clearKey = KeyStroke.getKeyStroke(KeyEvent.VK_L, InputEvent.CTRL_DOWN_MASK);
        getRootPane().registerKeyboardAction(e -> clearMatrices(), clearKey, JComponent.WHEN_IN_FOCUSED_WINDOW);

        // Ctrl+S для сохранения всех матриц
        KeyStroke saveKey = KeyStroke.getKeyStroke(KeyEvent.VK_S, InputEvent.CTRL_DOWN_MASK);
        getRootPane().registerKeyboardAction(e -> saveAllMatrices(), saveKey, JComponent.WHEN_IN_FOCUSED_WINDOW);
    }

    private void updateMatrixSizes() {
        int rowsA = (int) rowsASpinner.getValue();
        int colsA = (int) colsASpinner.getValue();
        int rowsB = (int) rowsBSpinner.getValue();
        int colsB = (int) colsBSpinner.getValue();

        updateMatrixAInputs(rowsA, colsA);
        updateMatrixBInputs(rowsB, colsB);
    }
    private void updateMatrixInputs(int rowsA, int colsA, int rowsB, int colsB) {

        updateMatrixAInputs(rowsA, colsA);
        updateMatrixBInputs(rowsB, colsB);
        inputPanel.revalidate();
        inputPanel.repaint();
    }


    private void updateMatrixAInputs(int rows, int cols) {
        // СОХРАНИТЬ текущие значения матрицы A
        double[][] savedValues = null;
        if (matrixAFields != null) {
            savedValues = getMatrixFromFields(matrixAFields);
        }

        JPanel matricesPanel = (JPanel) inputPanel.getComponent(1);
        JPanel matrixAPanel = (JPanel) matricesPanel.getComponent(0);
        matrixAPanel.removeAll();
        JScrollPane scrollA = createMatrixGridWithScroll(rows, cols, MATRIX_A_COLOR);
        matrixAPanel.add(scrollA, BorderLayout.CENTER);

        matrixAFields = extractFieldsFromScrollPane(scrollA, rows, cols);

        if (savedValues != null) {
            restoreMatrixValues(savedValues, matrixAFields);
        }

        matrixAPanel.revalidate();
        matrixAPanel.repaint();
    }

    private void updateMatrixBInputs(int rows, int cols) {
        // 1. СОХРАНИТЬ текущие значения матрицы B
        double[][] savedValues = null;
        if (matrixBFields != null) {
            savedValues = getMatrixFromFields(matrixBFields);
        }

        JPanel matricesPanel = (JPanel) inputPanel.getComponent(1);
        JPanel matrixBPanel = (JPanel) matricesPanel.getComponent(1);
        matrixBPanel.removeAll();
        JScrollPane scrollB = createMatrixGridWithScroll(rows, cols, MATRIX_B_COLOR);
        matrixBPanel.add(scrollB, BorderLayout.CENTER);

        matrixBFields = extractFieldsFromScrollPane(scrollB, rows, cols);

        if (savedValues != null) {
            restoreMatrixValues(savedValues, matrixBFields);
        }

        matrixBPanel.revalidate();
        matrixBPanel.repaint();
    }

    // извлечь поля из ScrollPane
    private JTextField[][] extractFieldsFromScrollPane(JScrollPane scrollPane, int rows, int cols) {
        JTextField[][] fields = new JTextField[rows][cols];
        Component view = scrollPane.getViewport().getView();

        if (view instanceof JPanel) {
            JPanel gridPanel = (JPanel) view;
            int index = 0;
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    Component comp = gridPanel.getComponent(index++);
                    if (comp instanceof JTextField) {
                        fields[i][j] = (JTextField) comp;
                    }
                }
            }
        }
        return fields;
    }

    // восстановить значения
    private void restoreMatrixValues(double[][] savedValues, JTextField[][] fields) {
        if (savedValues == null || fields == null) return;

        int savedRows = savedValues.length;
        int savedCols = savedValues[0].length;
        int newRows = fields.length;
        int newCols = fields[0].length;

        // Копируем значения для пересекающихся ячеек
        for (int i = 0; i < Math.min(savedRows, newRows); i++) {
            for (int j = 0; j < Math.min(savedCols, newCols); j++) {
                fields[i][j].setText(String.format("%.2f", savedValues[i][j]));
            }
        }

        // Для новых ячеек устанавливаем значения по умолчанию
        for (int i = 0; i < newRows; i++) {
            for (int j = 0; j < newCols; j++) {
                if (fields[i][j].getText().isEmpty()) {
                    fields[i][j].setText((i < savedRows && j < savedCols) ?
                            String.format("%.2f", savedValues[i][j]) :
                            (i == j ? "1" : "0"));
                }
            }
        }
    }

    private JPanel createMatrixGrid(int rows, int cols, Color color) {
        JPanel panel = new JPanel(new GridLayout(rows, cols, 1, 1));
        panel.setBorder(new LineBorder(color, 2));
        panel.setPreferredSize(new Dimension(cols * 50, rows * 30));

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                panel.add(createMatrixField(i, j));
            }
        }

        return panel;
    }

    private JTextField createMatrixField(int row, int col) {
        JTextField field = new JTextField(4);
        field.setText((row == col && row < 3 && col < 3) ? "1" : "0");
        field.setHorizontalAlignment(JTextField.CENTER);
        field.setFont(new Font("Monospaced", Font.PLAIN, 11));
        field.setToolTipText("[" + (row + 1) + "][" + (col + 1) + "]");
        return field;
    }

    private JScrollPane createMatrixGridWithScroll(int rows, int cols, Color color) {
        JPanel matrixPanel = createMatrixGrid(rows, cols, color);
        JScrollPane scrollPane = new JScrollPane(matrixPanel);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setPreferredSize(new Dimension(300, 200));
        scrollPane.setBorder(new LineBorder(color, 2));
        return scrollPane;
    }

    private void updateUIForOperation() {
        String operation = (String) operationComboBox.getSelectedItem();

        boolean enableB = !(operation.equals("Умножение на скаляр") ||
                operation.equals("Определитель матрицы A") ||
                operation.equals("Транспонирование матрицы A") ||
                operation.equals("Обратная матрица A") ||
                operation.equals("Матрица A в степени n") ||
                operation.equals("Ранг матрицы A") ||
                operation.equals("Ступенчатый вид матрицы A"));

        boolean enablePower = operation.equals("Матрица A в степени n");

        rowsBSpinner.setEnabled(enableB);
        colsBSpinner.setEnabled(enableB);

        JPanel matricesPanel = (JPanel) inputPanel.getComponent(1);
        matricesPanel.getComponent(3).setVisible(enablePower); // 4-я панель (степень)
    }

    private void autoAdjustMatrixSizes() {
        String operation = (String) operationComboBox.getSelectedItem();

        if ("Умножение матриц".equals(operation)) {
            int colsA = (int) colsASpinner.getValue();
            int rowsB = (int) rowsBSpinner.getValue();

            if (colsA != rowsB) {
                int choice = JOptionPane.showConfirmDialog(this,
                        "Для умножения число столбцов A должно равняться числу строк B.\n" +
                                "Автоматически изменить размер матрицы B на " + colsA + "x" + (int) colsBSpinner.getValue() + "?",
                        "Настройка размеров", JOptionPane.YES_NO_OPTION);

                if (choice == JOptionPane.YES_OPTION) {
                    rowsBSpinner.setValue(colsA);
                    updateMatrixSizes();
                }
            }
        }
    }

    private void calculate() {
        try {
            String operation = (String) operationComboBox.getSelectedItem();
            double[][] matrixA = getMatrixFromFields(matrixAFields);
            double[][] matrixB = getMatrixFromFields(matrixBFields);

            //ОБРАБОТКА СКАЛЯРА
            String scalarText = scalarField.getText().trim();
            if (scalarText.isEmpty()) {
                scalarText = "1.0";
            }
            // Заменяем запятую на точку и удаляем лишние пробелы
            scalarText = scalarText.replace(',', '.');
            // Удаляем все пробелы (на случай, если пользователь ввел "1 , 00")
            scalarText = scalarText.replaceAll("\\s+", "");

            double scalar = Double.parseDouble(scalarText);

            double[][] result = null;
            String explanation = "";

            switch (operation) {
                case "Сложение матриц":
                    if (areMatricesCompatibleForAddSub(matrixA, matrixB)) {
                        result = addMatrices(matrixA, matrixB);
                        explanation = "Сложение матриц: A + B = C\n" +
                                "Каждый элемент результирующей матрицы равен сумме соответствующих элементов матриц A и B.";
                    } else {
                        showError("Матрицы должны быть одного размера для сложения!");
                        return;
                    }
                    break;

                case "Вычитание матриц":
                    if (areMatricesCompatibleForAddSub(matrixA, matrixB)) {
                        result = subtractMatrices(matrixA, matrixB);
                        explanation = "Вычитание матриц: A - B = C\n" +
                                "Каждый элемент результирующей матрицы равен разности соответствующих элементов матриц A и B.";
                    } else {
                        showError("Матрицы должны быть одного размера для вычитания!");
                        return;
                    }
                    break;

                case "Умножение матриц":
                    if (areMatricesCompatibleForMultiply(matrixA, matrixB)) {
                        result = multiplyMatrices(matrixA, matrixB);
                        explanation = "Умножение матриц: A × B = C\n" +
                                "Элемент C[i][j] = Σ(A[i][k] * B[k][j]) для k от 0 до n-1";
                    } else {
                        showError("Число столбцов матрицы A должно равняться числу строк матрицы B!");
                        return;
                    }
                    break;

                case "Умножение на скаляр":
                    result = multiplyByScalar(matrixA, scalar);
                    explanation = "Умножение на скаляр: k × A = C\n" +
                            "Каждый элемент матрицы A умножается на скаляр k.";
                    break;

                case "Определитель матрицы A":
                    if (matrixA.length == matrixA[0].length) {
                        double det = calculateDeterminant(matrixA);
                        explanation = "Определитель матрицы A: det(A) = " + String.format("%.4f", det) +
                                "\nОпределитель характеризует масштабирование площади/объема при линейном преобразовании.";
                        showResult(new double[][]{{det}}, "Определитель");
                    } else {
                        showError("Матрица должна быть квадратной для вычисления определителя!");
                        return;
                    }
                    break;

                case "Транспонирование матрицы A":
                    result = transposeMatrix(matrixA);
                    explanation = "Транспонирование: A^T = C\n" +
                            "Строки становятся столбцами, столбцы - строками.";
                    break;
                case "Обратная матрица A":
                    if (matrixA.length == matrixA[0].length) {
                        try {
                            result = inverseMatrix(matrixA);
                            explanation = "Обратная матрица: A⁻¹ = C\n" +
                                    "Свойство: A × A⁻¹ = I (единичная матрица)\n" +
                                    "Определитель: " + String.format("%.4f", calculateDeterminant(matrixA));
                        } catch (ArithmeticException e) {
                            showError("Матрица вырожденная! Определитель = 0.");
                            return;
                        }
                    } else {
                        showError("Матрица должна быть квадратной для нахождения обратной!");
                        return;
                    }
                    break;

                case "Матрица A в степени n":
                    if (matrixA.length == matrixA[0].length) {
                        try {
                            // Получаем степень из поля powerField
                            int power = Integer.parseInt(powerField.getText().trim());
                            if (power < 0) {
                                showError("Степень должна быть неотрицательным целым числом!");
                                return;
                            }
                            result = matrixPower(matrixA, power);
                            explanation = "Матрица A в степени " + power + ": A^" + power + " = C\n" +
                                    "Для n > 1: A^n = A × A × ... × A (n раз)";
                        } catch (NumberFormatException e) {
                            showError("Введите корректную целую степень!");
                            return;
                        }
                    } else {
                        showError("Матрица должна быть квадратной для возведения в степень!");
                        return;
                    }
                    break;

                case "Ранг матрицы A":
                    int rank = matrixRank(matrixA);
                    explanation = "Ранг матрицы A: rank(A) = " + rank + "\n" +
                            "Ранг - максимальное число линейно независимых строк/столбцов.\n" +
                            "Для матрицы " + matrixA.length + "x" + matrixA[0].length +
                            ", максимальный ранг: " + Math.min(matrixA.length, matrixA[0].length);
                    showResult(new double[][]{{rank}}, "Ранг матрицы");
                    break;

                case "Ступенчатый вид матрицы A":
                    result = rowEchelonForm(matrixA);
                    explanation = "Ступенчатый вид (Row Echelon Form) матрицы A:\n" +
                            "1. Все нулевые строки внизу\n" +
                            "2. Первый ненулевой элемент строки (ведущий) = 1\n" +
                            "3. Ведущий элемент каждой строки правее ведущего элемента предыдущей строки";
                    break;
            }

            if (result != null) {
                showResult(result, "Результат");
                explanationArea.setText(explanation);
                updateVisualization();
                tabbedPane.setSelectedIndex(1);
            }

        } catch (NumberFormatException e) {
            showError("Пожалуйста, введите корректные числовые значения!\n" +
                    "Ошибка: " + e.getMessage() +
                    "\nПример правильного формата: 1.5 или 1,5");
        } catch (Exception e) {
            showError("Ошибка при вычислении: " + e.getMessage());
        }
    }

    private double[][] getMatrixFromFields(JTextField[][] fields) {
        int rows = fields.length;
        int cols = fields[0].length;
        double[][] matrix = new double[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                String text = fields[i][j].getText().trim();
                if (text.isEmpty()) {
                    matrix[i][j] = 0;
                } else {
                    try {
                        // Заменяем запятую на точку и удаляем пробелы
                        text = text.replace(',', '.')
                                .replaceAll("\\s+", "");
                        matrix[i][j] = Double.parseDouble(text);
                    } catch (NumberFormatException e) {
                        // Если не удалось распарсить, показываем ошибку
                        showError("Некорректное значение в ячейке [" + (i+1) + "][" + (j+1) + "]: '" +
                                fields[i][j].getText() + "'\nИспользуйте числа в формате: 1.5 или 1,5");
                        // Можно установить 0 или бросить исключение
                        matrix[i][j] = 0;
                    }
                }
            }
        }

        return matrix;
    }

    private void showResult(double[][] result, String title) {
        resultPanel.removeAll();

        JPanel resultMatrixPanel = new JPanel(new BorderLayout());
        resultMatrixPanel.setBorder(new TitledBorder(title));

        JPanel resultGrid = new JPanel(new GridLayout(result.length, result[0].length, 1, 1));
        resultGrid.setBorder(new LineBorder(RESULT_COLOR, 2));
        resultGrid.setPreferredSize(new Dimension(result[0].length * 60, result.length * 35));

        resultFields = new JTextField[result.length][result[0].length];
        DecimalFormat df = new DecimalFormat("#0.#####");

        for (int i = 0; i < result.length; i++) {
            for (int j = 0; j < result[0].length; j++) {
                resultFields[i][j] = new JTextField(6);
                resultFields[i][j].setText(df.format(result[i][j]));
                resultFields[i][j].setEditable(false);
                resultFields[i][j].setHorizontalAlignment(JTextField.CENTER);
                resultFields[i][j].setBackground(new Color(240, 255, 240));
                resultFields[i][j].setFont(new Font("Monospaced", Font.PLAIN, 11));
                resultGrid.add(resultFields[i][j]);
            }
        }

        JScrollPane scrollPane = new JScrollPane(resultGrid);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);

        resultMatrixPanel.add(scrollPane, BorderLayout.CENTER);
        resultPanel.add(resultMatrixPanel, BorderLayout.CENTER);

        resultPanel.revalidate();
        resultPanel.repaint();
    }

    private void clearMatrices() {
        clearMatrixFields(matrixAFields);
        clearMatrixFields(matrixBFields);
        scalarField.setText("1.0");
        resultPanel.removeAll();
        resultPanel.revalidate();
        resultPanel.repaint();
        explanationArea.setText("");
    }

    private void clearMatrixFields(JTextField[][] fields) {
        if (fields != null) {
            for (int i = 0; i < fields.length; i++) {
                for (int j = 0; j < fields[i].length; j++) {
                    fields[i][j].setText(i == j ? "1" : "0");
                }
            }
        }
    }

    private void updateVisualization() {
        if (drawingPanel != null) {
            drawingPanel.setMatrices(
                    getMatrixFromFields(matrixAFields),
                    getMatrixFromFields(matrixBFields),
                    resultFields != null ? getMatrixFromFields(resultFields) : null,
                    (String) operationComboBox.getSelectedItem()
            );
            drawingPanel.repaint();
        }
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Ошибка", JOptionPane.ERROR_MESSAGE);
    }

    // Математические опрерации
    private double[][] addMatrices(double[][] A, double[][] B) {
        int rows = A.length;
        int cols = A[0].length;
        double[][] result = new double[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[i][j] = A[i][j] + B[i][j];
            }
        }

        return result;
    }

    private double[][] subtractMatrices(double[][] A, double[][] B) {
        int rows = A.length;
        int cols = A[0].length;
        double[][] result = new double[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[i][j] = A[i][j] - B[i][j];
            }
        }

        return result;
    }

    private double[][] multiplyMatrices(double[][] A, double[][] B) {
        int rowsA = A.length;
        int colsA = A[0].length;
        int colsB = B[0].length;
        double[][] result = new double[rowsA][colsB];

        for (int i = 0; i < rowsA; i++) {
            for (int j = 0; j < colsB; j++) {
                for (int k = 0; k < colsA; k++) {
                    result[i][j] += A[i][k] * B[k][j];
                }
            }
        }

        return result;
    }

    private double[][] multiplyByScalar(double[][] matrix, double scalar) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        double[][] result = new double[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[i][j] = matrix[i][j] * scalar;
            }
        }

        return result;
    }

    private double calculateDeterminant(double[][] matrix) {
        int n = matrix.length;

        if (n == 1) return matrix[0][0];
        if (n == 2) return matrix[0][0] * matrix[1][1] - matrix[0][1] * matrix[1][0];

        double determinant = 0;
        for (int i = 0; i < n; i++) {
            double[][] minor = getMinor(matrix, 0, i);
            determinant += matrix[0][i] * Math.pow(-1, i) * calculateDeterminant(minor);
        }

        return determinant;
    }

    private double[][] getMinor(double[][] matrix, int row, int col) {
        int n = matrix.length;
        double[][] minor = new double[n-1][n-1];

        int r = 0;
        for (int i = 0; i < n; i++) {
            if (i == row) continue;
            int c = 0;
            for (int j = 0; j < n; j++) {
                if (j == col) continue;
                minor[r][c] = matrix[i][j];
                c++;
            }
            r++;
        }

        return minor;
    }

    private double[][] transposeMatrix(double[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        double[][] result = new double[cols][rows];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[j][i] = matrix[i][j];
            }
        }

        return result;
    }

    private boolean areMatricesCompatibleForAddSub(double[][] A, double[][] B) {
        return A.length == B.length && A[0].length == B[0].length;
    }

    private boolean areMatricesCompatibleForMultiply(double[][] A, double[][] B) {
        return A[0].length == B.length;
    }

    // Найти обратную матрицу
    private double[][] inverseMatrix(double[][] matrix) {
        int n = matrix.length;

        // Проверяем, что матрица квадратная
        if (n != matrix[0].length) {
            throw new IllegalArgumentException("Матрица должна быть квадратной");
        }

        // Проверяем определитель
        double det = calculateDeterminant(matrix);
        if (Math.abs(det) < 1e-10) {
            throw new ArithmeticException("Матрица вырожденная (определитель = 0)");
        }

        // Метод присоединенной матрицы
        if (n == 1) {
            return new double[][]{{1.0 / matrix[0][0]}};
        }

        if (n == 2) {
            double[][] inverse = new double[2][2];
            inverse[0][0] = matrix[1][1] / det;
            inverse[0][1] = -matrix[0][1] / det;
            inverse[1][0] = -matrix[1][0] / det;
            inverse[1][1] = matrix[0][0] / det;
            return inverse;
        }

        // Для матриц большего размера используем метод Гаусса
        return inverseByGauss(matrix);
    }

    // Метод Гаусса для нахождения обратной матрицы
    private double[][] inverseByGauss(double[][] matrix) {
        int n = matrix.length;

        // Создаем расширенную матрицу [A|I]
        double[][] augmented = new double[n][2 * n];

        for (int i = 0; i < n; i++) {
            System.arraycopy(matrix[i], 0, augmented[i], 0, n);
            augmented[i][n + i] = 1.0;
        }

        // Прямой ход метода Гаусса
        for (int i = 0; i < n; i++) {
            // Поиск максимального элемента в столбце
            int maxRow = i;
            double maxVal = Math.abs(augmented[i][i]);
            for (int k = i + 1; k < n; k++) {
                if (Math.abs(augmented[k][i]) > maxVal) {
                    maxVal = Math.abs(augmented[k][i]);
                    maxRow = k;
                }
            }

            // Меняем строки местами
            if (maxRow != i) {
                double[] temp = augmented[i];
                augmented[i] = augmented[maxRow];
                augmented[maxRow] = temp;
            }

            // Нормализуем строку
            double pivot = augmented[i][i];
            if (Math.abs(pivot) < 1e-10) {
                throw new ArithmeticException("Матрица вырожденная");
            }

            for (int j = 0; j < 2 * n; j++) {
                augmented[i][j] /= pivot;
            }

            // Обнуляем столбец в других строках
            for (int k = 0; k < n; k++) {
                if (k != i) {
                    double factor = augmented[k][i];
                    for (int j = 0; j < 2 * n; j++) {
                        augmented[k][j] -= factor * augmented[i][j];
                    }
                }
            }
        }

        // Извлекаем обратную матрицу
        double[][] inverse = new double[n][n];
        for (int i = 0; i < n; i++) {
            System.arraycopy(augmented[i], n, inverse[i], 0, n);
        }

        return inverse;
    }

    // Возведение матрицы в степень
    private double[][] matrixPower(double[][] matrix, int power) {
        int n = matrix.length;

        if (power == 0) {
            // Единичная матрица
            double[][] identity = new double[n][n];
            for (int i = 0; i < n; i++) {
                identity[i][i] = 1.0;
            }
            return identity;
        }

        if (power == 1) {
            return copyMatrix(matrix);
        }

        // Быстрое возведение в степень
        if (power % 2 == 0) {
            double[][] halfPower = matrixPower(matrix, power / 2);
            return multiplyMatrices(halfPower, halfPower);
        } else {
            double[][] halfPower = matrixPower(matrix, (power - 1) / 2);
            double[][] temp = multiplyMatrices(halfPower, halfPower);
            return multiplyMatrices(temp, matrix);
        }
    }

    // Копирование матрицы
    private double[][] copyMatrix(double[][] matrix) {
        double[][] copy = new double[matrix.length][matrix[0].length];
        for (int i = 0; i < matrix.length; i++) {
            System.arraycopy(matrix[i], 0, copy[i], 0, matrix[0].length);
        }
        return copy;
    }

    // Ранг матрицы (метод Гаусса)
    private int matrixRank(double[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        double[][] copy = copyMatrix(matrix);

        int rank = 0;
        int row = 0, col = 0;

        while (row < rows && col < cols) {
            // Поиск ненулевого элемента в столбце
            int pivotRow = -1;
            for (int i = row; i < rows; i++) {
                if (Math.abs(copy[i][col]) > 1e-10) {
                    pivotRow = i;
                    break;
                }
            }

            if (pivotRow == -1) {
                col++;
                continue;
            }

            // Меняем строки местами
            if (pivotRow != row) {
                double[] temp = copy[row];
                copy[row] = copy[pivotRow];
                copy[pivotRow] = temp;
            }

            // Нормализуем строку
            double pivot = copy[row][col];
            for (int j = col; j < cols; j++) {
                copy[row][j] /= pivot;
            }

            // Обнуляем столбец в других строках
            for (int i = 0; i < rows; i++) {
                if (i != row && Math.abs(copy[i][col]) > 1e-10) {
                    double factor = copy[i][col];
                    for (int j = col; j < cols; j++) {
                        copy[i][j] -= factor * copy[row][j];
                    }
                }
            }

            rank++;
            row++;
            col++;
        }

        return rank;
    }

    // Приведение к ступенчатому виду (метод Гаусса)
    private double[][] rowEchelonForm(double[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        double[][] result = copyMatrix(matrix);

        int lead = 0;

        for (int r = 0; r < rows; r++) {
            if (lead >= cols) break;

            int i = r;
            while (Math.abs(result[i][lead]) < 1e-10) {
                i++;
                if (i == rows) {
                    i = r;
                    lead++;
                    if (lead == cols) return result;
                }
            }

            // Меняем строки местами
            double[] temp = result[r];
            result[r] = result[i];
            result[i] = temp;

            // Нормализуем строку
            double lv = result[r][lead];
            if (Math.abs(lv) > 1e-10) {
                for (int j = 0; j < cols; j++) {
                    result[r][j] /= lv;
                }
            }

            // Обнуляем столбец в других строках
            for (int k = 0; k < rows; k++) {
                if (k != r && Math.abs(result[k][lead]) > 1e-10) {
                    double factor = result[k][lead];
                    for (int j = 0; j < cols; j++) {
                        result[k][j] -= factor * result[r][j];
                    }
                }
            }

            lead++;
        }

        // Округляем очень маленькие числа до нуля
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (Math.abs(result[i][j]) < 1e-10) {
                    result[i][j] = 0.0;
                }
            }
        }

        return result;
    }

    // ВНУТРЕННИЙ КЛАСС ДЛЯ ВИЗУАЛИЗАЦИИ
    class DrawingPanel extends JPanel {
        private double[][] matrixA;
        private double[][] matrixB;
        private double[][] result;
        private String operation;

        public void setMatrices(double[][] A, double[][] B, double[][] res, String op) {
            this.matrixA = A;
            this.matrixB = B;
            this.result = res;
            this.operation = op;
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int width = getWidth();
            int height = getHeight();

            // Заголовок
            g2d.setFont(new Font("Arial", Font.BOLD, 16));
            g2d.setColor(Color.BLACK);
            g2d.drawString("Геометрическая интерпретация: " + operation, 20, 30);

            // Визуализация для 2D и 3D матриц
            if (matrixA != null && matrixA.length == matrixA[0].length) {
                if (matrixA.length == 2) {
                    draw2DTransformation(g2d, width, height);
                } else if (matrixA.length == 3) {
                    draw3DTransformation(g2d, width, height);
                } else {
                    drawMatrixRepresentation(g2d, width, height);
                }
            } else {
                g2d.setFont(new Font("Arial", Font.PLAIN, 14));
                g2d.drawString("Визуализация доступна для квадратных матриц 2x2 и 3x3",
                        width/2 - 150, height/2);
                drawMatrixRepresentation(g2d, width, height);
            }
        }

        private void draw2DTransformation(Graphics2D g2d, int width, int height) {
            int centerX = width / 2;
            int centerY = height / 2;
            int scale = 50;

            // Исходные векторы базиса
            Point2D.Double[] basisVectors = {
                    new Point2D.Double(1, 0),
                    new Point2D.Double(0, 1)
            };

            // Преобразованные векторы
            Point2D.Double[] transformedVectorsA = transformVectors(basisVectors, matrixA);

            // Рисуем исходный базис
            g2d.setColor(Color.GRAY);
            g2d.setStroke(new BasicStroke(1, BasicStroke.CAP_BUTT, BasicStroke.JOIN_BEVEL, 0, new float[]{5}, 0));
            drawBasis(g2d, centerX - 150, centerY, basisVectors, scale, "Исходный базис");

            // Рисуем преобразование A
            g2d.setColor(MATRIX_A_COLOR);
            g2d.setStroke(new BasicStroke(2));
            drawBasis(g2d, centerX + 150, centerY, transformedVectorsA, scale, "Матрица A");

            // Подписи (в фиксированных позициях)
            g2d.setColor(Color.BLACK);
            g2d.setFont(new Font("Arial", Font.PLAIN, 12));
            g2d.drawString("Стрелки показывают преобразование базисных векторов", 20, height - 80);
            g2d.drawString("Красный - вектор i, Синий - вектор j", 20, height - 60);

            // Информация о матрице
            if (matrixA != null) {
                g2d.drawString(String.format("Матрица A: [%.2f, %.2f; %.2f, %.2f]",
                                matrixA[0][0], matrixA[0][1], matrixA[1][0], matrixA[1][1]),
                        20, height - 40);
            }
        }


        private void drawBasis(Graphics2D g2d, int centerX, int centerY,
                               Point2D.Double[] vectors, int scale, String label) {
            // Вектор i (красный)
            g2d.setColor(Color.RED);
            int x1 = centerX + (int)(vectors[0].x * scale);
            int y1 = centerY - (int)(vectors[0].y * scale);
            g2d.drawLine(centerX, centerY, x1, y1);
            drawArrow(g2d, centerX, centerY, x1, y1);
            g2d.drawString("i", x1 + (x1 > centerX ? 5 : -15),
                    y1 + (y1 < centerY ? -5 : 15));

            // Вектор j (синий)
            g2d.setColor(Color.BLUE);
            int x2 = centerX + (int)(vectors[1].x * scale);
            int y2 = centerY - (int)(vectors[1].y * scale);
            g2d.drawLine(centerX, centerY, x2, y2);
            drawArrow(g2d, centerX, centerY, x2, y2);
            g2d.drawString("j", x2 + (x2 > centerX ? 5 : -15),
                    y2 + (y2 < centerY ? -5 : 15));

            // Подпись системы
            g2d.setColor(Color.BLACK);
            g2d.drawString(label, centerX - 40, centerY + 80);
        }

        private void draw3DTransformation(Graphics2D g2d, int width, int height) {
            int centerX = width / 2;
            int centerY = height / 2;
            int scale = 40;

            // Создаем 3D базисные векторы
            Point3D[] basisVectors = {
                    new Point3D(1, 0, 0),  // i (красный)
                    new Point3D(0, 1, 0),  // j (зеленый)
                    new Point3D(0, 0, 1)   // k (синий)
            };

            // Преобразуем с помощью матрицы A
            Point3D[] transformedVectors = new Point3D[3];
            for (int i = 0; i < 3; i++) {
                double x = matrixA[0][0] * basisVectors[i].x +
                        matrixA[0][1] * basisVectors[i].y +
                        matrixA[0][2] * basisVectors[i].z;
                double y = matrixA[1][0] * basisVectors[i].x +
                        matrixA[1][1] * basisVectors[i].y +
                        matrixA[1][2] * basisVectors[i].z;
                double z = matrixA[2][0] * basisVectors[i].x +
                        matrixA[2][1] * basisVectors[i].y +
                        matrixA[2][2] * basisVectors[i].z;
                transformedVectors[i] = new Point3D(x, y, z);
            }

            //исходный базис (прозрачный)
            draw3DBasis(g2d, centerX - 150, centerY, basisVectors, scale, Color.GRAY, "Исходный базис");

            //преобразованный базис
            Color[] colors = {Color.RED, Color.GREEN, Color.BLUE};
            draw3DBasis(g2d, centerX + 150, centerY, transformedVectors, scale, colors, "Матрица A");

            g2d.setColor(Color.BLACK);
            g2d.setFont(new Font("Arial", Font.PLAIN, 12));

            g2d.drawString("Красный - вектор i (ось X)", 20, 50);
            g2d.drawString("Зеленый - вектор j (ось Y)", 20, 70);
            g2d.drawString("Синий - вектор k (ось Z)", 20, 90);

            // Информация о матрице
            if (matrixA != null) {
                g2d.drawString("Матрица A:", 20, 120);
                g2d.drawString(String.format("[%.2f, %.2f, %.2f]",
                        matrixA[0][0], matrixA[0][1], matrixA[0][2]), 20, 140);
                g2d.drawString(String.format("[%.2f, %.2f, %.2f]",
                        matrixA[1][0], matrixA[1][1], matrixA[1][2]), 20, 160);
                g2d.drawString(String.format("[%.2f, %.2f, %.2f]",
                        matrixA[2][0], matrixA[2][1], matrixA[2][2]), 20, 180);
            }
        }

        private void draw3DBasis(Graphics2D g2d, int centerX, int centerY,
                                 Point3D[] vectors, int scale, Color[] colors, String label) {
            // Проекция 3D в 2D (изометрическая проекция)
            double angle = Math.PI / 6; // 30 градусов

            for (int i = 0; i < vectors.length; i++) {
                g2d.setColor(colors[i]);

                // Проекция на экран
                double xProj = vectors[i].x * Math.cos(angle) - vectors[i].z * Math.sin(angle);
                double yProj = vectors[i].y -
                        (vectors[i].x * Math.sin(angle) + vectors[i].z * Math.cos(angle)) * 0.5;

                int x1 = centerX + (int)(xProj * scale);
                int y1 = centerY - (int)(yProj * scale);

                // Рисуем вектор
                g2d.setStroke(new BasicStroke(2));
                g2d.drawLine(centerX, centerY, x1, y1);

                // Стрелка
                drawArrow(g2d, centerX, centerY, x1, y1);

                // Подпись вектора - смещаем в зависимости от направления
                String[] vectorLabels = {"i", "j", "k"};
                int labelOffsetX = 10;
                int labelOffsetY = -10;

                // Корректируем позицию подписи в зависимости от направления вектора
                if (x1 < centerX) labelOffsetX = -25;
                if (y1 > centerY) labelOffsetY = 15;

                g2d.drawString(vectorLabels[i], x1 + labelOffsetX, y1 + labelOffsetY);
            }

            // Подпись системы - под базисом, а не сверху
            g2d.setColor(Color.BLACK);
            g2d.setFont(new Font("Arial", Font.BOLD, 14));
            g2d.drawString(label, centerX - 40, centerY + 150);
        }

        private void draw3DBasis(Graphics2D g2d, int centerX, int centerY,
                                 Point3D[] vectors, int scale, Color color, String label) {
            Color[] colors = {color, color, color};
            draw3DBasis(g2d, centerX, centerY, vectors, scale, colors, label);
        }

        private void drawArrow(Graphics2D g2d, int x1, int y1, int x2, int y2) {
            double dx = x2 - x1, dy = y2 - y1;
            double length = Math.sqrt(dx*dx + dy*dy);
            double angle = Math.atan2(dy, dx);

            // Размер стрелки
            int arrowLength = 10;
            int arrowWidth = 6;

            // Координаты стрелки
            double x3 = x2 - arrowLength * Math.cos(angle - Math.PI/6);
            double y3 = y2 - arrowLength * Math.sin(angle - Math.PI/6);
            double x4 = x2 - arrowLength * Math.cos(angle + Math.PI/6);
            double y4 = y2 - arrowLength * Math.sin(angle + Math.PI/6);

            // Рисуем стрелку
            Polygon arrowHead = new Polygon();
            arrowHead.addPoint(x2, y2);
            arrowHead.addPoint((int)x3, (int)y3);
            arrowHead.addPoint((int)x4, (int)y4);

            g2d.fill(arrowHead);
        }

        // Вспомогательный класс для 3D точек
        class Point3D {
            double x, y, z;
            Point3D(double x, double y, double z) {
                this.x = x; this.y = y; this.z = z;
            }
        }

        private Point2D.Double[] transformVectors(Point2D.Double[] vectors, double[][] matrix) {
            Point2D.Double[] result = new Point2D.Double[vectors.length];
            for (int i = 0; i < vectors.length; i++) {
                double x = matrix[0][0] * vectors[i].x + matrix[0][1] * vectors[i].y;
                double y = matrix[1][0] * vectors[i].x + matrix[1][1] * vectors[i].y;
                result[i] = new Point2D.Double(x, y);
            }
            return result;
        }

        private void drawMatrixRepresentation(Graphics2D g2d, int width, int height) {
            int startX = 50;
            int startY = 100;
            int cellSize = 40;
            int spacing = 50;

            // Рисуем матрицу A
            if (matrixA != null) {
                drawMatrix(g2d, matrixA, "Матрица A", startX, startY, cellSize, MATRIX_A_COLOR);
            }

            // Рисуем матрицу B
            if (matrixB != null && !"Умножение на скаляр".equals(operation) &&
                    !"Определитель матрицы A".equals(operation) &&
                    !"Транспонирование матрицы A".equals(operation)) {
                int bX = startX + matrixA[0].length * cellSize + spacing + 50;
                drawMatrix(g2d, matrixB, "Матрица B", bX, startY, cellSize, MATRIX_B_COLOR);
            }

            // Рисуем результат
            if (result != null) {
                int maxWidth = Math.max(
                        matrixA != null ? matrixA[0].length * cellSize : 0,
                        matrixB != null ? matrixB[0].length * cellSize : 0
                );
                int resultX = startX + (maxWidth / 2) - (result[0].length * cellSize / 2);
                drawMatrix(g2d, result, "Результат", resultX, startY + 200, cellSize, RESULT_COLOR);
            }
        }

        private void drawMatrix(Graphics2D g2d, double[][] matrix, String title,
                                int startX, int startY, int cellSize, Color color) {
            g2d.setColor(color);
            g2d.setFont(new Font("Arial", Font.BOLD, 14));
            g2d.drawString(title, startX, startY - 10);

            int rows = matrix.length;
            int cols = matrix[0].length;

            // Рисуем скобки
            g2d.setStroke(new BasicStroke(2));
            g2d.drawLine(startX, startY, startX, startY + rows * cellSize);
            g2d.drawLine(startX + cols * cellSize + 10, startY,
                    startX + cols * cellSize + 10, startY + rows * cellSize);

            // Рисуем элементы
            g2d.setFont(new Font("Arial", Font.PLAIN, 12));
            DecimalFormat df = new DecimalFormat("0.##");
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    int x = startX + j * cellSize + 15;
                    int y = startY + i * cellSize + 25;
                    g2d.drawString(df.format(matrix[i][j]), x, y);
                }
            }
        }

    }

    // работа с файлами
    private void saveMatrixToFile(char matrixType) {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Сохранить матрицу");

        int result = fileChooser.showSaveDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            try {
                java.io.File file = fileChooser.getSelectedFile();
                String filePath = file.getAbsolutePath();

                // Добавляем расширение .txt если его нет
                if (!filePath.toLowerCase().endsWith(".txt")) {
                    filePath += ".txt";
                    file = new java.io.File(filePath);
                }

                double[][] matrix;
                String matrixName;

                if (matrixType == 'A') {
                    matrix = getMatrixFromFields(matrixAFields);
                    matrixName = "Матрица A";
                } else {
                    matrix = getMatrixFromFields(matrixBFields);
                    matrixName = "Матрица B";
                }

                FileManager.saveMatrixToFile(matrix, filePath);
                JOptionPane.showMessageDialog(this,
                        matrixName + " успешно сохранена в файл: " + file.getName(),
                        "Успех", JOptionPane.INFORMATION_MESSAGE);

            } catch (java.io.IOException ex) {
                JOptionPane.showMessageDialog(this,
                        "Ошибка при сохранении файла: " + ex.getMessage(),
                        "Ошибка", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void loadMatrixFromFile(char matrixType) {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Загрузить матрицу");

        int result = fileChooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            try {
                java.io.File file = fileChooser.getSelectedFile();
                double[][] matrix = FileManager.loadMatrixFromFile(file.getAbsolutePath());

                // Обновляем размеры спиннеров
                if (matrixType == 'A') {
                    rowsASpinner.setValue(matrix.length);
                    colsASpinner.setValue(matrix[0].length);

                    updateMatrixAInputs(matrix.length, matrix[0].length); // ← ИЗМЕНИТЬ
                    fillMatrixFields(matrixAFields, matrix);
                } else {
                    rowsBSpinner.setValue(matrix.length);
                    colsBSpinner.setValue(matrix[0].length);

                    updateMatrixBInputs(matrix.length, matrix[0].length); // ← ИЗМЕНИТЬ
                    fillMatrixFields(matrixBFields, matrix);
                }

                JOptionPane.showMessageDialog(this,
                        "Матрица успешно загружена из файла: " + file.getName(),
                        "Успех", JOptionPane.INFORMATION_MESSAGE);

            } catch (java.io.IOException | NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                        "Ошибка при загрузке файла: " + ex.getMessage(),
                        "Ошибка", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void fillMatrixFields(JTextField[][] fields, double[][] matrix) {
        if (fields == null || matrix == null) return;

        for (int i = 0; i < fields.length; i++) {
            for (int j = 0; j < fields[0].length; j++) {
                if (i < matrix.length && j < matrix[0].length) {
                    fields[i][j].setText(String.format("%.2f", matrix[i][j]));
                }
            }
        }
    }

    private void saveAllMatrices() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Сохранить все матрицы");

        int result = fileChooser.showSaveDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            try {
                java.io.File file = fileChooser.getSelectedFile();
                String filePath = file.getAbsolutePath();

                // Добавляем расширение .mat если его нет
                if (!filePath.toLowerCase().endsWith(".mat")) {
                    filePath += ".mat";
                    file = new java.io.File(filePath);
                }

                double[][] matrixA = getMatrixFromFields(matrixAFields);
                double[][] matrixB = getMatrixFromFields(matrixBFields);

                FileManager.saveMatricesToFile(matrixA, matrixB, filePath);
                JOptionPane.showMessageDialog(this,
                        "Все матрицы успешно сохранены в файл: " + file.getName(),
                        "Успех", JOptionPane.INFORMATION_MESSAGE);

            } catch (java.io.IOException ex) {
                JOptionPane.showMessageDialog(this,
                        "Ошибка при сохранении файла: " + ex.getMessage(),
                        "Ошибка", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void copyResultToClipboard() {
        if (resultFields == null) {
            showError("Нет результата для копирования!");
            return;
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < resultFields.length; i++) {
            for (int j = 0; j < resultFields[0].length; j++) {
                sb.append(resultFields[i][j].getText());
                if (j < resultFields[0].length - 1) sb.append("\t");
            }
            if (i < resultFields.length - 1) sb.append("\n");
        }

        StringSelection stringSelection = new StringSelection(sb.toString());
        Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
        clipboard.setContents(stringSelection, null);

        JOptionPane.showMessageDialog(this, "Результат скопирован в буфер обмена!");
    }

    private void pasteFromClipboard(char matrixType) {
        try {
            Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
            String data = (String) clipboard.getData(DataFlavor.stringFlavor);

            double[][] matrix = parseMatrixFromString(data);
            if (matrix == null) {
                showError("Не удалось распознать матрицу в буфере обмена!");
                return;
            }

            if (matrixType == 'A') {
                rowsASpinner.setValue(matrix.length);
                colsASpinner.setValue(matrix[0].length);
                // ПРАВИЛЬНО: только матрица A
                updateMatrixAInputs(matrix.length, matrix[0].length); // ← ИЗМЕНИТЬ
                fillMatrixFields(matrixAFields, matrix);
            } else {
                rowsBSpinner.setValue(matrix.length);
                colsBSpinner.setValue(matrix[0].length);
                // ПРАВИЛЬНО: только матрица B
                updateMatrixBInputs(matrix.length, matrix[0].length); // ← ИЗМЕНИТЬ
                fillMatrixFields(matrixBFields, matrix);
            }

        } catch (Exception e) {
            showError("Ошибка при вставке из буфера обмена: " + e.getMessage());
        }
    }

    private double[][] parseMatrixFromString(String text) {
        try {
            String[] lines = text.trim().split("\n");
            int rows = lines.length;
            if (rows == 0) return null;

            String[] firstRow = lines[0].trim().split("\\s+");
            int cols = firstRow.length;

            double[][] matrix = new double[rows][cols];

            for (int i = 0; i < rows; i++) {
                String[] values = lines[i].trim().split("\\s+");
                if (values.length != cols) return null;

                for (int j = 0; j < cols; j++) {
                    matrix[i][j] = Double.parseDouble(values[j].replace(",", "."));
                }
            }
            return matrix;
        } catch (Exception e) {
            return null;
        }
    }

    // ГЛАВНЫЙ МЕТОД ДЛЯ ЗАПУСКА
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }

            MatrixVisualCalculator calculator = new MatrixVisualCalculator();
            calculator.setVisible(true);
        });
    }
}