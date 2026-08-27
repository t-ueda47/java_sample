package com.example.maketeam;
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

public class TeamDividerApp extends JFrame {

    // 【定数宣言】チーム数をここで指定します
    private static final int TEAM_COUNT = 7; 
    
    // 【定数宣言】ファイルの配置場所を指定します
    private final String FILE_PATH = "src/com/example/maketeam/name.txt";
    
    // 生徒情報を保持するインナークラス
    private static class Student {
        String name;
        String gender;     // "男" または "女"
        boolean isAbsent;  // 不参加フラグ

        Student(String name, String gender, boolean isAbsent) {
            this.name = name;
            this.gender = gender;
            this.isAbsent = isAbsent;
        }
    }

    private List<Student> students = new ArrayList<>();
    private JPanel teamsContainerPanel;
    private JButton startButton;
    private JLabel statusLabel;

    public TeamDividerApp() {
        setTitle("チーム分けシミュレーター");
        setSize(950, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // 上部コントロールエリア
        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        startButton = new JButton("チーム発表！");
        statusLabel = new JLabel("準備完了");
        
        controlPanel.add(startButton);
        controlPanel.add(statusLabel);
        add(controlPanel, BorderLayout.NORTH);

        // 中央チーム表示エリア（スクロール可能）
        teamsContainerPanel = new JPanel();
        teamsContainerPanel.setLayout(new GridLayout(0, 3, 15, 15));
        teamsContainerPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        JScrollPane scrollPane = new JScrollPane(teamsContainerPanel);
        add(scrollPane, BorderLayout.CENTER);

        // 起動時に自動でテキストファイルを読み込む
        loadStudentFileFromSource();

        // スタートボタンのイベントリスナー
        startButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                divideAndShowTeams();
            }
        });
    }

    // 指定された FILE_PATH からファイルを読み込むメソッド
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
                if (parts.length >= 2) {
                    String name = parts[0].trim();
                    String gender = parts[1].trim();
                    
                    boolean isAbsent = false;
                    if (parts.length >= 3 && "-1".equals(parts[2].trim())) {
                        isAbsent = true;
                    } else {
                        activeCount++;
                    }
                    
                    students.add(new Student(name, gender, isAbsent));
                }
            }
            
            statusLabel.setText("名簿読み込み完了 (参加者: " + activeCount + "名 / チーム数: " + TEAM_COUNT + ")");
            startButton.setEnabled(activeCount > 0);

        } catch (IOException ex) {
            statusLabel.setText("ファイル読み込みエラー");
            JOptionPane.showMessageDialog(this, "ファイルの読み込みに失敗しました。\n" + ex.getMessage(), "エラー", JOptionPane.ERROR_MESSAGE);
        }
    }

    // チーム分けを実行して画面に描画するメソッド
    private void divideAndShowTeams() {
        if (students.isEmpty()) return;

        List<Student> girls = new ArrayList<>();
        List<Student> boys = new ArrayList<>();
        for (Student s : students) {
            if (s.isAbsent) continue; // 不参加者は完全に除外
            
            if ("女".equals(s.gender)) {
                girls.add(s);
            } else {
                boys.add(s);
            }
        }

        // ランダムシャッフル
        Collections.shuffle(girls);
        Collections.shuffle(boys);

        // チーム初期化
        List<List<Student>> teams = new ArrayList<>();
        for (int i = 0; i < TEAM_COUNT; i++) {
            teams.add(new ArrayList<>());
        }

        // 1. 女の子を順番に均等分配
        int teamIndex = 0;
        for (Student girl : girls) {
            teams.get(teamIndex).add(girl);
            teamIndex = (teamIndex + 1) % TEAM_COUNT;
        }

        // 2. 男の子を残りの枠に分配
        for (Student boy : boys) {
            teams.get(teamIndex).add(boy);
            teamIndex = (teamIndex + 1) % TEAM_COUNT;
        }

        // UI描画
        displayTeams(teams);
    }

    // チームを矩形デザインで描画するメソッド
    private void displayTeams(List<List<Student>> teams) {
        teamsContainerPanel.removeAll();

        for (int i = 0; i < teams.size(); i++) {
            List<Student> teamMembers = teams.get(i);
            
            JPanel teamPanel = new JPanel();
            teamPanel.setLayout(new BoxLayout(teamPanel, BoxLayout.Y_AXIS));
            teamPanel.setBackground(Color.WHITE);
            
            TitledBorder border = BorderFactory.createTitledBorder(
                    BorderFactory.createLineBorder(new Color(120, 120, 120), 1), // シンプルな細い枠線
                    "チーム " + (i + 1),
                    TitledBorder.LEADING,
                    TitledBorder.TOP,
                    new Font("SansSerif", Font.BOLD, 14)
            );
            teamPanel.setBorder(border);

            for (Student s : teamMembers) {
                // シンプルな白背景・グレー枠の矩形（名前のみを表示）
                JPanel memberBadge = new JPanel(new BorderLayout());
                memberBadge.setMaximumSize(new Dimension(220, 35));
                memberBadge.setPreferredSize(new Dimension(200, 35));
                memberBadge.setBackground(Color.WHITE);
                memberBadge.setBorder(BorderFactory.createLineBorder(new Color(180, 180, 180), 1));

                JLabel nameLabel = new JLabel(s.name, SwingConstants.CENTER);
                nameLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
                memberBadge.add(nameLabel, BorderLayout.CENTER);

                teamPanel.add(Box.createRigidArea(new Dimension(0, 5)));
                teamPanel.add(memberBadge);
            }

            teamsContainerPanel.add(teamPanel);
        }

        teamsContainerPanel.revalidate();
        teamsContainerPanel.repaint();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new TeamDividerApp().setVisible(true);
            }
        });
    }
}