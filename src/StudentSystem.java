import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class StudentSystem extends JFrame {
    private List<Student> studentList = new ArrayList<>();
    private JTable table;
    private DefaultTableModel tableModel;

    private JTextField txtFacNum, txtName, txtSpecialty, txtGrades, txtSearch;
    private JButton btnAdd, btnEdit, btnDelete, btnSave, btnLoad, btnSearch, btnSort;
    private JComboBox<String> cmbSortOption;

    public StudentSystem() {
        setTitle("Система за управление на студенти");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Търсене и Сортиране
        JPanel topPanel = new JPanel(new FlowLayout());
        topPanel.add(new JLabel("Търсене:"));
        txtSearch = new JTextField(15);
        topPanel.add(txtSearch);
        btnSearch = new JButton("Търси");
        topPanel.add(btnSearch);

        topPanel.add(new JLabel(" Сортиране по:"));
        cmbSortOption = new JComboBox<>(new String[]{"Име", "GPA"});
        topPanel.add(cmbSortOption);
        btnSort = new JButton("Сортирай");
        topPanel.add(btnSort);

        // Таблица
        String[] columns = {"Фак. Номер", "Имена", "Специалност", "Оценки", "GPA"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);

        // Форма за въвеждане и CRUD бутони
        JPanel bottomPanel = new JPanel(new BorderLayout());
        JPanel formPanel = new JPanel(new GridLayout(2, 4, 5, 5));

        formPanel.add(new JLabel("Фак. Номер:"));
        txtFacNum = new JTextField();
        formPanel.add(txtFacNum);

        formPanel.add(new JLabel("Имена:"));
        txtName = new JTextField();
        formPanel.add(txtName);

        formPanel.add(new JLabel("Специалност:"));
        txtSpecialty = new JTextField();
        formPanel.add(txtSpecialty);

        formPanel.add(new JLabel("Оценки (с запетая):"));
        txtGrades = new JTextField();
        formPanel.add(txtGrades);

        JPanel buttonPanel = new JPanel(new FlowLayout());
        btnAdd = new JButton("Добави");
        btnEdit = new JButton("Редактирай");
        btnDelete = new JButton("Изтрий");
        btnSave = new JButton("Запази във файл");
        btnLoad = new JButton("Зареди от файл");

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnEdit);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnSave);
        buttonPanel.add(btnLoad);

        bottomPanel.add(formPanel, BorderLayout.CENTER);
        bottomPanel.add(buttonPanel, BorderLayout.SOUTH);

        // Добавяне на компонентите в главния прозорец
        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        // Скелет на Event Listeners
        initEventHandlers();
    }

    private void initEventHandlers() {
        // TODO: Трябва да добавя функционалността за добавяне на студент
        btnAdd.addActionListener(e -> JOptionPane.showMessageDialog(this, "Добавянето ще бъде имплементирано скоро."));

        // TODO: Както и функционалността за редактиране
        btnEdit.addActionListener(e -> {});

        // TODO: Функционалност за изтриване
        btnDelete.addActionListener(e -> {});

        // TODO: Търсене по факултетен номер или име
        btnSearch.addActionListener(e -> {});

        // TODO: Сортиране по GPA или азбучен ред
        btnSort.addActionListener(e -> {});

        // TODO: Запазване в текстов файл
        btnSave.addActionListener(e -> {});

        // TODO: Зареждане от текстов файл
        btnLoad.addActionListener(e -> {});
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new StudentSystem().setVisible(true));
    }
}