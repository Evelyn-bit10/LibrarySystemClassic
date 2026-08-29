package ui;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.*;
import control.Operator;

public class AddBookUI extends JFrame {

    private static final Color PRIMARY = new Color(52, 152, 219);
    private JTextField booknameText, authorText, priceText;

    public AddBookUI() {
        super("增加图书");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(400, 280);
        setLocationRelativeTo(null);
        setResizable(false);
        getContentPane().setBackground(new Color(236, 240, 241));
        initUI();
    }

    private void initUI() {
        setLayout(new GridBagLayout());
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(6, 10, 6, 10);
        g.fill = GridBagConstraints.HORIZONTAL;

        Font f = new Font("Microsoft YaHei", Font.PLAIN, 13);

        g.gridx = 0; g.gridy = 0;
        add(new JLabel("书名："), g);
        g.gridx = 1; g.weightx = 1.0;
        booknameText = new JTextField(15); booknameText.setFont(f);
        add(booknameText, g);

        g.gridx = 0; g.gridy = 1; g.weightx = 0;
        add(new JLabel("作者："), g);
        g.gridx = 1; g.weightx = 1.0;
        authorText = new JTextField(15); authorText.setFont(f);
        add(authorText, g);

        g.gridx = 0; g.gridy = 2; g.weightx = 0;
        add(new JLabel("价格："), g);
        g.gridx = 1; g.weightx = 1.0;
        priceText = new JTextField(15); priceText.setFont(f);
        add(priceText, g);

        JButton okBtn = styleBtn("确定", PRIMARY);
        JButton cancelBtn = styleBtn("取消", new Color(149, 165, 166));
        okBtn.addActionListener(e -> doAdd());
        cancelBtn.addActionListener(e -> dispose());

        JPanel btnPanel = new JPanel(); btnPanel.setOpaque(false);
        btnPanel.add(okBtn); btnPanel.add(cancelBtn);
        g.gridx = 0; g.gridy = 3; g.gridwidth = 2; g.weightx = 0;
        g.anchor = GridBagConstraints.CENTER;
        add(btnPanel, g);
    }

    private void doAdd() {
        try {
            String name = booknameText.getText().trim();
            String author = authorText.getText().trim();
            float price = Float.parseFloat(priceText.getText().trim());
            if (new Operator().addBook(name, author, price)) {
                JOptionPane.showMessageDialog(this, "添加成功！");
            } else {
                JOptionPane.showMessageDialog(this, "添加失败！");
            }
            dispose();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "价格请输入数字！");
        }
    }

    private JButton styleBtn(String text, Color bg) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Microsoft YaHei", Font.BOLD, 12));
        btn.setBackground(bg); btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false); btn.setBorderPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) { btn.setBackground(bg.darker()); }
            public void mouseExited(java.awt.event.MouseEvent e) { btn.setBackground(bg); }
        });
        return btn;
    }
}