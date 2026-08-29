package ui;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.*;
import control.Operator;

public class AltBookUI extends JFrame {

    private static final Color PRIMARY = new Color(52, 152, 219);
    private JTextField booknameText, altbooknameText, altauthorText, altpriceText;

    public AltBookUI() {
        super("修改图书");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(420, 300);
        setLocationRelativeTo(null);
        setResizable(false);
        getContentPane().setBackground(new Color(236, 240, 241));
        initUI();
    }

    private void initUI() {
        setLayout(new GridBagLayout());
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(5, 10, 5, 10);
        g.fill = GridBagConstraints.HORIZONTAL;
        Font f = new Font("Microsoft YaHei", Font.PLAIN, 13);

        g.gridx = 0; g.gridy = 0;
        add(new JLabel("原书名："), g);
        g.gridx = 1; g.weightx = 1;
        booknameText = new JTextField(15); booknameText.setFont(f);
        add(booknameText, g);

        g.gridx = 0; g.gridy = 1; g.weightx = 0;
        add(new JLabel("新书名："), g);
        g.gridx = 1; g.weightx = 1;
        altbooknameText = new JTextField(15); altbooknameText.setFont(f);
        add(altbooknameText, g);

        g.gridx = 0; g.gridy = 2; g.weightx = 0;
        add(new JLabel("新作者："), g);
        g.gridx = 1; g.weightx = 1;
        altauthorText = new JTextField(15); altauthorText.setFont(f);
        add(altauthorText, g);

        g.gridx = 0; g.gridy = 3; g.weightx = 0;
        add(new JLabel("新价格："), g);
        g.gridx = 1; g.weightx = 1;
        altpriceText = new JTextField(15); altpriceText.setFont(f);
        add(altpriceText, g);

        JButton okBtn = styleBtn("确定", PRIMARY);
        JButton cancelBtn = styleBtn("取消", new Color(149, 165, 166));
        okBtn.addActionListener(e -> doAlt());
        cancelBtn.addActionListener(e -> dispose());

        JPanel btnPanel = new JPanel(); btnPanel.setOpaque(false);
        btnPanel.add(okBtn); btnPanel.add(cancelBtn);
        g.gridx = 0; g.gridy = 4; g.gridwidth = 2; g.weightx = 0;
        g.anchor = GridBagConstraints.CENTER;
        add(btnPanel, g);
    }

    private void doAlt() {
        try {
            String oldName = booknameText.getText().trim();
            String newName = altbooknameText.getText().trim();
            String newAuthor = altauthorText.getText().trim();
            float newPrice = Float.parseFloat(altpriceText.getText().trim());
            Operator op = new Operator();
            if (op.altBook(oldName, newName, newAuthor, newPrice)) {
                JOptionPane.showMessageDialog(this, "修改成功！");
            } else {
                JOptionPane.showMessageDialog(this, "修改失败！未找到该书");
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