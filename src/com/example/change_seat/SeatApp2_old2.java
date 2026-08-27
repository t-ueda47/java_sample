package com.example.change_seat;

/**
 * 1列目２列目が７以上の場合不具合
 */
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

public class SeatApp2_old2 extends JFrame {
	// 名前txtのパス
	private final String FILE_PATH = "src/com/example/change_seat/name.txt";
	private final List<JLabel> allSeats = new ArrayList<>();
	private final int TOTAL_SEATS = 30;

	// グリッドの定数（5行 × 6列 = 30席）
	private final int ROWS = 5;
	private final int COLS = 6;

	public SeatApp2_old2() {
		setTitle("席替えくん Pro - 条件付きランダム配置版");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setSize(1000, 750);
		setLayout(new BorderLayout(0, 20));
		getContentPane().setBackground(Color.WHITE);

		// --- STARTボタン ---
		JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 20));
		topPanel.setOpaque(false);
		JButton startButton = new JButton("START");
		startButton.setFont(new Font("MS Gothic", Font.PLAIN, 24));
		startButton.setBackground(Color.WHITE);
		startButton.setPreferredSize(new Dimension(200, 80));
		startButton.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
		startButton.addActionListener(e -> startShuffle());
		topPanel.add(startButton);
		add(topPanel, BorderLayout.NORTH);

		// --- 席配置エリア ---
		JPanel mainPanel = new JPanel(new GridLayout(1, 3, 40, 0));
		mainPanel.setOpaque(false);
		mainPanel.setBorder(BorderFactory.createEmptyBorder(0, 50, 50, 50));

		JPanel[] islands = new JPanel[3];
		for (int i = 0; i < 3; i++) {
			islands[i] = new JPanel(new GridLayout(5, 2, 0, 15));
			islands[i].setOpaque(false);
			mainPanel.add(islands[i]);
		}

		// 行優先（左上から右へ）でリストに登録
		for (int row = 0; row < ROWS; row++) {
			for (int isl = 0; isl < 3; isl++) {
				for (int col = 0; col < 2; col++) {
					JLabel seat = createSeatLabel();
					if (col % 2 != 0) {
						seat.setBorder(BorderFactory.createCompoundBorder(
								BorderFactory.createMatteBorder(0, 1, 0, 0, Color.BLACK),
								seat.getBorder()));
					}
					islands[isl].add(seat);
					allSeats.add(seat);
				}
			}
		}
		add(mainPanel, BorderLayout.CENTER);
	}

	private JLabel createSeatLabel() {
		JLabel label = new JLabel("", SwingConstants.CENTER);
		label.setOpaque(true);
		label.setBackground(Color.WHITE);
		label.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
		label.setFont(new Font("Meiryo", Font.BOLD, 18));
		return label;
	}

	/**
	 * 優先度付き段階的シャッフル（行・列ともに完全ランダム化）
	 */
	private void startShuffle() {
		try {
			List<String> lines = Files.readAllLines(Paths.get(FILE_PATH));

			// 条件別の生徒リスト
			List<String> row1Members = new ArrayList<>();
			List<String> row2Members = new ArrayList<>();
			List<List<String>> colMembers = new ArrayList<>(); // 0〜5列目用
			for (int i = 0; i < COLS; i++) {
				colMembers.add(new ArrayList<>());
			}
			List<String> generalMembers = new ArrayList<>();

			// 1. ファイル解析
			for (String line : lines) {
				if (line.trim().isEmpty()) continue;
				String[] parts = line.split(",");
				if (parts.length < 2) continue;

				String name = parts[0].trim();
				String condition = parts[1].trim().toLowerCase();

				if (condition.equals("1")) {
					row1Members.add(name);
				} else if (condition.equals("2")) {
					row2Members.add(name);
				} else if (condition.startsWith("c")) {
					try {
						int colNum = Integer.parseInt(condition.substring(1)) - 1;
						if (colNum >= 0 && colNum < COLS) {
							colMembers.get(colNum).add(name);
						} else {
							generalMembers.add(name);
						}
					} catch (NumberFormatException e) {
						generalMembers.add(name);
					}
				} else {
					generalMembers.add(name);
				}
			}

			// 2. 各グループの生徒リストをシャッフル
			Collections.shuffle(row1Members);
			Collections.shuffle(row2Members);
			for (List<String> colList : colMembers) {
				Collections.shuffle(colList);
			}
			Collections.shuffle(generalMembers);

			// 3. 画面表示の初期化
			for (JLabel seat : allSeats) {
				seat.setText("");
				seat.setForeground(Color.BLACK);
				seat.setBackground(Color.WHITE);
			}

			// 4. 配置処理のための座席管理配列
			String[] seatAssignments = new String[TOTAL_SEATS];

			// 【処理①】 1行目希望者の配置 (バグ修正：1行目の全6席をシャッフルして割り当て)
			if (!row1Members.isEmpty()) {
				List<Integer> row1Indices = new ArrayList<>();
				for (int c = 0; c < COLS; c++) {
					row1Indices.add(0 * COLS + c); // 1行目の席インデックス (0〜5)
				}
				Collections.shuffle(row1Indices); // 席の位置をシャッフル
				
				for (int i = 0; i < row1Members.size() && i < row1Indices.size(); i++) {
					seatAssignments[row1Indices.get(i)] = row1Members.get(i);
				}
			}

			// 【処理②】 2行目希望者の配置 (バグ修正：2行目の全6席をシャッフルして割り当て)
			if (!row2Members.isEmpty()) {
				List<Integer> row2Indices = new ArrayList<>();
				for (int c = 0; c < COLS; c++) {
					row2Indices.add(1 * COLS + c); // 2行目の席インデックス (6〜11)
				}
				Collections.shuffle(row2Indices); // 席の位置をシャッフル
				
				for (int i = 0; i < row2Members.size() && i < row2Indices.size(); i++) {
					seatAssignments[row2Indices.get(i)] = row2Members.get(i);
				}
			}

			// 【処理③】 列希望者の配置 (1・2行目で埋まっている席は避ける、席位置もシャッフル)
			for (int c = 0; c < COLS; c++) {
				List<String> currentColMembers = colMembers.get(c);
				if (currentColMembers.isEmpty()) continue;

				List<Integer> availableSeatIndices = new ArrayList<>();
				for (int r = 0; r < ROWS; r++) {
					int seatIdx = r * COLS + c;
					if (seatAssignments[seatIdx] == null) {
						availableSeatIndices.add(seatIdx);
					}
				}
				Collections.shuffle(availableSeatIndices);

				for (int i = 0; i < currentColMembers.size() && i < availableSeatIndices.size(); i++) {
					int targetSeatIdx = availableSeatIndices.get(i);
					seatAssignments[targetSeatIdx] = currentColMembers.get(i);
				}
			}

			// 【最後】 一般席（条件なし）の配置
			int genIdx = 0;
			for (int i = 0; i < TOTAL_SEATS; i++) {
				if (seatAssignments[i] == null && genIdx < generalMembers.size()) {
					seatAssignments[i] = generalMembers.get(genIdx++);
				}
			}

			// 5. 画面のJLabelへ一斉反映
			for (int i = 0; i < TOTAL_SEATS; i++) {
				if (seatAssignments[i] != null) {
					String studentName = seatAssignments[i];
					allSeats.get(i).setText(studentName);
					
					// 1行目希望（1）または2行目希望（2）の生徒だけを青文字にする
					if (row1Members.contains(studentName) || row2Members.contains(studentName)) {
						allSeats.get(i).setForeground(Color.BLUE);
					}
				}
			}

		} catch (IOException e) {
			JOptionPane.showMessageDialog(this, "ファイルが読み込めません: " + FILE_PATH);
		}
	}

	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> {
			SeatApp2_old2 frame = new SeatApp2_old2();
			frame.setLocationRelativeTo(null);
			frame.setVisible(true);
		});
	}
}