import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FileDialog;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBoxMenuItem;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JToolBar;
import javax.swing.ImageIcon;
import javax.swing.JComboBox;

public class MainFrame extends JFrame implements ActionListener {
    private final String MENU_FILE_NEW = "새로 만들기(N)";
    private final String MENU_FILE_CLOSE = "끝내기(E)";
    private final String MENU_FILE_OPEN = "열기(O)";
    private final String MENU_FILE_SAVE = "저장(S)";
    private final String MENU_FILE_SAVE_AS = "다른 이름으로 저장(A)";

    private JLabel statusBar;
    private JButton[] colorButtons;
    private JButton selectColorButton;
    private Screen screen = new Screen();
    private JComboBox<Integer> thicknessSelector; 
    private JComboBox<Integer> pointSizeSelector; 

    public MainFrame() {
        add(screen);
        setJMenuBar(createMenuBar());
        statusBar = createStatusBar();
        add(statusBar, BorderLayout.SOUTH);
        add(createToolBar(), BorderLayout.NORTH);
        setSize(800, 600);
        setTitle("그림판");
        setVisible(true);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    private JToolBar createToolBar() {
        JToolBar toolBar = new JToolBar();
        toolBar.setLayout(new FlowLayout(FlowLayout.LEFT));

        JPanel additionalButtonsPanel = new JPanel();
        additionalButtonsPanel.setLayout(new GridLayout(3, 4)); 

        JButton pointButton = new JButton(new ImageIcon("res/dot.png")); 
        pointButton.setPreferredSize(new Dimension(20, 20)); 
        pointButton.addActionListener(e -> {
            screen.setDrawMode(Screen.POINT);
            statusBar.setText("현재 모드: 점");
        });
        additionalButtonsPanel.add(pointButton);

        JButton lineButton = new JButton(new ImageIcon("res/line.png")); 
        lineButton.setPreferredSize(new Dimension(20, 20)); 
        lineButton.addActionListener(e -> {
            screen.setDrawMode(Screen.LINE);
            statusBar.setText("현재 모드: 선");
        });
        additionalButtonsPanel.add(lineButton);

        JButton squareButton = new JButton(new ImageIcon("res/rect.png")); 
        squareButton.setPreferredSize(new Dimension(20, 20)); 
        squareButton.addActionListener(e -> {
            screen.setDrawMode(Screen.SQUARE);
            statusBar.setText("현재 모드: 네모");
        });
        additionalButtonsPanel.add(squareButton);

        JButton fillRectButton = new JButton(new ImageIcon("res/fillrect.png")); 
        fillRectButton.setPreferredSize(new Dimension(20, 20)); 
        fillRectButton.addActionListener(e -> {
            screen.setDrawMode(Screen.FILLED_SQUARE);
            statusBar.setText("현재 모드: 채워진 네모");
        });
        additionalButtonsPanel.add(fillRectButton);

        JButton circleButton = new JButton(new ImageIcon("res/cir.png")); 
        circleButton.setPreferredSize(new Dimension(20, 20)); 
        circleButton.addActionListener(e -> {
            screen.setDrawMode(Screen.CIRCLE);
            statusBar.setText("현재 모드: 원");
        });
        additionalButtonsPanel.add(circleButton);

        JButton fillCircleButton = new JButton(new ImageIcon("res/fillcircle.png")); 
        fillCircleButton.setPreferredSize(new Dimension(20, 20)); 
        fillCircleButton.addActionListener(e -> {
            screen.setDrawMode(Screen.FILLED_CIRCLE); 
            statusBar.setText("현재 모드: 채워진 원");
        });
        additionalButtonsPanel.add(fillCircleButton);

        JButton starButton = new JButton(new ImageIcon("res/star.png")); 
        starButton.setPreferredSize(new Dimension(20, 20)); 
        starButton.addActionListener(e -> {
            screen.setDrawMode(Screen.STAR); 
            statusBar.setText("현재 모드: 별");
        });
        additionalButtonsPanel.add(starButton);

        JButton eraserButton = new JButton(new ImageIcon("res/eraser.png")); 
        eraserButton.setPreferredSize(new Dimension(20, 20)); 
        eraserButton.addActionListener(e -> {
            screen.setDrawMode(Screen.ERASER);
            statusBar.setText("현재 모드: 지우개");
        });
        additionalButtonsPanel.add(eraserButton);

        for (int i = 0; i < 4; i++) {
            JButton additionalButton = new JButton(new ImageIcon("res/close.png")); 
            additionalButton.setPreferredSize(new Dimension(20, 20)); 
            additionalButtonsPanel.add(additionalButton);
        }

        toolBar.add(additionalButtonsPanel);

        JPanel groupSelectColor = new JPanel();
        selectColorButton = new JButton();
        selectColorButton.setBackground(Color.RED);
        selectColorButton.setPreferredSize(new Dimension(60, 60));
        selectColorButton.addActionListener(e -> screen.chooseColor());
        groupSelectColor.add(selectColorButton);

        JPanel groupColors = new JPanel();
        groupColors.setLayout(new GridLayout(3, 5));
        colorButtons = new JButton[15];
        Color[] colors = { Color.BLACK, Color.WHITE, Color.RED, Color.GREEN, Color.BLUE,
                           Color.YELLOW, Color.CYAN, Color.MAGENTA, Color.ORANGE, Color.PINK,
                           Color.GRAY, Color.LIGHT_GRAY, Color.DARK_GRAY,
                           new Color(165, 42, 42),
                           new Color(128, 0, 128) };

        for (int i = 0; i < colorButtons.length; i++) {
            colorButtons[i] = new JButton();
            colorButtons[i].setBackground(colors[i]);
            colorButtons[i].setPreferredSize(new Dimension(20, 20));
            colorButtons[i].addActionListener(e -> {
                JButton sourceButton = (JButton) e.getSource();
                Color selectedColor = sourceButton.getBackground();
                selectColorButton.setBackground(selectedColor);
                screen.setCurrentColor(selectedColor);
            });
            groupColors.add(colorButtons[i]);
        }

        toolBar.add(groupSelectColor);
        toolBar.add(groupColors);

        Integer[] thicknessOptions = {1, 2, 3, 4, 5}; 
        thicknessSelector = new JComboBox<>(thicknessOptions);
        thicknessSelector.setSelectedItem(1);
        thicknessSelector.addActionListener(e -> {
            int thickness = (int) thicknessSelector.getSelectedItem();
            screen.setLineThickness(thickness);
        });
        toolBar.add(new JLabel("선 두께: "));
        toolBar.add(thicknessSelector);

        Integer[] pointSizeOptions = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        pointSizeSelector = new JComboBox<>(pointSizeOptions);
        pointSizeSelector.setSelectedItem(5);
        pointSizeSelector.addActionListener(e -> {
            int pointSize = (int) pointSizeSelector.getSelectedItem();
            screen.setPointSize(pointSize);
        });
        toolBar.add(new JLabel("점 크기: "));
        toolBar.add(pointSizeSelector);

        return toolBar;
    }

    private JLabel createStatusBar() {
        JLabel statusBar = new JLabel("준비");
        statusBar.setBorder(BorderFactory.createEtchedBorder());
        return statusBar;
    }

    private JMenuBar createMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("파일(F)");
        fileMenu.setMnemonic(KeyEvent.VK_F);

        JMenuItem newMenuItem = new JMenuItem(MENU_FILE_NEW);
        newMenuItem.setIcon(new ImageIcon("res/new.png"));
        newMenuItem.addActionListener(this);
        fileMenu.add(newMenuItem);

        JMenuItem saveMenuItem = new JMenuItem(MENU_FILE_SAVE);
        saveMenuItem.setIcon(new ImageIcon("res/save.png"));
        saveMenuItem.addActionListener(this);
        fileMenu.add(saveMenuItem);

        JMenuItem openMenuItem = new JMenuItem(MENU_FILE_OPEN);
        openMenuItem.setIcon(new ImageIcon("res/open.png"));
        openMenuItem.addActionListener(this);
        fileMenu.add(openMenuItem);

        JMenuItem saveAsMenuItem = new JMenuItem(MENU_FILE_SAVE_AS);
        saveAsMenuItem.setIcon(new ImageIcon("res/renamesave.png"));
        saveAsMenuItem.addActionListener(this);
        fileMenu.add(saveAsMenuItem);

        JMenuItem closeMenuItem = new JMenuItem(MENU_FILE_CLOSE);
        closeMenuItem.setIcon(new ImageIcon("res/close.png"));
        closeMenuItem.addActionListener(this);
        fileMenu.add(closeMenuItem);

        menuBar.add(fileMenu);

        JMenu viewMenu = new JMenu("보기(V)");
        JCheckBoxMenuItem showStatusBarItem = new JCheckBoxMenuItem("상태 표시줄");
        showStatusBarItem.setSelected(true);
        viewMenu.add(showStatusBarItem);
        menuBar.add(viewMenu);

        return menuBar;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();
        if (command.equals(MENU_FILE_NEW)) {
            screen.clear();
            statusBar.setText("새로 만들기");
        } else if (command.equals(MENU_FILE_SAVE)) {
            FileDialog fileDialog = new FileDialog(this, "저장", FileDialog.SAVE);
            fileDialog.setVisible(true);
            String filePath = fileDialog.getDirectory() + fileDialog.getFile();
            screen.save(filePath);
            statusBar.setText("저장됨: " + filePath);
        } else if (command.equals(MENU_FILE_SAVE_AS)) {
            FileDialog fileDialog = new FileDialog(this, "다른 이름으로 저장", FileDialog.SAVE);
            fileDialog.setVisible(true);
            String filePath = fileDialog.getDirectory() + fileDialog.getFile();
            if (filePath != null) {
                screen.save(filePath);
                statusBar.setText("다른 이름으로 저장됨: " + filePath);
            }
        } else if (command.equals(MENU_FILE_OPEN)) {
            FileDialog fileDialog = new FileDialog(this, "열기", FileDialog.LOAD);
            fileDialog.setVisible(true);
            String filePath = fileDialog.getDirectory() + fileDialog.getFile();
            screen.load(filePath);
            statusBar.setText("열림: " + filePath);
        } else if (command.equals(MENU_FILE_CLOSE)) {
            System.exit(0);
        }
    }
}
