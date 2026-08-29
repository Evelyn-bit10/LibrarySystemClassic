package ui;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.function.Consumer;
import javax.swing.*;
import control.Operator;

public class DelBookUI extends JFrame {

    private static final Color PRIMARY = new Color(231, 76, 60);

    public DelBookUI() {
        super("删除图书");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(420, 280);
        setLocationRelativeTo(null);
        setResizable(false);
        getContentPane().setBackground(new Color(236, 240, 241));
        initUI();
    }

    private void initUI() {
        JTabbedPane tab = new JTabbedPane();
        tab.setFont(new Font("Microsoft YaHei", Font.PLAIN, 12));
        tab.addTab("按书名删除", createPanel("书名：", tf -> {
            Operator op = new Operator();
            if (op.delBookByBookname(tf.getText().trim())) {
                JOptionPane.showMessageDialog(this, "删除成功！");
            } else {
                JOptionPane.showMessageDialog(this, "删除失败！未找到该书");
            }
            dispose();
        }));
        tab.addTab("按作者删除", createPanel("作者名：", tf -> {
            Operator op = new Operator();
            if (op.delBookByAuthor(tf.getText().trim())) {
                JOptionPane.showMessageDialog(this, "删除成功！");
            } else {
                JOptionPane.showMessageDialog(this, "删除失败！未找到该作者");
            }
            dispose();
        }));
        add(tab);
    }

    private JPanel createPanel(String labelText, Consumer<JTextField> action) {
        JPanel p = new JPanel(new GridBagLayout());
        p.setBackground(Color.WHITE);
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(10, 10, 10, 10);
        Font f = new Font("Microsoft YaHei", Font.PLAIN, 13);

        g.gridx = 0; g.gridy = 0;
        p.add(new JLabel(labelText), g);
        g.gridx = 1;
        JTextField tf = new JTextField(15); tf.setFont(f);
        p.add(tf, g);

        g.gridx = 0; g.gridy = 1; g.gridwidth = 2;
        g.anchor = GridBagConstraints.CENTER;
        JPanel btnP = new JPanel(); btnP.setOpaque(false);
        JButton okBtn = styleBtn("确定删除", PRIMARY);
        okBtn.addActionListener(e -> action.accept(tf));
        JButton cancelBtn = styleBtn("返回", new Color(149, 165, 166));
        cancelBtn.addActionListener(e -> dispose());
        btnP.add(okBtn); btnP.add(cancelBtn);
        p.add(btnP, g);
        return p;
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