import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.io.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class StudentSystem extends JFrame {
    private List<Student> studentList = new ArrayList<>();
    private JTable table;
    private DefaultTableModel tableModel;
    private TableRowSorter<DefaultTableModel> rowSorter;

    private JTextField txtFacNum, txtName, txtSpecialty, txtGrades, txtSearch;
    private JButton btnAdd, btnEdit, btnDelete, btnSave, btnLoad, btnSearch, btnSort;
    private JComboBox<String> cmbSortOption;
    private final String FILE_NAME = "students.txt";

    public StudentSystem() {
        setTitle("Система за управление на студенти");
        setSize(850, 500);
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
        cmbSortOption = new JComboBox<>(new String[]{"Азбучен ред (Име)", "Успех (GPA)"});
        topPanel.add(cmbSortOption);
        btnSort = new JButton("Сортирай");
        topPanel.add(btnSort);

        // Таблица
        String[] columns = {"Фак. Номер", "Имена", "Специалност", "Оценки", "GPA"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Забранява директно писане в клетките
            }
        };
        table = new JTable(tableModel);
        rowSorter = new TableRowSorter<>(tableModel);
        table.setRowSorter(rowSorter);
        JScrollPane scrollPane = new JScrollPane(table);

        // Форма за въвеждане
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

        formPanel.add(new JLabel("Оценки (напр. 5,6,4):"));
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

        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        initEventHandlers();

        // Селекция в таблицата
        table.getSelectionModel().addListSelectionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow != -1) {
                int modelRow = table.convertRowIndexToModel(selectedRow);
                txtFacNum.setText((String) tableModel.getValueAt(modelRow, 0));
                txtName.setText((String) tableModel.getValueAt(modelRow, 1));
                txtSpecialty.setText((String) tableModel.getValueAt(modelRow, 2));
                txtGrades.setText((String) tableModel.getValueAt(modelRow, 3));
            }
        });
    }

    private void initEventHandlers() {
        // 1. КРУД: ДОБАВЯНЕ
        btnAdd.addActionListener(e -> {
            try {
                String facNum = txtFacNum.getText().trim();
                String name = txtName.getText().trim();
                String specialty = txtSpecialty.getText().trim();
                String gradesStr = txtGrades.getText().trim();

                if (facNum.isEmpty() || name.isEmpty() || specialty.isEmpty() || gradesStr.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Моля, попълнете всички полета!");
                    return;
                }

                List<Double> grades = parseGrades(gradesStr);
                Student student = new Student(facNum, name, specialty, grades);
                studentList.add(student);

                updateTable();
                clearFields();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Невалиден формат на оценките! Използвайте запетая (напр. 5,5.5,6)");
            }
        });

        // 2. КРУД: РЕДАКТИРАНЕ
        btnEdit.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Изберете студент от таблицата за редакция!");
                return;
            }
            int modelRow = table.convertRowIndexToModel(selectedRow);

            try {
                Student student = studentList.get(modelRow);
                student.setFacultyNumber(txtFacNum.getText().trim());
                student.setName(txtName.getText().trim());
                student.setSpecialty(txtSpecialty.getText().trim());
                student.setGrades(parseGrades(txtGrades.getText().trim()));

                updateTable();
                clearFields();
                JOptionPane.showMessageDialog(this, "Данните бяха редактирани успешно!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Грешка при редакцията!");
            }
        });

        // 3. КРУД: ИЗТРИВАНЕ
        btnDelete.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Изберете студент за изтриване!");
                return;
            }
            int modelRow = table.convertRowIndexToModel(selectedRow);
            studentList.remove(modelRow);
            updateTable();
            clearFields();
        });

        // 4. ТЪРСЕНЕ по факултетен номер или имена
        btnSearch.addActionListener(e -> {
            String text = txtSearch.getText().trim();
            if (text.isEmpty()) {
                rowSorter.setRowFilter(null);
            } else {
                // Търси съвпадение (без значение главни/малки букви) в колона 0 (Фак. номер) или колона 1 (Име)
                rowSorter.setRowFilter(RowFilter.regexFilter("(?i)" + text, 0, 1));
            }
        });

        // 5. СОРТИРАНЕ по GPA или азбучен ред
        btnSort.addActionListener(e -> {
            int option = cmbSortOption.getSelectedIndex();
            if (option == 0) { // Азбучен ред
                studentList.sort(Comparator.comparing(Student::getName));
            } else { // По GPA (низходящ ред)
                studentList.sort((s1, s2) -> Double.compare(s2.getGPA(), s1.getGPA()));
            }
            updateTable();
        });

        // 6. ЗАПАЗВАНЕ В ТЕКСТОВ ФАЙЛ
        btnSave.addActionListener(e -> {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
                for (Student s : studentList) {
                    StringBuilder gradesStr = new StringBuilder();
                    for (int i = 0; i < s.getGrades().size(); i++) {
                        gradesStr.append(s.getGrades().get(i));
                        if (i < s.getGrades().size() - 1) gradesStr.append(",");
                    }
                    writer.write(s.getFacultyNumber() + ";" + s.getName() + ";" + s.getSpecialty() + ";" + gradesStr);
                    writer.newLine();
                }
                JOptionPane.showMessageDialog(this, "Данните са записани успешно в " + FILE_NAME);
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Грешка при запис във файл!");
            }
        });

        // 7. ЗАРЕЖДАНЕ ОТ ТЕКСТОВ ФАЙЛ
        btnLoad.addActionListener(e -> {
            File file = new File(FILE_NAME);
            if (!file.exists()) {
                JOptionPane.showMessageDialog(this, "Няма намерен съществуващ файл с данни.");
                return;
            }
            try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                studentList.clear();
                String line;
                while ((line = reader.readLine()) != null) {
                    String[] parts = line.split(";");
                    if (parts.length == 4) {
                        List<Double> grades = parseGrades(parts[3]);
                        studentList.add(new Student(parts[0], parts[1], parts[2], grades));
                    }
                }
                updateTable();
                JOptionPane.showMessageDialog(this, "Данните са заредени успешно!");
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Грешка при зареждане на файла!");
            }
        });
    }

    private List<Double> parseGrades(String gradesStr) {
        List<Double> grades = new ArrayList<>();
        String[] tokens = gradesStr.split(",");
        for (String token : tokens) {
            if (!token.trim().isEmpty()) {
                grades.add(Double.parseDouble(token.trim()));
            }
        }
        return grades;
    }

    private void updateTable() {
        tableModel.setRowCount(0);
        for (Student s : studentList) {
            // Форматиране на списъка от оценки за визуализация
            String gradesDisplay = s.getGrades().toString().replace("[", "").replace("]", "");
            tableModel.addRow(new Object[]{
                    s.getFacultyNumber(),
                    s.getName(),
                    s.getSpecialty(),
                    gradesDisplay,
                    String.format("%.2f", s.getGPA())
            });
        }
    }

    private void clearFields() {
        txtFacNum.setText("");
        txtName.setText("");
        txtSpecialty.setText("");
        txtGrades.setText("");
        table.clearSelection();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new StudentSystem().setVisible(true));
    }
}