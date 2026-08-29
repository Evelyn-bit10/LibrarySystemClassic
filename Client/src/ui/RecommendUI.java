package ui;

import connect.RecommendClient;
import connect.RecommendClient.RecommendResult;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.util.List;

public class RecommendUI extends JFrame {

    private static final Color PRIMARY_COLOR = new Color(52, 152, 219);
    private JTextField keywordField;
    private JTable resultTable;
    private DefaultTableModel tableModel;
    private JLabel statusLabel;
    private JButton searchBtn;

    public RecommendUI() {
        super("智能推荐");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(580, 450);
        setLocationRelativeTo(null);
        initUI();
    }

    private void initUI() {
        setLayout(new BorderLayout());

        // ====== 顶部：搜索区 ======
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 15));
        searchPanel.setBackground(Color.WHITE);

        JLabel label = new JLabel("输入书名关键词：");
        label.setFont(new Font("Microsoft YaHei", Font.PLAIN, 14));

        keywordField = new JTextField(15);
        keywordField.setFont(new Font("Microsoft YaHei", Font.PLAIN, 14));

        searchBtn = new JButton("搜索推荐");
        searchBtn.setFont(new Font("Microsoft YaHei", Font.BOLD, 13));
        searchBtn.setBackground(PRIMARY_COLOR);
        searchBtn.setForeground(Color.WHITE);
        searchBtn.setFocusPainted(false);
        searchBtn.setBorderPainted(false);
        searchBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        searchBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) { searchBtn.setBackground(new Color(41, 128, 185)); }
            public void mouseExited(java.awt.event.MouseEvent e) { searchBtn.setBackground(PRIMARY_COLOR); }
        });

        searchBtn.addActionListener(e -> doRecommend());

        // 回车键也能触发搜索
        keywordField.addActionListener(e -> doRecommend());

        searchPanel.add(label);
        searchPanel.add(keywordField);
        searchPanel.add(searchBtn);

        add(searchPanel, BorderLayout.NORTH);

        // ====== 中间：结果表格 ======
        String[] columns = {"书名", "作者", "价格（元）", "相似度"};
        tableModel = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int row, int col) { return false; }
        };
        resultTable = new JTable(tableModel);

        JTableHeader header = resultTable.getTableHeader();
        header.setFont(new Font("Microsoft YaHei", Font.BOLD, 13));
        header.setBackground(PRIMARY_COLOR);
        header.setForeground(Color.WHITE);
        header.setPreferredSize(new Dimension(header.getWidth(), 35));

        resultTable.setFont(new Font("Microsoft YaHei", Font.PLAIN, 13));
        resultTable.setRowHeight(28);
        resultTable.setShowGrid(true);
        resultTable.setGridColor(new Color(220, 220, 220));
        resultTable.setSelectionBackground(new Color(52, 152, 219, 60));
        resultTable.setSelectionForeground(Color.BLACK);
        resultTable.setRowSelectionAllowed(true);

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
        for (int i = 0; i < resultTable.getColumnCount(); i++) {
            resultTable.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }
        resultTable.getColumnModel().getColumn(0).setPreferredWidth(200);
        resultTable.getColumnModel().getColumn(1).setPreferredWidth(140);
        resultTable.getColumnModel().getColumn(2).setPreferredWidth(80);
        resultTable.getColumnModel().getColumn(3).setPreferredWidth(60);

        JScrollPane scroll = new JScrollPane(resultTable);
        scroll.setBorder(new EmptyBorder(10, 10, 10, 10));
        scroll.getViewport().setBackground(Color.WHITE);
        add(scroll, BorderLayout.CENTER);

        // ====== 底部：状态提示 ======
        JPanel bottom = new JPanel(new BorderLayout());
        bottom.setBackground(Color.WHITE);
        bottom.setBorder(new EmptyBorder(0, 10, 10, 10));

        statusLabel = new JLabel("💡 请确保已启动 Python 服务：python api_service.py");
        statusLabel.setFont(new Font("Microsoft YaHei", Font.PLAIN, 11));
        statusLabel.setForeground(new Color(149, 165, 166));
        bottom.add(statusLabel, BorderLayout.WEST);

        JButton closeBtn = new JButton("关闭");
        closeBtn.setFont(new Font("Microsoft YaHei", Font.BOLD, 12));
        closeBtn.setBackground(PRIMARY_COLOR);
        closeBtn.setForeground(Color.WHITE);
        closeBtn.setFocusPainted(false);
        closeBtn.setBorderPainted(false);
        closeBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        closeBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) { closeBtn.setBackground(new Color(41, 128, 185)); }
            public void mouseExited(java.awt.event.MouseEvent e) { closeBtn.setBackground(PRIMARY_COLOR); }
        });
        closeBtn.addActionListener(e -> dispose());
        bottom.add(closeBtn, BorderLayout.EAST);

        add(bottom, BorderLayout.SOUTH);
    }

    private void doRecommend() {
        String keyword = keywordField.getText().trim();
        if (keyword.isEmpty()) {
            JOptionPane.showMessageDialog(this, "请输入书名关键词", "提示", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        // 清空旧结果
        tableModel.setRowCount(0);
        statusLabel.setText("⏳ 正在请求推荐...");
        statusLabel.setForeground(new Color(52, 152, 219));

        // 调用 API（在后台线程执行，避免卡界面）
        SwingWorker<List<RecommendResult>, Void> worker = new SwingWorker<>() {
            @Override
            protected List<RecommendResult> doInBackground() {
                return RecommendClient.recommend(keyword);
            }

            @Override
            protected void done() {
                try {
                    List<RecommendResult> results = get();
                    if (results.isEmpty()) {
                        statusLabel.setText("😕 未找到相关推荐，请检查 Python 服务是否启动");
                        statusLabel.setForeground(new Color(192, 57, 43));
                        return;
                    }
                    for (RecommendResult r : results) {
                        String scoreStr = String.format("%.0f%%", r.score * 100);
                        tableModel.addRow(new Object[]{r.name, r.author, r.price, scoreStr});
                    }
                    statusLabel.setText("✅ 找到 " + results.size() + " 本相关图书");
                    statusLabel.setForeground(new Color(39, 174, 96));
                } catch (Exception e) {
                    statusLabel.setText("❌ 请求出错：" + e.getMessage());
                    statusLabel.setForeground(new Color(192, 57, 43));
                }
            }
        };
        worker.execute();
    }
}