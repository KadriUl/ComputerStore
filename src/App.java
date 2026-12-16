import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import java.math.BigDecimal;

public class App extends JFrame {

    private static final String TITLE =
        "Магазин за компютърна техника";

    private static final String AUTHOR = "Kadri Ulanov";
    private static final String FACULTY_NUMBER = "24180081";

    private JTable table;
    private DefaultTableModel model;

    private JTextField idField = new JTextField();
    private JTextField nameField = new JTextField();
    private JTextField categoryField = new JTextField();
    private JTextField brandField = new JTextField();
    private JTextField priceField = new JTextField();
    private JTextField quantityField = new JTextField();

    public App() {

        setTitle(TITLE);
        setSize(1100, 650);
        setMinimumSize(new Dimension(850, 500));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));

        mainPanel.setBorder(
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        setContentPane(mainPanel);

        createMenu();

        // Заглавна част

        JPanel header = new JPanel(new GridLayout(2, 1, 5, 5));

        JLabel title = new JLabel(
            TITLE,
            SwingConstants.CENTER
        );

        title.setFont(new Font("Arial", Font.BOLD, 26));

        JLabel author = new JLabel(
            "Автор: " + AUTHOR
            + " | Факултетен номер: " + FACULTY_NUMBER,
            SwingConstants.CENTER
        );

        author.setFont(new Font("Arial", Font.PLAIN, 15));

        header.add(title);
        header.add(author);

        add(header, BorderLayout.NORTH);

        // Създаване на таблицата

        String[] columns = {
            "Номер",
            "Наименование",
            "Категория",
            "Марка",
            "Цена",
            "Количество"
        };

        model = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);

        table.setRowHeight(28);
        table.setFont(new Font("Arial", Font.PLAIN, 14));

        table.getTableHeader().setFont(
            new Font("Arial", Font.BOLD, 14)
        );

        table.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION
        );

        table.setFillsViewportHeight(true);

        table.getColumnModel().getColumn(0).setPreferredWidth(60);
        table.getColumnModel().getColumn(1).setPreferredWidth(220);
        table.getColumnModel().getColumn(2).setPreferredWidth(150);

        JScrollPane scrollPane = new JScrollPane(table);

        scrollPane.setBorder(
            BorderFactory.createTitledBorder("Налични продукти")
        );

        add(scrollPane, BorderLayout.CENTER);

        // Панел за въвеждане на данни

        JPanel bottomPanel = new JPanel(new BorderLayout(10, 10));

        JPanel inputPanel = new JPanel(
            new GridLayout(3, 4, 10, 10)
        );

        inputPanel.setBorder(
            BorderFactory.createTitledBorder("Данни за продукта")
        );

        inputPanel.add(new JLabel("Номер:"));
        inputPanel.add(idField);

        inputPanel.add(new JLabel("Наименование:"));
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Категория:"));
        inputPanel.add(categoryField);

        inputPanel.add(new JLabel("Марка:"));
        inputPanel.add(brandField);

        inputPanel.add(new JLabel("Цена:"));
        inputPanel.add(priceField);

        inputPanel.add(new JLabel("Количество:"));
        inputPanel.add(quantityField);

        bottomPanel.add(inputPanel, BorderLayout.CENTER);

        // Създаване на бутоните

        JPanel buttonPanel = new JPanel(
            new FlowLayout(FlowLayout.CENTER, 10, 5)
        );

        JButton addButton = new JButton("Добави продукт");
        JButton deleteButton = new JButton("Изтрий продукт");
        JButton refreshButton = new JButton("Обнови таблицата");
        JButton clearButton = new JButton("Изчисти полетата");

        addButton.addActionListener(e -> addProduct());
        deleteButton.addActionListener(e -> deleteProduct());
        refreshButton.addActionListener(e -> loadProducts());
        clearButton.addActionListener(e -> clearFields());

        buttonPanel.add(addButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(refreshButton);
        buttonPanel.add(clearButton);

        bottomPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(bottomPanel, BorderLayout.SOUTH);

        loadProducts();
    }

    // Създаване на главното меню

    private void createMenu() {

        JMenuBar menuBar = new JMenuBar();

        JMenu fileMenu = new JMenu("Файл");
        JMenu productMenu = new JMenu("Продукти");
        JMenu helpMenu = new JMenu("Помощ");

        JMenuItem exitItem = new JMenuItem("Изход");
        JMenuItem addItem = new JMenuItem("Добави продукт");
        JMenuItem deleteItem = new JMenuItem("Изтрий продукт");
        JMenuItem refreshItem = new JMenuItem("Обнови таблицата");
        JMenuItem clearItem = new JMenuItem("Изчисти полетата");
        JMenuItem aboutItem = new JMenuItem("За програмата");

        exitItem.addActionListener(e -> System.exit(0));

        addItem.addActionListener(e -> addProduct());
        deleteItem.addActionListener(e -> deleteProduct());
        refreshItem.addActionListener(e -> loadProducts());
        clearItem.addActionListener(e -> clearFields());

        aboutItem.addActionListener(e ->
            JOptionPane.showMessageDialog(
                this,
                TITLE + "\n"
                + "Автор: " + AUTHOR + "\n"
                + "Факултетен номер: " + FACULTY_NUMBER + "\n"
                + "Версия: 1.0\n"
                + "Курсова работа",
                "За програмата",
                JOptionPane.INFORMATION_MESSAGE
            )
        );

        fileMenu.add(exitItem);

        productMenu.add(addItem);
        productMenu.add(deleteItem);
        productMenu.addSeparator();
        productMenu.add(refreshItem);
        productMenu.add(clearItem);

        helpMenu.add(aboutItem);

        menuBar.add(fileMenu);
        menuBar.add(productMenu);
        menuBar.add(helpMenu);

        setJMenuBar(menuBar);
    }

    // Зареждане на продуктите от базата данни

    private void loadProducts() {

        String sql = "SELECT * FROM products ORDER BY id";

        try (
            Connection connection = DatabaseConnection.getConnection();
            Statement statement = connection.createStatement();
            ResultSet result = statement.executeQuery(sql)
        ) {

            model.setRowCount(0);

            while (result.next()) {

                model.addRow(new Object[] {
                    result.getInt("id"),
                    result.getString("name"),
                    result.getString("category"),
                    result.getString("brand"),
                    result.getBigDecimal("price"),
                    result.getInt("quantity")
                });
            }

        } catch (SQLException e) {

            showError(
                "Грешка при зареждане на продуктите:\n"
                + e.getMessage()
            );
        }
    }

    // Добавяне на нов продукт

    private void addProduct() {

        String sql = "INSERT INTO products "
            + "(id, name, category, brand, price, quantity) "
            + "VALUES (?, ?, ?, ?, ?, ?)";

        try {

            if (idField.getText().trim().isEmpty()
                || nameField.getText().trim().isEmpty()
                || categoryField.getText().trim().isEmpty()
                || brandField.getText().trim().isEmpty()
                || priceField.getText().trim().isEmpty()
                || quantityField.getText().trim().isEmpty()) {

                showError("Попълнете всички полета!");
                return;
            }

            int id = Integer.parseInt(
                idField.getText().trim()
            );

            String name = nameField.getText().trim();
            String category = categoryField.getText().trim();
            String brand = brandField.getText().trim();

            BigDecimal price = new BigDecimal(
                priceField.getText().trim().replace(',', '.')
            );

            int quantity = Integer.parseInt(
                quantityField.getText().trim()
            );

            // Проверка на въведените данни

            if (id <= 0 || price.signum() < 0 || quantity < 0) {

                showError("Въведете валидни числови стойности!");
                return;
            }

            if (name.length() > 100
                || category.length() > 50
                || brand.length() > 50) {

                showError("Въведеният текст е прекалено дълъг!");
                return;
            }

            try (
                Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement =
                    connection.prepareStatement(sql)
            ) {

                statement.setInt(1, id);
                statement.setString(2, name);
                statement.setString(3, category);
                statement.setString(4, brand);
                statement.setBigDecimal(5, price);
                statement.setInt(6, quantity);

                statement.executeUpdate();
            }

            JOptionPane.showMessageDialog(
                this,
                "Продуктът е добавен успешно!",
                "Успешна операция",
                JOptionPane.INFORMATION_MESSAGE
            );

            clearFields();
            loadProducts();

        } catch (NumberFormatException e) {

            showError("Въведете правилни числови стойности!");

        } catch (SQLException e) {

            if (e.getErrorCode() == 2627
                || e.getErrorCode() == 2601) {

                showError("Вече съществува продукт с този номер!");

            } else {

                showError(
                    "Грешка при добавяне:\n" + e.getMessage()
                );
            }
        }
    }

    // Изтриване на избран продукт

    private void deleteProduct() {

        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {

            showError("Изберете продукт от таблицата!");
            return;
        }

        int id = (int) model.getValueAt(selectedRow, 0);

        String name = model.getValueAt(
            selectedRow, 1
        ).toString();

        int answer = JOptionPane.showConfirmDialog(
            this,
            "Сигурни ли сте, че искате да изтриете "
            + "продукта " + name + "?",
            "Потвърждение",
            JOptionPane.YES_NO_OPTION
        );

        if (answer != JOptionPane.YES_OPTION) {
            return;
        }

        String sql = "DELETE FROM products WHERE id = ?";

        try (
            Connection connection = DatabaseConnection.getConnection();
            PreparedStatement statement =
                connection.prepareStatement(sql)
        ) {

            statement.setInt(1, id);

            int deleted = statement.executeUpdate();

            if (deleted > 0) {

                JOptionPane.showMessageDialog(
                    this,
                    "Продуктът е изтрит успешно!",
                    "Успешна операция",
                    JOptionPane.INFORMATION_MESSAGE
                );

            } else {

                showError("Продуктът вече не съществува.");
            }

            loadProducts();

        } catch (SQLException e) {

            showError(
                "Грешка при изтриване:\n" + e.getMessage()
            );
        }
    }

    // Изчистване на полетата

    private void clearFields() {

        idField.setText("");
        nameField.setText("");
        categoryField.setText("");
        brandField.setText("");
        priceField.setText("");
        quantityField.setText("");

        table.clearSelection();

        idField.requestFocusInWindow();
    }

    // Извеждане на съобщение за грешка

    private void showError(String message) {

        JOptionPane.showMessageDialog(
            this,
            message,
            "Грешка",
            JOptionPane.ERROR_MESSAGE
        );
    }

    // Стартиране на приложението

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            try {

                UIManager.setLookAndFeel(
                    UIManager.getSystemLookAndFeelClassName()
                );

            } catch (Exception e) {
                // Използване на стандартния изглед
            }

            App app = new App();
            app.setVisible(true);
        });
    }
}
