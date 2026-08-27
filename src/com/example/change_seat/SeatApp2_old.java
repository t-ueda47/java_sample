package com.example.change_seat;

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
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

public class SeatApp2_old extends JFrame {
	// 名前txtのパス
	private final String FILE_PATH = "src/com/example/change_seat/name2.txt";
	private final List<JLabel> allSeats = new ArrayList<>();
	private final int TOTAL_SEATS = 30;

	public SeatApp2_old() {
		setTitle("席替えくん Pro - 固定席対応版");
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
		for (int row = 0; row < 5; row++) {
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
	 * ここが修正の核心：シャッフルと配置ロジック
	 */
	private void startShuffle() {
		try {
			List<String> lines = Files.readAllLines(Paths.get(FILE_PATH));
			List<String> randomMembers = new ArrayList<>();
			Map<Integer, String> fixedMap = new HashMap<>();

			// 1. ファイル解析
			for (String line : lines) {
				if (line.trim().isEmpty())
					continue;
				String[] parts = line.split(",");
				if (parts.length < 2)
					continue;

				String name = parts[0].trim();
				try {
					int id = Integer.parseInt(parts[1].trim());
					if (id == -1) {
						randomMembers.add(name);
					} else if (id >= 0 && id < TOTAL_SEATS) {
						fixedMap.put(id, name);
					}
				} catch (NumberFormatException e) {
					System.err.println("ID不正な行をスキップ: " + line);
				}
			}

			// 2. 自由席をシャッフル
			Collections.shuffle(randomMembers);

			// 3. 画面リセット
			for (JLabel seat : allSeats) {
				seat.setText("");
				seat.setForeground(Color.BLACK);
				seat.setBackground(Color.WHITE);
			}

			// 4. 配置
			int randomIdx = 0;
			for (int i = 0; i < allSeats.size(); i++) {
				if (fixedMap.containsKey(i)) {
					// 固定席
					allSeats.get(i).setText(fixedMap.get(i));
					allSeats.get(i).setForeground(Color.BLUE); // 固定は青字
					allSeats.get(i).setBackground(new Color(245, 250, 255));
				} else if (randomIdx < randomMembers.size()) {
					// 自由席
					allSeats.get(i).setText(randomMembers.get(randomIdx));
					randomIdx++;
				}
			}

		} catch (IOException e) {
			JOptionPane.showMessageDialog(this, "ファイルが読み込めません: " + FILE_PATH);
		}
	}

	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> {
			SeatApp2_old frame = new SeatApp2_old();
			frame.setLocationRelativeTo(null);
			frame.setVisible(true);
		});
	}
}