package com.example.prezen;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.border.TitledBorder;

public class PresentationOrderApp extends JFrame {

    // 【ファイルパス指定】
    private final String FILE_PATH = "src/com/example/prezen/name.txt";
    
    // 生徒情報を保持するクラス
    private static class Student {
        String name;
        boolean isAbsent; // 不参加フラグ

        Student(String name, boolean isAbsent) {
            this.name = name;
            this.isAbsent = isAbsent;
        }
    }

    private List<Student> students = new ArrayList<>();
    private JPanel columnsContainerPanel;
    private JButton startButton;
    private JLabel statusLabel;

    public PresentationOrderApp() {
        setTitle("発表順シミュレーター");
        setSize(950, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // --- 上部コントロールエリア ---
        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        startButton = new JButton("Start");
        startButton.setFont(new Font("SansSerif", Font.BOLD, 16));
        statusLabel = new JLabel("準備完了");
        statusLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));
        
        controlPanel.add(startButton);
        controlPanel.add(statusLabel);
        add(controlPanel, BorderLayout.NORTH);

        // --- 中央表示エリア（3列のグリッド配置） ---
        columnsContainerPanel = new JPanel();
        columnsContainerPanel.setLayout(new GridLayout(1, 3, 20, 0)); // 1行3列
        columnsContainerPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        JScrollPane scrollPane = new JScrollPane(columnsContainerPanel);
        add(scrollPane, BorderLayout.CENTER);

        // 起動時に自動でテキストファイルを読み込む
        loadStudentFileFromSource();

        // Startボタンの動作
        startButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                shuffleAndDisplay();
            }
        });
    }

    // テキストファイルから生徒リストを読み込むメソッド
    private void loadStudentFileFromSource() {
        File file = new File(FILE_PATH);
        
        if (!file.exists()) {
            statusLabel.setText("エラー: ファイルが見つかりません。");
            startButton.setEnabled(false);
            JOptionPane.showMessageDialog(this, 
                "以下のパスにファイルが配置されているか確認してください：\n" + file.getAbsolutePath(), 
                "ファイルが見つかりません", JOptionPane.ERROR_MESSAGE);
            return;
        }

        students.clear();
        int activeCount = 0;

        try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(file), "UTF-8"))) {
            
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                
                String[] parts = line.split(",");
                String name = parts[0].trim();
                
                // 3つ目の項目が "-1" の場合は不参加
                boolean isAbsent = false;
                if (parts.length >= 3 && "-1".equals(parts[2].trim())) {
                    isAbsent = true;
                } else {
                    activeCount++;
                }
                
                students.add(new Student(name, isAbsent));
            }
            
            statusLabel.setText("読み込み完了: 参加者 " + activeCount + "名");
            startButton.setEnabled(activeCount > 0);

        } catch (IOException ex) {
            statusLabel.setText("ファイル読み込みエラー");
            JOptionPane.showMessageDialog(this, "ファイルの読み込みに失敗しました。\n" + ex.getMessage(), "エラー", JOptionPane.ERROR_MESSAGE);
        }
    }

    // 順序をランダムシャッフルして10人ずつ列に配置表示する
    private void shuffleAndDisplay() {
        if (students.isEmpty()) return;

        // 不参加者を除外した参加者リストを作成
        List<Student> activeStudents = new ArrayList<>();
        for (Student s : students) {
            if (!s.isAbsent) {
                activeStudents.add(s);
            }
        }

        // ランダムに並び替え
        Collections.shuffle(activeStudents);

        // UI表示のリセット
        columnsContainerPanel.removeAll();

        int totalActive = activeStudents.size();
        int groupSize = 10; // 1列あたり10人

        // 10人ずつ区切って列を作成（例: 1~10, 11~20, 21~30）
        for (int i = 0; i < totalActive; i += groupSize) {
            int startNum = i + 1;
            int endNum = Math.min(i + groupSize, totalActive);
            
            // 各列の枠組み（パネル）
            JPanel columnPanel = new JPanel();
            columnPanel.setLayout(new BoxLayout(columnPanel, BoxLayout.Y_AXIS));
            columnPanel.setBackground(Color.WHITE);
            
            // 列の見出しタイトル（例: "1 ～ 10 番"）
            TitledBorder border = BorderFactory.createTitledBorder(
                    BorderFactory.createLineBorder(new Color(100, 149, 237), 2),
                    startNum + " ～ " + endNum + " 番",
                    TitledBorder.CENTER,
                    TitledBorder.TOP,
                    new Font("SansSerif", Font.BOLD, 15)
            );
            columnPanel.setBorder(border);

            // 10人分のメンバーカードを作成して配置
            for (int j = i; j < endNum; j++) {
                Student s = activeStudents.get(j);
                int orderNumber = j + 1;

                // メンバー表示用カード（矩形）
                JPanel memberBadge = new JPanel(new BorderLayout());
                memberBadge.setMaximumSize(new Dimension(260, 36));
                memberBadge.setPreferredSize(new Dimension(240, 36));
                memberBadge.setBackground(Color.WHITE);
                memberBadge.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 1));

                // 順番番号（左側）と 名前（中央）のラベル
                JLabel orderLabel = new JLabel("  " + orderNumber + ". ");
                orderLabel.setFont(new Font("SansSerif", Font.BOLD, 13));
                orderLabel.setForeground(new Color(70, 130, 180));

                JLabel nameLabel = new JLabel(s.name, SwingConstants.LEFT);
                nameLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));

                memberBadge.add(orderLabel, BorderLayout.WEST);
                memberBadge.add(nameLabel, BorderLayout.CENTER);

                columnPanel.add(Box.createRigidArea(new Dimension(0, 5))); // 縦方向の間隔
                columnPanel.add(memberBadge);
            }

            columnsContainerPanel.add(columnPanel);
        }

        // 画面を更新して描画
        columnsContainerPanel.revalidate();
        columnsContainerPanel.repaint();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new PresentationOrderApp().setVisible(true);
            }
        });
    }
}