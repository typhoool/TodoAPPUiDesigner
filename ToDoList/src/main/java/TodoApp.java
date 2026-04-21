import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class TodoApp {
    private JFrame frame;
    private JTextField inputField;
    private JButton addButton;
    private JButton deleteButton;
    private JList<String> taskList;
    private JLabel counterLabel;

    private DefaultListModel<String> listModel;

    public TodoApp() {
        frame = new JFrame("To-Do List");
        frame.setLayout(new BorderLayout());

        listModel = new DefaultListModel<>();
        taskList = new JList<>(listModel);

// prawa góra
        JPanel topPanel = new JPanel(new BorderLayout());
        inputField = new JTextField();
        addButton = new JButton("Dodaj");
        topPanel.add(inputField, BorderLayout.CENTER);
        topPanel.add(addButton, BorderLayout.EAST);

// środek
        taskList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(taskList);

// lewo dół 
        JPanel bottomPanel = new JPanel(new BorderLayout());
        deleteButton = new JButton("Usuń");
        counterLabel = new JLabel("Liczba zadań: 0");
        bottomPanel.add(deleteButton, BorderLayout.WEST);
        bottomPanel.add(counterLabel, BorderLayout.EAST);

// frame
        frame.add(topPanel, BorderLayout.NORTH);
        frame.add(scrollPane, BorderLayout.CENTER);
        frame.add(bottomPanel, BorderLayout.SOUTH);

// dodawanie
        addButton.addActionListener(e -> addTask());

// dwuklik usuwanie
        deleteButton.addActionListener(e -> removeTask());

        taskList.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    removeTask();
                }
            }
        });

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setVisible(true);
    }

    private void addTask() {
        String text = inputField.getText();

        if (text.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "Zadanie nie może być puste!");
            return;
        }

        listModel.addElement(text);
        inputField.setText("");
        updateCounter();
    }

    private void removeTask() {
        int index = taskList.getSelectedIndex();

        if (index != -1) {
            listModel.remove(index);
            updateCounter();
        } else {
            JOptionPane.showMessageDialog(frame, "Wybierz zadanie do usunięcia!");
        }
    }

    private void updateCounter() {
        counterLabel.setText("Liczba zadań: " + listModel.getSize());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(TodoApp::new);
    }
}