package ui;

import java.awt.*;
import java.awt.event.*;
import java.util.List;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;

import control.BookController;
import model.Book;

public class BookManagementUI extends JFrame {
    private static final long serialVersionUID = 1L;

    private final Color COLOR_PRIMARY   = new Color(52, 152, 219);
    private final Color COLOR_DARK      = new Color(41, 128, 185);
    private final Color COLOR_DANGER    = new Color(231, 76, 60);
    private final Color COLOR_SUCCESS   = new Color(46, 204, 113);
    private final Color COLOR_WARNING   = new Color(243, 156, 18);
    private final Color COLOR_BG        = new Color(236, 240, 241);
    private final Color COLOR_PANEL     = Color.WHITE;
    private final Color COLOR_TEXT      = new Color(44, 62, 80);
    private final Color COLOR_MUTED     = new Color(149, 165, 166);
    static final Color COLOR_ROW_EVEN  = new Color(248, 249, 249);
    static final Color COLOR_ROW_ODD   = Color.WHITE;
    private final Color COLOR_SELECT    = new Color(214, 234, 248);

    private final BookController controller = new BookController();
    private ReadOnlyTableModel tableModel;
    private JTextField txtName, txtAuthor, txtPrice, txtSearch;
    private JTable bookTable;
    private JLabel lblStatus;

    public BookManagementUI() {
        setTitle("图书管理系统");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setMinimumSize(new Dimension(700, 450));
        setLocationRelativeTo(null);
        initUI();
        refreshTable();
        setVisible(true);
    }

    private void initUI() {
        getContentPane().setBackground(COLOR_BG);
        getContentPane().setLayout(new BorderLayout(0, 0));
        getContentPane().add(createHeaderPanel(), BorderLayout.NORTH);
        getContentPane().add(createCenterPanel(), BorderLayout.CENTER);
        getContentPane().add(createBottomPanel(), BorderLayout.SOUTH);

        getRootPane().registerKeyboardAction(e -> clearInputs(),
                KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0),
                JComponent.WHEN_IN_FOCUSED_WINDOW);
        getRootPane().registerKeyboardAction(e -> { controller.loadData(); refreshTable(); },
                KeyStroke.getKeyStroke(KeyEvent.VK_F5, 0),
                JComponent.WHEN_IN_FOCUSED_WINDOW);
        getRootPane().registerKeyboardAction(e -> doDeleteBook(),
                KeyStroke.getKeyStroke(KeyEvent.VK_DELETE, 0),
                JComponent.WHEN_IN_FOCUSED_WINDOW);

        lblStatus.setText("  就绪  \u2022  共 0 本书");
    }

    private JPanel createHeaderPanel() {
        JPanel header = new JPanel() {
            private static final long serialVersionUID = 1L;
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, COLOR_PRIMARY, getWidth(), 0, COLOR_DARK);
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.dispose();
            }
        };
        header.setPreferredSize(new Dimension(0, 60));
        header.setLayout(new BorderLayout());

        JLabel title = new JLabel("图书管理系统");
        title.setFont(new Font("Microsoft YaHei UI", Font.BOLD, 22));
        title.setForeground(Color.WHITE);
        title.setBorder(new EmptyBorder(0, 20, 0, 0));
        header.add(title, BorderLayout.WEST);

        JLabel subtitle = new JLabel("Book Management System");
        subtitle.setFont(new Font("Microsoft YaHei UI", Font.PLAIN, 13));
        subtitle.setForeground(new Color(255, 255, 255, 180));
        subtitle.setBorder(new EmptyBorder(0, 0, 0, 20));
        header.add(subtitle, BorderLayout.EAST);
        return header;
    }

    private JPanel createCenterPanel() {
        JPanel center = new JPanel(new BorderLayout(12, 10));
        center.setBackground(COLOR_BG);
        center.setBorder(new EmptyBorder(12, 14, 8, 14));
        center.add(createInputCard(), BorderLayout.NORTH);
        center.add(createTableCard(), BorderLayout.CENTER);
        return center;
    }

    private JPanel createInputCard() {
        JPanel card = new JPanel(new BorderLayout(0, 8));
        card.setBackground(COLOR_PANEL);
        card.setBorder(new CompoundBorder(
                new RoundedBorder(8),
                new EmptyBorder(14, 16, 14, 16)));

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(COLOR_PANEL);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(0, 6, 0, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0;
        form.add(new JLabel("图书名："), gbc);
        gbc.gridx = 1; gbc.weightx = 1.2;
        txtName = new JTextField(14);
        txtName.addActionListener(e -> txtAuthor.requestFocus());
        form.add(txtName, gbc);

        gbc.gridx = 2; gbc.weightx = 0;
        form.add(new JLabel("作者："), gbc);
        gbc.gridx = 3; gbc.weightx = 1.0;
        txtAuthor = new JTextField(12);
        txtAuthor.addActionListener(e -> txtPrice.requestFocus());
        form.add(txtAuthor, gbc);

        gbc.gridx = 4; gbc.weightx = 0;
        form.add(new JLabel("价格："), gbc);
        gbc.gridx = 5; gbc.weightx = 0.6;
        txtPrice = new JTextField(8);
        txtPrice.addActionListener(e -> doAddBook());
        form.add(txtPrice, gbc);

        card.add(form, BorderLayout.CENTER);

        JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 4));
        btnRow.setBackground(COLOR_PANEL);
        btnRow.add(createStyledButton("添加", COLOR_SUCCESS, e -> doAddBook()));
        btnRow.add(createStyledButton("修改", COLOR_PRIMARY, e -> doUpdateBook()));
        btnRow.add(createStyledButton("删除", COLOR_DANGER, e -> doDeleteBook()));
        btnRow.add(createStyledButton("清空", COLOR_MUTED, e -> clearInputs()));
        card.add(btnRow, BorderLayout.SOUTH);
        return card;
    }

    private JPanel createTableCard() {
        JPanel card = new JPanel(new BorderLayout(0, 8));
        card.setBackground(COLOR_PANEL);
        card.setBorder(new CompoundBorder(
                new RoundedBorder(8),
                new EmptyBorder(10, 16, 10, 16)));

        JPanel searchBar = new JPanel(new BorderLayout(8, 0));
        searchBar.setBackground(COLOR_PANEL);
        JLabel searchIcon = new JLabel("搜索：");
        searchIcon.setFont(new Font("Microsoft YaHei UI", Font.PLAIN, 14));
        searchBar.add(searchIcon, BorderLayout.WEST);

        txtSearch = new JTextField();
        txtSearch.addActionListener(e -> doSearch());
        searchBar.add(txtSearch, BorderLayout.CENTER);

        JPanel searchBtns = new JPanel(new FlowLayout(FlowLayout.RIGHT, 6, 0));
        searchBtns.setBackground(COLOR_PANEL);
        searchBtns.add(createStyledButton("查询", COLOR_DARK, e -> doSearch()));
        searchBtns.add(createStyledButton("刷新", COLOR_WARNING, e -> {
            controller.loadData(); refreshTable();
        }));
        searchBar.add(searchBtns, BorderLayout.EAST);
        card.add(searchBar, BorderLayout.NORTH);

        String[] columns = { "行号", "编号", "书名", "作者", "价格" };
        tableModel = new ReadOnlyTableModel(columns);
        bookTable = new JTable(tableModel);
        bookTable.setRowHeight(32);
        bookTable.setFont(new Font("Microsoft YaHei UI", Font.PLAIN, 14));
        bookTable.setForeground(COLOR_TEXT);
        bookTable.setGridColor(new Color(233, 236, 239));
        bookTable.setShowVerticalLines(false);
        bookTable.setIntercellSpacing(new Dimension(0, 1));
        bookTable.setSelectionBackground(COLOR_SELECT);
        bookTable.setSelectionForeground(COLOR_TEXT);
        bookTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        bookTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) fillInputsFromSelectedRow();
        });

        JTableHeader header = bookTable.getTableHeader();
        header.setFont(new Font("Microsoft YaHei UI", Font.BOLD, 14));
        header.setForeground(COLOR_DARK);
        header.setBackground(new Color(248, 249, 249));
        header.setPreferredSize(new Dimension(0, 36));
        ((DefaultTableCellRenderer) header.getDefaultRenderer())
                .setHorizontalAlignment(SwingConstants.CENTER);

        bookTable.getColumnModel().getColumn(0).setPreferredWidth(50);
        bookTable.getColumnModel().getColumn(0).setMaxWidth(60);
        bookTable.getColumnModel().getColumn(0).setCellRenderer(new CenterRenderer());
        bookTable.getColumnModel().getColumn(1).setPreferredWidth(60);
        bookTable.getColumnModel().getColumn(1).setMaxWidth(80);
        bookTable.getColumnModel().getColumn(1).setCellRenderer(new CenterRenderer());
        bookTable.getColumnModel().getColumn(2).setPreferredWidth(300);
        bookTable.getColumnModel().getColumn(3).setPreferredWidth(200);
        bookTable.getColumnModel().getColumn(4).setPreferredWidth(100);
        bookTable.getColumnModel().getColumn(4).setCellRenderer(new CenterRenderer());
        bookTable.setDefaultRenderer(Object.class, new StripedTableCellRenderer());

        JScrollPane scrollPane = new JScrollPane(bookTable);
        scrollPane.getViewport().setBackground(COLOR_PANEL);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(222, 226, 230)));
        card.add(scrollPane, BorderLayout.CENTER);
        return card;
    }

    private JPanel createBottomPanel() {
        JPanel bottom = new JPanel(new BorderLayout());
        bottom.setBackground(COLOR_DARK);

        lblStatus = new JLabel("  ");
        lblStatus.setFont(new Font("Microsoft YaHei UI", Font.PLAIN, 13));
        lblStatus.setForeground(Color.WHITE);
        lblStatus.setBorder(new EmptyBorder(6, 14, 6, 14));
        bottom.add(lblStatus, BorderLayout.WEST);

        JButton btnExit = new JButton("退出系统") {
            private static final long serialVersionUID = 1L;
            {
                setContentAreaFilled(false);
                setBorderPainted(false);
                setFocusPainted(false);
                setFont(new Font("Microsoft YaHei UI", Font.PLAIN, 13));
                setForeground(new Color(255, 255, 255, 200));
                setCursor(new Cursor(Cursor.HAND_CURSOR));
            }
            @Override
            protected void paintComponent(Graphics g) {
                if (getModel().isRollover()) {
                    g.setColor(new Color(255, 255, 255, 30));
                    g.fillRoundRect(0, 0, getWidth(), getHeight(), 4, 4);
                }
                super.paintComponent(g);
            }
        };
        btnExit.addActionListener(e -> {
            int r = JOptionPane.showConfirmDialog(this,
                    "确定要退出系统吗？",
                    "退出", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
            if (r == JOptionPane.YES_OPTION) System.exit(0);
        });
        btnExit.setBorder(new EmptyBorder(6, 14, 6, 14));
        bottom.add(btnExit, BorderLayout.EAST);
        return bottom;
    }

    private JButton createStyledButton(String text, Color bgColor, ActionListener action) {
        JButton btn = new JButton(text) {
            private static final long serialVersionUID = 1L;
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                Color c = bgColor;
                if (getModel().isPressed()) c = c.darker();
                else if (getModel().isRollover()) c = c.brighter();
                g2.setColor(c);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 6, 6);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setFont(new Font("Microsoft YaHei UI", Font.PLAIN, 13));
        btn.setForeground(Color.WHITE);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(new EmptyBorder(7, 16, 7, 16));
        btn.addActionListener(action);
        return btn;
    }

    // ======================  static inner classes  ======================

    static class CenterRenderer extends DefaultTableCellRenderer {
        private static final long serialVersionUID = 1L;
        CenterRenderer() {
            setHorizontalAlignment(SwingConstants.CENTER);
        }
    }

    static class RoundedBorder extends AbstractBorder {
        private static final long serialVersionUID = 1L;
        private final int radius;

        RoundedBorder(int radius) {
            this.radius = radius;
        }

        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int w, int h) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(new Color(222, 226, 230));
            g2.drawRoundRect(x, y, w - 1, h - 1, radius, radius);
            g2.dispose();
        }

        @Override
        public Insets getBorderInsets(Component c) {
            return new Insets(1, 1, 1, 1);
        }
    }

    static class ReadOnlyTableModel extends DefaultTableModel {
        private static final long serialVersionUID = 1L;

        ReadOnlyTableModel(String[] columns) {
            super(columns, 0);
        }

        @Override public boolean isCellEditable(int row, int col) { return false; }

        @Override public Class<?> getColumnClass(int col) {
            if (col == 0) return Integer.class;
            if (col == 1) return Integer.class;
            if (col == 4) return Double.class;
            return String.class;
        }
    }

    static class StripedTableCellRenderer extends DefaultTableCellRenderer {
        private static final long serialVersionUID = 1L;

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                boolean isSelected, boolean hasFocus, int row, int column) {
            Component c = super.getTableCellRendererComponent(table, value,
                    isSelected, hasFocus, row, column);
            if (!isSelected) {
                c.setBackground(row % 2 == 0
                        ? BookManagementUI.COLOR_ROW_EVEN
                        : BookManagementUI.COLOR_ROW_ODD);
            }
            return c;
        }
    }

    // ======================  business methods  ======================

    private void refreshTable() {
        tableModel.setRowCount(0);
        int rowNum = 0;
        for (Book b : controller.getAllBooks()) {
            rowNum++;
            tableModel.addRow(new Object[] {
                    rowNum, b.getId(), b.getName(), b.getAuthor(), b.getPrice()
            });
        }
        lblStatus.setText("  共 " + controller.size() + " 本书");
    }

    private void fillInputsFromSelectedRow() {
        int row = bookTable.getSelectedRow();
        if (row < 0) return;
        txtName.setText(tableModel.getValueAt(row, 2).toString());
        txtAuthor.setText(tableModel.getValueAt(row, 3).toString());
        txtPrice.setText(tableModel.getValueAt(row, 4).toString());
    }

    private void clearInputs() {
        txtName.setText("");
        txtAuthor.setText("");
        txtPrice.setText("");
        txtSearch.setText("");
        bookTable.clearSelection();
        txtName.requestFocus();
    }

    private boolean validateInputs() {
        String name = txtName.getText().trim();
        String author = txtAuthor.getText().trim();
        String priceStr = txtPrice.getText().trim();

        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "请输入图书名");
            txtName.requestFocus();
            return false;
        }
        if (author.isEmpty()) {
            JOptionPane.showMessageDialog(this, "请输入作者");
            txtAuthor.requestFocus();
            return false;
        }
        if (priceStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "请输入价格");
            txtPrice.requestFocus();
            return false;
        }
        try {
            double p = Double.parseDouble(priceStr);
            if (p < 0) {
                JOptionPane.showMessageDialog(this, "价格不能为负数");
                txtPrice.requestFocus();
                return false;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "价格必须为数字");
            txtPrice.requestFocus();
            return false;
        }
        return true;
    }

    private void doAddBook() {
        if (!validateInputs()) return;
        Book book = new Book(
                txtName.getText().trim(),
                txtAuthor.getText().trim(),
                Double.parseDouble(txtPrice.getText().trim()));
        if (controller.addBook(book)) {
            refreshTable();
            clearInputs();
            JOptionPane.showMessageDialog(this, "添加成功！");
        } else {
            JOptionPane.showMessageDialog(this,
                    "添加失败", "数据库错误", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void doDeleteBook() {
        int row = bookTable.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "请选择要删除的图书");
            return;
        }
        int id = (int) tableModel.getValueAt(row, 1);
        String name = tableModel.getValueAt(row, 2).toString();
        int r = JOptionPane.showConfirmDialog(this,
                "确定删除《" + name + "》吗？", "确认删除",
                JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (r != JOptionPane.YES_OPTION) return;
        if (controller.deleteBook(id)) {
            refreshTable();
            clearInputs();
        } else {
            JOptionPane.showMessageDialog(this,
                    "删除失败", "数据库错误", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void doUpdateBook() {
        int row = bookTable.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "请选择要修改的图书");
            return;
        }
        if (!validateInputs()) return;
        int id = (int) tableModel.getValueAt(row, 1);
        Book book = new Book(id,
                txtName.getText().trim(),
                txtAuthor.getText().trim(),
                Double.parseDouble(txtPrice.getText().trim()));
        if (controller.updateBook(book)) {
            refreshTable();
            clearInputs();
        } else {
            JOptionPane.showMessageDialog(this,
                    "修改失败", "数据库错误", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void doSearch() {
        String keyword = txtSearch.getText().trim();
        if (keyword.isEmpty()) {
            refreshTable();
            return;
        }
        List<Book> result = controller.searchByName(keyword);
        tableModel.setRowCount(0);
        int rowNum = 0;
        for (Book b : result) {
            rowNum++;
            tableModel.addRow(new Object[] {
                    rowNum, b.getId(), b.getName(), b.getAuthor(), b.getPrice()
            });
        }
        lblStatus.setText("  找到 " + result.size()
                + " 本匹配《" + keyword + "》的图书");
        if (result.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "未找到匹配《" + keyword + "》的图书");
        }
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
        }
        SwingUtilities.invokeLater(BookManagementUI::new);
    }
}