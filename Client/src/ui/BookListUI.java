package ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;

public class BookListUI extends JFrame {

    private static final Color HEADER_BG = new Color(52, 152, 219);

    public BookListUI(String[][] booklist) {
        super("图书列表");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(520, 350);
        setLocationRelativeTo(null);

        String[] columns = {"书名", "作者", "价格"};
        javax.swing.table.DefaultTableModel model = new javax.swing.table.DefaultTableModel(booklist, columns) {
            public boolean isCellEditable(int row, int col) { return false; }
        };
        JTable table = new JTable(model);

        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Microsoft YaHei", Font.BOLD, 13));
        header.setBackground(HEADER_BG);
        header.setForeground(Color.WHITE);
        header.setPreferredSize(new java.awt.Dimension(header.getWidth(), 35));

        table.setFont(new Font("Microsoft YaHei", Font.PLAIN, 13));
        table.setRowHeight(28);
        table.setShowGrid(true);
        table.setGridColor(new Color(220, 220, 220));
        table.setSelectionBackground(new Color(52, 152, 219, 60));
        table.setSelectionForeground(Color.BLACK);
        table.setRowSelectionAllowed(true);

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer() {
            public java.awt.Component getTableCellRendererComponent(JTable t, Object v,
                    boolean isSelected, boolean hasFocus, int row, int col) {
                super.getTableCellRendererComponent(t, v, isSelected, hasFocus, row, col);
                setHorizontalAlignment(SwingConstants.CENTER);
                if (!isSelected) {
                    setBackground(row % 2 == 0 ? Color.WHITE : new Color(245, 248, 250));
                }
                return this;
            }
        };
        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }
        table.getColumnModel().getColumn(0).setPreferredWidth(180);
        table.getColumnModel().getColumn(1).setPreferredWidth(140);
        table.getColumnModel().getColumn(2).setPreferredWidth(80);

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(new EmptyBorder(10, 10, 10, 10));
        scroll.getViewport().setBackground(Color.WHITE);
        add(scroll, BorderLayout.CENTER);

        JButton closeBtn = new JButton("好的");
        closeBtn.setFont(new Font("Microsoft YaHei", Font.BOLD, 12));
        closeBtn.setBackground(new Color(52, 152, 219));
        closeBtn.setForeground(Color.WHITE);
        closeBtn.setFocusPainted(false);
        closeBtn.setBorderPainted(false);
        closeBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        closeBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) { closeBtn.setBackground(new Color(41, 128, 185)); }
            public void mouseExited(java.awt.event.MouseEvent e) { closeBtn.setBackground(new Color(52, 152, 219)); }
        });
        closeBtn.addActionListener(e -> dispose());

        JPanel bottom = new JPanel();
        bottom.setBackground(Color.WHITE);
        bottom.setBorder(new EmptyBorder(0, 0, 10, 0));
        bottom.add(closeBtn);
        add(bottom, BorderLayout.SOUTH);
    }
}