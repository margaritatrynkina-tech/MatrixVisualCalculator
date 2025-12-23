//import javax.swing.*;
//import javax.swing.border.EmptyBorder;
//import javax.swing.border.TitledBorder;
//
//import java.awt.*;
//
//public class MatrixCalculatorGUI extends JFrame{
//    private JPanel mainPanel;
//    private JPanel matrixAPanel;
//    private JPanel matrixBPanel;
//    private JPanel resultPanel;
//    private JTable tableA;
//    private JTable tableB;
//    private JTable tableResult;
//    private JComboBox<String> operation ComboBox;
//    private JButton calculateButton;
//    private JButton cleanButton;
//    private JSpinner rowASpinner;
//    private JSpinner colsBSinner;
//    private JTextField scalarField;
//
//    public MatrixCalculatorGUI(){
//        initializeUI();
//        setupEventListeners();
//    }
//    private void initializeUI(){
//        setTitle("Калькулятор матриц");
//        getDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//        setLayout(new BoxLayout(10, 10));
//
//        mainPanel = new JPanel(new BorderLayout(10, 10));
//        mainPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
//
//        JPanel controlPanel = createControlPanel();
//        mainPanel.add(controlPanel, BorderLayout,NORTH);
//
//        JPanel matricesPanel = createMatricesPanel();
//        mainPanel.add(matricesPanel, BorderLayout.CENTER);
//
//        add(mainPanel);
//        pack();
//        setLocationRelativeTo(null);
//        setMinimumSize(new Dimension(800, 600));
//    }
//    private JPanel createControlPanel()
//    {
//        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
//        panel.setBorder(new TitledBorder("Управление"));
//
//        panel.add(new JLabel("Операция"));
//
//        String[] operations = {
//                "Сложение", "Вычитание", "Умножение", "Умножение на скаляр",
//                "Транспортирование", "Определитель"
//        };
//
//        operationComboBox = new JComboBox<>(operations);
//        panel.add(operationComboBox);
//
//
//        panel.add(new JLabel("Строк A:"));
//
//    }
//
//}
