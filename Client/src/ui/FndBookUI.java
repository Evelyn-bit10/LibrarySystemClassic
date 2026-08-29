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

public class FndBookUI extends JFrame {

    private static final Color PRIMARY = new Color(46, 204, 113);

    public FndBookUI() {
        super("查询图书");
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
        tab.addTab("按书名", createPanel("书名：", tf -> {
            Operator op = new Operator();
            String[][] r = op.fndByBookname(tf.getText().trim());
            showResult(r, "查无此书！");
        }));
        tab.addTab("按作者", createPanel("作者名：", tf -> {
            Operator op = new Operator();
            String[][] r = op.fndByAuthor(tf.getText().trim());
            showResult(r, "查无此书！");
        }));
        tab.addTab("按价格", createPricePanel());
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
        JButton okBtn = styleBtn("查询", PRIMARY);
        okBtn.addActionListener(e -> action.accept(tf));
        JButton cancelBtn = styleBtn("返回", new Color(149, 165, 166));
        cancelBtn.addActionListener(e -> dispose());
        btnP.add(okBtn); btnP.add(cancelBtn);
        p.add(btnP, g);
        return p;
    }

    private JPanel createPricePanel() {
        JPanel p = new JPanel(new GridBagLayout());
        p.setBackground(Color.WHITE);
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(8, 10, 8, 10);
        g.fill = GridBagConstraints.HORIZONTAL;
        Font f = new Font("Microsoft YaHei", Font.PLAIN, 13);

        g.gridx = 0; g.gridy = 0;
        p.add(new JLabel("价格下限："), g);
        g.gridx = 1;
        JTextField tfLow = new JTextField(10); tfLow.setFont(f);
        p.add(tfLow, g);

        g.gridx = 0; g.gridy = 1;
        p.add(new JLabel("价格上限："), g);
        g.gridx = 1;
        JTextField tfHigh = new JTextField(10); tfHigh.setFont(f);
        p.add(tfHigh, g);

        g.gridx = 0; g.gridy = 2; g.gridwidth = 2;
        g.anchor = GridBagConstraints.CENTER;
        JPanel btnP = new JPanel(); btnP.setOpaque(false);
        JButton okBtn = styleBtn("查询", PRIMARY);
        okBtn.addActionListener(e -> {
            try {
                float low = Float.parseFloat(tfLow.getText().trim());
                float high = Float.parseFloat(tfHigh.getText().trim());
                if (low > high) {
                    JOptionPane.showMessageDialog(this, "下限不能大于上限！");
                    return;
                }
                Operator op = new Operator();
                showResult(op.fndByPrice(low, high), "该价格区间无图书！");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "请输入有效数字！");
            }
        });
        JButton cancelBtn = styleBtn("返回", new Color(149, 165, 166));
        cancelBtn.addActionListener(e -> dispose());
        btnP.add(okBtn); btnP.add(cancelBtn);
        p.add(btnP, g);
        return p;
    }

    private void showResult(String[][] data, String failMsg) {
        if (data == null || data.length == 0) {
            JOptionPane.showMessageDialog(this, failMsg);
        } else {
            new BookListUI(data).setVisible(true);
        }
        dispose();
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