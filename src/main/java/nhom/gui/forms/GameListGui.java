package nhom.gui.forms;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import nhom.bll.GameBll;
import model.Gamee;

public class GameListGui extends JPanel {
    private JPanel cardPanel;
    private JTextField searchField;
    private JComboBox<String> genreComboBox;
    private JButton addButton;
    private GameBll gameBll;
    private List<Gamee> games;
    private List<Gamee> filteredGames;
    private Gamee selectedGame;
    private Map<String, String> genreMap;

    public GameListGui(GameBll gameBll) {
        this.gameBll = gameBll;
        games = new ArrayList<>();
        filteredGames = new ArrayList<>();
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        // Thanh chức năng trên cùng
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(Color.WHITE);

        // Tiêu đề
        JLabel titleLabel = new JLabel("Danh sách game");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(new Color(52, 152, 219));
        topPanel.add(titleLabel, BorderLayout.WEST);

        // Thanh tìm kiếm và lọc
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        searchPanel.setBackground(Color.WHITE);
        searchField = new JTextField(15);
        searchField.setFont(new Font("Arial", Font.PLAIN, 14));
        searchField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(52, 152, 219), 1, true),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));

        // Initialize genre map
        genreMap = new LinkedHashMap<>();
        genreMap.put("MOBA", "TL0001");
        genreMap.put("FPS", "TL0002");
        genreMap.put("Battle Royale", "TL0003");
        genreMap.put("Sports", "TL0004");

        // Create genre combobox
        List<String> genreNames = new ArrayList<>(genreMap.keySet());
        genreNames.add(0, "Tất cả thể loại");
        genreComboBox = new JComboBox<>(genreNames.toArray(new String[0]));
        genreComboBox.setFont(new Font("Arial", Font.PLAIN, 14));
        genreComboBox.setBackground(Color.WHITE);
        genreComboBox.addActionListener(e -> filterGames());

        searchPanel.add(searchField);
        JLabel theloai = new JLabel("Thể loại: ");
        theloai.setFont(new Font("Arial", Font.PLAIN, 14));
        searchPanel.add(theloai);
        searchPanel.add(genreComboBox);

        // Nút thêm game
        addButton = new JButton("Thêm game");
        addButton.setBackground(new Color(46, 204, 113));
        addButton.setForeground(Color.WHITE);
        addButton.setFocusPainted(false);
        addButton.setFont(new Font("Arial", Font.BOLD, 13));
        addButton.setBorder(null);
        addButton.setPreferredSize(new Dimension(100, 30));
        addButton.addActionListener(e -> showAddGameDialog());
        searchPanel.add(addButton);

        topPanel.add(searchPanel, BorderLayout.EAST);
        add(topPanel, BorderLayout.NORTH);

        // Panel chứa các card game
        cardPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 20));
        cardPanel.setBackground(Color.WHITE);
        cardPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(cardPanel, BorderLayout.CENTER);

        // Load dữ liệu
        loadGamesFromDB();
        loadGameCards();

        // Thêm sự kiện tìm kiếm
        searchField.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void changedUpdate(javax.swing.event.DocumentEvent e) { filterGames(); }
            public void removeUpdate(javax.swing.event.DocumentEvent e) { filterGames(); }
            public void insertUpdate(javax.swing.event.DocumentEvent e) { filterGames(); }
        });
    }

    private void loadGamesFromDB() {
        try {
            games = gameBll.getAllGames();
            filteredGames.clear();
            filteredGames.addAll(games);
            filterGames();
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Lỗi khi tải dữ liệu game từ database: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void loadGameCards() {
        cardPanel.removeAll();
        for (Gamee g : filteredGames) {
            cardPanel.add(createGameCard(g));
        }
        cardPanel.revalidate();
        cardPanel.repaint();
    }

    private JPanel createGameCard(Gamee g) {
        JPanel card = new JPanel();
        card.setPreferredSize(new Dimension(220, 140));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(52, 152, 219), 2, true),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));

        JLabel nameLabel = new JLabel(g.getTenGame());
        nameLabel.setFont(new Font("Arial", Font.BOLD, 16));
        nameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel genreLabel = new JLabel("Thể loại: " + g.getTenTheLoai());
        genreLabel.setFont(new Font("Arial", Font.PLAIN, 13));
        genreLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel statusLabel = new JLabel("Giá: " + String.format("%,.0f", g.getGiaGame()) + " VNĐ");
        statusLabel.setFont(new Font("Arial", Font.BOLD, 13));
        statusLabel.setForeground(new Color(39, 174, 96));
        statusLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(nameLabel);
        card.add(Box.createVerticalStrut(8));
        card.add(genreLabel);
        card.add(Box.createVerticalStrut(8));
        card.add(statusLabel);

        // Hiệu ứng hover
        card.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent evt) {
                card.setBackground(new Color(235, 245, 255));
            }
            public void mouseExited(MouseEvent evt) {
                card.setBackground(Color.WHITE);
            }
        });

        // Xử lý click
        card.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                selectedGame = g;
                highlightSelectedCard(card);
                showGameOptionsDialog();
            }
        });

        return card;
    }

    private void filterGames() {
        String searchText = searchField.getText().toLowerCase();
        String selectedGenre = (String) genreComboBox.getSelectedItem();
        
        filteredGames.clear();
        for (Gamee game : games) {
            boolean matchesSearch = game.getTenGame().toLowerCase().contains(searchText);
            boolean matchesGenre = selectedGenre.equals("Tất cả thể loại") || 
                                 (game.getTenTheLoai() != null && game.getTenTheLoai().equals(selectedGenre));
            
            if (matchesSearch && matchesGenre) {
                filteredGames.add(game);
            }
        }
        
        loadGameCards();
    }

    private void showGameOptionsDialog() {
        if (selectedGame == null) return;

        String[] options = {"Sửa game", "Xóa game", "Hủy"};
        int choice = JOptionPane.showOptionDialog(this,
            "Chọn thao tác cho game '" + selectedGame.getTenGame() + "'",
            "Tùy chọn",
            JOptionPane.DEFAULT_OPTION,
            JOptionPane.QUESTION_MESSAGE,
            null,
            options,
            options[0]);

        switch (choice) {
            case 0: // Sửa game
                showEditGameDialog();
                break;
            case 1: // Xóa game
                deleteSelectedGame();
                break;
            default:
                selectedGame = null;
                highlightSelectedCard(null);
                break;
        }
    }

    private void showAddGameDialog() {
        JPanel panel = new JPanel(new GridLayout(0, 2, 5, 5));
        JTextField maGameField = new JTextField(20);
        JTextField tenGameField = new JTextField(20);
        JTextField giaGameField = new JTextField(20);
        JTextField maDichVuField = new JTextField("DV0001", 20);
        maDichVuField.setEditable(false);
        JComboBox<String> theLoaiComboBox = new JComboBox<>(genreMap.keySet().toArray(new String[0]));

        panel.add(new JLabel("Mã game:"));
        panel.add(maGameField);
        panel.add(new JLabel("Tên game:"));
        panel.add(tenGameField);
        panel.add(new JLabel("Thể loại:"));
        panel.add(theLoaiComboBox);
        panel.add(new JLabel("Giá game (VNĐ):"));
        panel.add(giaGameField);
        panel.add(new JLabel("Mã dịch vụ:"));
        panel.add(maDichVuField);

        int result = JOptionPane.showConfirmDialog(this, panel, 
            "Thêm game mới", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (result == JOptionPane.OK_OPTION) {
            try {
                String tenGame = tenGameField.getText().trim();
                String maGame = maGameField.getText().trim();
                String selectedTenTheLoai = (String) theLoaiComboBox.getSelectedItem();
                double giaGame = Double.parseDouble(giaGameField.getText().trim());
                String maDichVu = maDichVuField.getText().trim();

                if (maGame.isEmpty() || tenGame.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Vui lòng nhập tên game!", 
                        "Lỗi", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                String maTheLoai = genreMap.get(selectedTenTheLoai);
                if (maTheLoai == null) {
                    JOptionPane.showMessageDialog(this, "Lỗi: Không tìm thấy mã thể loại cho \"" + selectedTenTheLoai + "\".",
                            "Lỗi", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Gamee newGame = new Gamee();
                newGame.setMaGame(maGame);
                newGame.setTenGame(tenGame);
                newGame.setMaTheLoai(maTheLoai);
                newGame.setGiaGame(giaGame);
                newGame.setMaDichVu(maDichVu);
                
                if (gameBll.addGame(newGame)) {
                    loadGamesFromDB();
                    filterGames();
                    JOptionPane.showMessageDialog(this, "Thêm game thành công!", 
                        "Thông báo", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(this, "Không thể thêm game!", 
                        "Lỗi", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Giá game không hợp lệ!", 
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Lỗi khi thêm game: " + e.getMessage(), 
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void showEditGameDialog() {
        if (selectedGame == null) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn game cần sửa!", "Thông báo", JOptionPane.WARNING_MESSAGE);
            return;
        }

        JPanel panel = new JPanel(new GridLayout(0, 2, 5, 5));
        JTextField tenGameField = new JTextField(selectedGame.getTenGame(), 20);
        JTextField giaGameField = new JTextField(String.valueOf(selectedGame.getGiaGame()), 20);
        JComboBox<String> theLoaiComboBox = new JComboBox<>(genreMap.keySet().toArray(new String[0]));
        
        String currentTenTheLoai = null;
        for (Map.Entry<String, String> entry : genreMap.entrySet()) {
            if (entry.getValue().equals(selectedGame.getMaTheLoai())) {
                currentTenTheLoai = entry.getKey();
                break;
            }
        }
        if (currentTenTheLoai != null) {
            theLoaiComboBox.setSelectedItem(currentTenTheLoai);
        }

        panel.add(new JLabel("Tên game:"));
        panel.add(tenGameField);
        panel.add(new JLabel("Thể loại:"));
        panel.add(theLoaiComboBox);
        panel.add(new JLabel("Giá game (VNĐ):"));
        panel.add(giaGameField);

        int result = JOptionPane.showConfirmDialog(this, panel,
            "Sửa thông tin game", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (result == JOptionPane.OK_OPTION) {
            try {
                String tenGame = tenGameField.getText().trim();
                String selectedTenTheLoai = (String) theLoaiComboBox.getSelectedItem();
                double giaGame = Double.parseDouble(giaGameField.getText().trim());

                if (tenGame.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Vui lòng nhập tên game!",
                        "Lỗi", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                String maTheLoaiMoi = genreMap.get(selectedTenTheLoai);
                if (maTheLoaiMoi == null) {
                    JOptionPane.showMessageDialog(this, "Lỗi: Không tìm thấy mã thể loại cho \"" + selectedTenTheLoai + "\".",
                            "Lỗi", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                selectedGame.setTenGame(tenGame);
                selectedGame.setMaTheLoai(maTheLoaiMoi);
                selectedGame.setGiaGame(giaGame);

                if (gameBll.updateGame(selectedGame)) {
                    loadGamesFromDB();
                    JOptionPane.showMessageDialog(this, "Sửa game thành công!",
                        "Thông báo", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(this, "Không thể sửa game!",
                        "Lỗi", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Giá game không hợp lệ!",
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Lỗi khi sửa game: " + e.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        }
        selectedGame = null;
        highlightSelectedCard(null);
    }

    private void deleteSelectedGame() {
        if (selectedGame == null) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn game cần xóa!", "Thông báo", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
            "Bạn có chắc chắn muốn xóa game '" + selectedGame.getTenGame() + "'?",
            "Xác nhận xóa",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE);

        if (confirm == JOptionPane.YES_OPTION) {
            try {
                if (gameBll.deleteGame(selectedGame.getMaGame())) {
                    loadGamesFromDB();
                    selectedGame = null;
                    JOptionPane.showMessageDialog(this, "Xóa game thành công!", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(this, "Không thể xóa game!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Lỗi khi xóa game: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void highlightSelectedCard(JPanel card) {
        for (Component comp : cardPanel.getComponents()) {
            if (comp instanceof JPanel) {
                ((JPanel) comp).setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(52, 152, 219), 2, true),
                    BorderFactory.createEmptyBorder(10, 10, 10, 10)
                ));
            }
        }
        if (card != null) {
            card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.BLUE, 3, true),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
            ));
        }
    }
}
