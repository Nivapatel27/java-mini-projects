import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

class Book {
    String name;
    boolean issued;

    Book(String name) {
        this.name = name;
        this.issued = false;
    }
}

public class LibraryGUI extends JFrame implements ActionListener {

    JTextField bookField;
    JTextArea displayArea;
    JButton addBtn, viewBtn, issueBtn, returnBtn, deleteBtn, searchBtn;

    ArrayList<Book> books = new ArrayList<>();

    LibraryGUI() {
        setTitle("📚 Library Management System");
        setSize(500, 450);
        setLayout(new BorderLayout());

        // Top Panel
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new GridLayout(2, 1, 10, 10));

        JPanel inputPanel = new JPanel();
        inputPanel.add(new JLabel("Book Name: "));
        bookField = new JTextField(20);
        inputPanel.add(bookField);

        JPanel buttonPanel = new JPanel();
        addBtn = new JButton("Add");
        viewBtn = new JButton("View");
        issueBtn = new JButton("Issue");
        returnBtn = new JButton("Return");
        deleteBtn = new JButton("Delete");
        searchBtn = new JButton("Search");

        buttonPanel.add(addBtn);
        buttonPanel.add(viewBtn);
        buttonPanel.add(issueBtn);
        buttonPanel.add(returnBtn);
        buttonPanel.add(deleteBtn);
        buttonPanel.add(searchBtn);

        topPanel.add(inputPanel);
        topPanel.add(buttonPanel);

        // Center Display
        displayArea = new JTextArea();
        displayArea.setFont(new Font("Arial", Font.PLAIN, 14));
        displayArea.setEditable(false);
        JScrollPane scroll = new JScrollPane(displayArea);

        add(topPanel, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);

        // Button Actions
        addBtn.addActionListener(this);
        viewBtn.addActionListener(this);
        issueBtn.addActionListener(this);
        returnBtn.addActionListener(this);
        deleteBtn.addActionListener(this);
        searchBtn.addActionListener(this);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String bookName = bookField.getText().trim();

        if (bookName.isEmpty()) {
            JOptionPane.showMessageDialog(this, "❗ Enter book name!");
            return;
        }

        if (e.getSource() == addBtn) {
            books.add(new Book(bookName));
            JOptionPane.showMessageDialog(this, "✅ Book Added!");
            bookField.setText("");
        }

        else if (e.getSource() == viewBtn) {
            displayArea.setText("");
            if (books.isEmpty()) {
                displayArea.setText("⚠️ No books available.");
            } else {
                for (Book b : books) {
                    String status = b.issued ? "Issued" : "Available";
                    displayArea.append("📘 " + b.name + " - " + status + "\n");
                }
            }
        }

        else if (e.getSource() == issueBtn) {
            for (Book b : books) {
                if (b.name.equalsIgnoreCase(bookName)) {
                    if (!b.issued) {
                        b.issued = true;
                        JOptionPane.showMessageDialog(this, "📕 Book Issued!");
                    } else {
                        JOptionPane.showMessageDialog(this, "⚠️ Already Issued!");
                    }
                    return;
                }
            }
            JOptionPane.showMessageDialog(this, "❌ Book not found!");
        }

        else if (e.getSource() == returnBtn) {
            for (Book b : books) {
                if (b.name.equalsIgnoreCase(bookName)) {
                    if (b.issued) {
                        b.issued = false;
                        JOptionPane.showMessageDialog(this, "🔄 Book Returned!");
                    } else {
                        JOptionPane.showMessageDialog(this, "⚠️ Not issued!");
                    }
                    return;
                }
            }
            JOptionPane.showMessageDialog(this, "❌ Book not found!");
        }

        else if (e.getSource() == deleteBtn) {
            boolean removed = books.removeIf(b -> b.name.equalsIgnoreCase(bookName));
            if (removed) {
                JOptionPane.showMessageDialog(this, "🗑️ Book Deleted!");
            } else {
                JOptionPane.showMessageDialog(this, "❌ Book not found!");
            }
        }

        else if (e.getSource() == searchBtn) {
            for (Book b : books) {
                if (b.name.equalsIgnoreCase(bookName)) {
                    String status = b.issued ? "Issued" : "Available";
                    JOptionPane.showMessageDialog(this, "🔍 Found: " + b.name + " - " + status);
                    return;
                }
            }
            JOptionPane.showMessageDialog(this, "❌ Book not found!");
        }
    }

    public static void main(String[] args) {
        new LibraryGUI();
    }
}