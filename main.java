import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.Date;
class Task {
    public String desc;
    public boolean done;
    public LocalDateTime due;

    public Task(String d, LocalDateTime dt) {
        desc = d;
        due = dt;
    }
}
public class TodoApp extends JFrame {
    DefaultListModel<Task> listModel = new DefaultListModel<>();
    JList<Task> taskList = new JList<>(listModel);
    JTextField taskField = new JTextField();
    JSpinner dateSpinner = new JSpinner(new SpinnerDateModel());
    Point click;
    DateTimeFormatter FMT = DateTimeFormatter.ofPattern("MMM dd, yHH:mm");

    public TodoApp() {
        setUndecorated(true);
        setBackground(new Color(0, 0, 0, 0));
        setTitle("TO DO APP");
        setSize(800, 600);
        setLocationRelativeTo(null);
        JPanel glass = new JPanel(new BorderLayout()) {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(255, 255, 255, 190));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
                g2.setColor(new Color(255, 255, 255, 100));
                g2.setStroke(new BasicStroke(2));
                g2.drawRoundRect(1, 1, getWidth() - 2, getHeight() - 2, 30, 30);
            }
        };
        glass.setOpaque(false);
        setContentPane(glass);

        JPanel titleBar = new JPanel(new BorderLayout());
        titleBar.setOpaque(false);
        titleBar.setBorder(BorderFactory.createEmptyBorder(15, 25, 10, 25));
        JLabel title = new JLabel("TO DO APP");
        title.setFont(new Font("Inter", Font.BOLD, 22));
        title.setForeground(new Color(30, 41, 59));
        JPanel controls = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 0));
        controls.setOpaque(false);
        JButton close = mkBtn("×", new Color(239, 68, 68), 22);
        close.addActionListener(e -> System.exit(0));
        JButton min = mkBtn("−", new Color(148, 163, 184), 22);
        min.addActionListener(e -> setExtendedState(JFrame.ICONIFIED));
        controls.add(min);
        controls.add(close);
        titleBar.add(title, BorderLayout.WEST);
        titleBar.add(controls, BorderLayout.EAST);
        titleBar.addMouseListener(new MouseAdapter() {
            public void mousePressed(MouseEvent e) {
                click = e.getPoint();
            }
        });
        titleBar.addMouseMotionListener(new MouseMotionAdapter() {
            public void mouseDragged(MouseEvent e) {
                setLocation(getLocation().x + e.getX() - click.x, getLocation().y + e.getY() - click.y);
            }
        });
        glass.add(titleBar, BorderLayout.NORTH);

        taskList.setOpaque(false);
        taskList.setBackground(new Color(0, 0, 0, 0));
        taskList.setFixedCellHeight(75);
        taskList.setCellRenderer(new GlassRenderer());
        taskList.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int idx = taskList.locationToIndex(e.getPoint());
                if (idx != -1 && taskList.getCellBounds(idx, idx).contains(e.getPoint())) {
                    listModel.getElementAt(idx).done ^= true;
                    taskList.repaint();
                }
            }
        });
        JScrollPane sp = new JScrollPane(taskList);
        sp.setOpaque(false);
        sp.getViewport().setOpaque(false);
        sp.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));
        glass.add(sp, BorderLayout.CENTER);

        JPanel footer = new JPanel(new GridBagLayout());
        footer.setOpaque(false);
        footer.setBorder(BorderFactory.createEmptyBorder(20, 30, 40, 30));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;
        gbc.insets = new Insets(0, 0, 5, 10);
        gbc.weightx = 1.0;
        taskField.setFont(new Font("Inter", Font.PLAIN, 18));
        taskField.setBorder(
                BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(203, 213, 225), 1, true),
                        BorderFactory.createEmptyBorder(12, 18, 12, 18)));
        gbc.gridwidth = 2;
        footer.add(taskField, gbc);
        dateSpinner.setEditor(new JSpinner.DateEditor(dateSpinner, "MMM dd, yHH:mm"));
        dateSpinner.setFont(new Font("Inter", Font.PLAIN, 16));
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        gbc.weightx = 0.2;
        footer.add(new JLabel("Due:"), gbc);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        footer.add(dateSpinner, gbc);
        JButton addBtn = mkActionBtn("Add", new Color(37, 99, 235));
        addBtn.addActionListener(e -> add());
        taskField.addActionListener(e -> add());
        JButton delBtn = mkActionBtn("Del", new Color(220, 38, 38));
        delBtn.addActionListener(e -> {
            int i = taskList.getSelectedIndex();
            if (i != -1)
                listModel.remove(i);
        });
        JPanel btns = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        btns.setOpaque(false);
        btns.add(addBtn);
        btns.add(delBtn);
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(10, 0, 0, 0);
        footer.add(btns, gbc);
        glass.add(footer, BorderLayout.SOUTH);
        listModel.addElement(new Task("Check out the condensed code!", LocalDateTime.now().plusDays(1)));
    }

    private JButton mkBtn(String t, Color c, int s) {
        JButton b = new JButton(t);
        b.setFont(new Font("Inter", Font.BOLD, s));
        b.setForeground(c);
        b.setBorderPainted(false);
        b.setContentAreaFilled(false);
        return b;
    }

    private JButton mkActionBtn(String t, Color c) {
        JButton b = new JButton(t);
        b.setBackground(c);
        b.setForeground(Color.WHITE);
        b.setFont(new Font("Inter", Font.BOLD, 14));
        b.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        b.setOpaque(true);
        return b;
    }

    private void add() {
        if (!taskField.getText().trim().isEmpty()) {
            listModel.addElement(new Task(taskField.getText().trim(),
                    ((Date) dateSpinner.getValue()).toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime()));
            taskField.setText("");
        }
    }

    class GlassRenderer extends DefaultListCellRenderer {
        public Component getListCellRendererComponent(JList<?> l, Object v, int i, boolean sel, boolean foc) {
            Task t = (Task) v;
            JPanel p = new JPanel(new BorderLayout(15, 0)) {
                protected void paintComponent(Graphics g) {
                    super.paintComponent(g);
                    if (sel) {
                        Graphics2D g2 = (Graphics2D) g;
                        g2.setColor(new Color(37, 99, 235, 30));
                        g2.fillRoundRect(5, 5, getWidth() - 10, getHeight() - 10, 15, 15);
                    }
                }
            };
            p.setOpaque(false);
            p.setBorder(BorderFactory.createEmptyBorder(12, 20, 12, 20));
            JPanel c = new JPanel(new GridLayout(2, 1));
            c.setOpaque(false);
            JLabel d = new JLabel(t.done ? "<html><strike>" + t.desc + "</strike></html>" : t.desc);
            d.setFont(new Font("Inter", Font.BOLD, 16));
            d.setForeground(t.done ? new Color(148, 163, 184) : new Color(30, 41, 59));
            JLabel dt = new JLabel(t.due != null ? "Due: " + t.due.format(FMT) : "");
            dt.setFont(new Font("Inter", Font.PLAIN, 12));
            dt.setForeground(new Color(100, 116, 139));
            c.add(d);
            c.add(dt);
            JPanel ind = new JPanel() {
                protected void paintComponent(Graphics g) {
                    Graphics2D g2 = (Graphics2D) g;
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    if (t.done) {
                        g2.setColor(new Color(34, 197, 94));
                        g2.fillOval(5, 10, 20, 20);
                        g2.setColor(Color.WHITE);
                        g2.setStroke(new BasicStroke(2));
                        g2.drawLine(10, 20, 13, 23);
                        g2.drawLine(13, 23, 20, 16);
                    } else {
                        g2.setColor(new Color(148, 163, 184));
                        g2.setStroke(new BasicStroke(2));
                        g2.drawOval(5, 10, 20, 20);
                    }
                }
            };
            ind.setPreferredSize(new Dimension(30, 40));
            ind.setOpaque(false);
            p.add(ind, BorderLayout.WEST);
            p.add(c, BorderLayout.CENTER);
            return p;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TodoApp().setVisible(true));
    }
}
