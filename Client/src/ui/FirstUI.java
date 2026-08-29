package ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.UIManager;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.border.EmptyBorder;
import control.Operator;
import connect.TCPClient;
import ui.RecommendUI;

public class FirstUI extends JFrame {

    private static final Color PRIMARY_COLOR = new Color(52, 152, 219);
    private static final Color BG_COLOR = new Color(236, 240, 241);
    private static final Color CARD_COLOR = Color.WHITE;

    public static void main(String[] args) {
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception e) { }

        EventQueue.invokeLater(() -> {
            try {
                FirstUI frame = new FirstUI();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public FirstUI() {
        super("图书管理系统");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 560);
        setLocationRelativeTo(null);
        setResizable(false);
        getContentPane().setBackground(BG_COLOR);
        initUI();
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                TCPClient.close();
            }
        });
    }

    private void initUI() {
        setLayout(new BorderLayout());

        // 顶部标题栏
        JPanel header = new JPanel();
        header.setBackground(PRIMARY_COLOR);
        header.setPreferredSize(new Dimension(500, 80));
        header.setLayout(new GridBagLayout());

        JLabel titleLabel = new JLabel("图书管理系统");
        titleLabel.setFont(new Font("Microsoft YaHei", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);

        JLabel subLabel = new JLabel("请选择您要进行的操作");
        subLabel.setFont(new Font("Microsoft YaHei", Font.PLAIN, 12));
        subLabel.setForeground(new Color(255, 255, 255, 200));

        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setOpaque(false);
        headerPanel.add(titleLabel, BorderLayout.CENTER);
        headerPanel.add(subLabel, BorderLayout.SOUTH);
        header.add(headerPanel);
        add(header, BorderLayout.NORTH);

        // 中间按钮面板
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setBackground(BG_COLOR);
        centerPanel.setBorder(new EmptyBorder(15, 30, 15, 30));

        centerPanel.add(Box.createVerticalGlue());
        addCardTo(centerPanel, "增加图书", "添加新的图书到系统中",
            e -> { AddBookUI ui = new AddBookUI(); ui.setVisible(true); });
        addCardTo(centerPanel, "删除图书", "按书名或作者名删除图书",
            e -> { DelBookUI ui = new DelBookUI(); ui.setVisible(true); });
        addCardTo(centerPanel, "修改图书", "修改现有图书的信息",
            e -> { AltBookUI ui = new AltBookUI(); ui.setVisible(true); });
        addCardTo(centerPanel, "查询图书", "按书名、作者或价格区间查找",
            e -> { FndBookUI ui = new FndBookUI(); ui.setVisible(true); });
        addCardTo(centerPanel, "打印书单", "显示所有图书列表",
            e -> {
                Operator op = new Operator();
                String[][] list = op.prtAllBook();
                BookListUI ui = new BookListUI(list);
                ui.setVisible(true);
            });
        addCardTo(centerPanel, "智能推荐", "根据书名关键词推荐相似图书",
            e -> { RecommendUI ui = new RecommendUI(); ui.setVisible(true); });
        centerPanel.add(Box.createVerticalGlue());
        add(centerPanel, BorderLayout.CENTER);

        // 底部状态栏
        JPanel footer = new JPanel();
        footer.setBackground(new Color(52, 73, 94));
        footer.setPreferredSize(new Dimension(500, 30));
        JLabel statusLabel = new JLabel("  已连接服务器  |  TCP 127.0.0.1:1234");
        statusLabel.setFont(new Font("Microsoft YaHei", Font.PLAIN, 11));
        statusLabel.setForeground(new Color(189, 195, 199));
        footer.add(statusLabel);
        add(footer, BorderLayout.SOUTH);
    }

    private void addCardTo(JPanel panel, String title, String desc, ActionListener listener) {
        JPanel card = createCard(title, desc, listener);
        card.setAlignmentX(CENTER_ALIGNMENT);
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, card.getPreferredSize().height));
        panel.add(card);
        panel.add(Box.createVerticalStrut(6));
    }

    private JPanel createCard(String title, String desc, ActionListener listener) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(CARD_COLOR);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 220, 220), 1, true),
            BorderFactory.createEmptyBorder(10, 18, 10, 18)
        ));

        JLabel titleLbl = new JLabel(title);
        titleLbl.setFont(new Font("Microsoft YaHei", Font.PLAIN, 16));
        titleLbl.setForeground(new Color(52, 73, 94));
        titleLbl.setHorizontalAlignment(SwingConstants.CENTER);

        JLabel descLbl = new JLabel(desc);
        descLbl.setFont(new Font("Microsoft YaHei", Font.PLAIN, 11));
        descLbl.setForeground(new Color(149, 165, 166));
        descLbl.setHorizontalAlignment(SwingConstants.CENTER);

        JPanel textPanel = new JPanel(new GridBagLayout());
        textPanel.setOpaque(false);
        GridBagConstraints g = new GridBagConstraints();
        g.anchor = GridBagConstraints.CENTER;
        g.gridwidth = GridBagConstraints.REMAINDER;
        textPanel.add(titleLbl, g);
        textPanel.add(descLbl, g);

        card.add(textPanel, BorderLayout.CENTER);
        card.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        card.setAlignmentX(CENTER_ALIGNMENT);
        card.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent e) {
                listener.actionPerformed(new ActionEvent(e.getSource(), e.getID(), ""));
            }
            public void mouseEntered(java.awt.event.MouseEvent e) {
                card.setBackground(new Color(245, 248, 250));
                card.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(PRIMARY_COLOR, 1, true),
                    BorderFactory.createEmptyBorder(10, 18, 10, 18)
                ));
            }
            public void mouseExited(java.awt.event.MouseEvent e) {
                card.setBackground(CARD_COLOR);
                card.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(220, 220, 220), 1, true),
                    BorderFactory.createEmptyBorder(10, 18, 10, 18)
                ));
            }
        });
        return card;
    }
}