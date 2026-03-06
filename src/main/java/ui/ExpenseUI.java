package ui;
import model.Expense;

import javax.swing.table.DefaultTableModel;
import javax.swing.JScrollPane;
import javax.swing.JTable;

import javax.swing.*;
import java.util.ArrayList;
import java.util.HashMap;


public class ExpenseUI {
    public static void main(String[] args) {

        db.DBConnection.getConnection();


        // Table columns
        String[] columns = {"Paid By", "Product", "Amount","Date"};
        DefaultTableModel tableModel = new DefaultTableModel(columns, 0);

        ArrayList<Expense> expenses = dao.ExpenseDAO.getAllExpenses();
        for (Expense e : expenses) {
            tableModel.addRow(new Object[]{
                    e.getPaidBy(),
                    e.getProduct(),
                    e.getAmount(),
                    e.getDate()
            });
        }


        System.out.println("Loaded from DB: " + expenses.size());


        JFrame frame = new JFrame("Expense Manager");
        frame.setSize(450,580);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        // JTable
        JTable table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(30, 390, 380, 100);
        frame.add(scrollPane);





        JLabel nameLabel = new JLabel("paid by");
        nameLabel.setBounds(30,30,80,25);
        frame.add(nameLabel);

        JTextField nameField = new JTextField();
        nameField.setBounds(120, 30, 200, 25);
        frame.add(nameField);

        // Product
        JLabel productLabel = new JLabel("Product:");
        productLabel.setBounds(30, 70, 80, 25);
        frame.add(productLabel);

        JTextField productField = new JTextField();
        productField.setBounds(120, 70, 200, 25);
        frame.add(productField);

        // Amount
        JLabel amountLabel = new JLabel("Amount:");
        amountLabel.setBounds(30, 110, 80, 25);
        frame.add(amountLabel);

        JTextField amountField = new JTextField();
        amountField.setBounds(120, 110, 200, 25);
        frame.add(amountField);


        // From Date
        JLabel fromDateLabel = new JLabel("From Date (YYYY-MM-DD):");
        fromDateLabel.setBounds(30, 180, 180, 25);
        frame.add(fromDateLabel);

        JTextField fromDateField = new JTextField();
        fromDateField.setBounds(220, 180, 150, 25);
        frame.add(fromDateField);

        // To Date
        JLabel toDateLabel = new JLabel("To Date (YYYY-MM-DD):");
        toDateLabel.setBounds(30, 220, 180, 25);
        frame.add(toDateLabel);

        JTextField toDateField = new JTextField();
        toDateField.setBounds(220, 220, 150, 25);
        frame.add(toDateField);


        // Button
        JButton addButton = new JButton("Add Expense");
        addButton.setBounds(120, 140, 130, 30);
        frame.add(addButton);

        JButton calculateButton = new JButton("Calculate Settlement");
        calculateButton.setBounds(120, 300, 180, 30);
        frame.add(calculateButton);

        JButton deleteButton = new JButton("Delete Selected");
        deleteButton.setBounds(120, 340, 180, 30);
        frame.add(deleteButton);

        JButton filterButton = new JButton("Filter By Date");
        filterButton.setBounds(120, 250, 180, 30);
        frame.add(filterButton);


        filterButton.addActionListener(e -> {
            // Step 1: read fromDate
            String fromDate = fromDateField.getText();

            // Step 2: read toDate
            String toDate = toDateField.getText();

            // Basic validation
            if (fromDate.isEmpty() || toDate.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please enter both From Date and To Date!");
                return; // yahin stop kar do
            }

            // Optional: simple format hint (YYYY-MM-DD)
            // (abhi strict validation nahi, sirf hint)
            if (!fromDate.matches("\\d{4}-\\d{2}-\\d{2}") || !toDate.matches("\\d{4}-\\d{2}-\\d{2}")) {
                JOptionPane.showMessageDialog(frame, "Please use date format: YYYY-MM-DD");
                return;
            }

            // Step 3: call DAO and get filtered list
            ArrayList<Expense> filteredList =
                    dao.ExpenseDAO.getExpensesByDate(fromDate, toDate);

            // Step 4: clear expenses list
            expenses.clear();

            // Step 5: add new data to expenses
            expenses.addAll(filteredList);

            // Step 6: clear table
            tableModel.setRowCount(0);

            // Step 7: fill table from expenses
            for (Expense exp : expenses) {
                tableModel.addRow(new Object[]{
                        exp.getPaidBy(),
                        exp.getProduct(),
                        exp.getAmount(),
                        exp.getDate()
                });
            }
        });



        //button click logic
        addButton.addActionListener(e -> {

            String name = nameField.getText();
            String product = productField.getText();
            String amountText = amountField.getText();

            double amount = Double.parseDouble(amountText);

            String currentDate = java.time.LocalDate.now().toString();
            Expense expense = new Expense(name, product, amount, currentDate);


            dao.ExpenseDAO.addExpense(expense);

          // DB se fresh load

            expenses.clear();
            expenses.addAll(dao.ExpenseDAO.getAllExpenses());

            tableModel.setRowCount(0); // clear table

            for (Expense e2 : expenses) {
                tableModel.addRow(new Object[]{
                        e2.getPaidBy(),
                        e2.getProduct(),
                        e2.getAmount(),
                        e2.getDate()
                });
            }


            // ✅ DB me insert
            //dao.ExpenseDAO.addExpense(expense);

            System.out.println("Expense Added:");
            System.out.println(name + " | " + product + " | " + amount);

            // clear fields
            nameField.setText("");
            productField.setText("");
            amountField.setText("");
        });

        calculateButton.addActionListener(e -> {

            int numberOfFriends = 3; // abhi fixed
            double total = 0;

            HashMap<String, Double> spendMap = new HashMap<>();

            for (Expense exp : expenses) {
                total += exp.getAmount();
                spendMap.put(
                        exp.getPaidBy(),
                        spendMap.getOrDefault(exp.getPaidBy(), 0.0) + exp.getAmount()
                );
            }

            double perPersonShare = total / numberOfFriends;

            StringBuilder result = new StringBuilder();
            result.append("Total Expense = ").append(total).append("\n");
            result.append("Per Person Share = ").append(String.format("%.2f", perPersonShare)).append("\n\n");
            result.append("Settlement:\n");

            for (String name : spendMap.keySet()) {
                double diff = spendMap.get(name) - perPersonShare;

                if (diff > 0) {
                    result.append(name)
                            .append(" will receive ")
                            .append(String.format("%.2f", diff))
                            .append("\n");
                } else if (diff < 0) {
                    result.append(name)
                            .append(" will pay ")
                            .append(String.format("%.2f", Math.abs(diff)))
                            .append("\n");
                } else {
                    result.append(name).append(" is settled\n");
                }
            }

            JOptionPane.showMessageDialog(frame, result.toString(),
                    "Settlement Result", JOptionPane.INFORMATION_MESSAGE);
        });

        deleteButton.addActionListener(e -> {

            int selectedRow = table.getSelectedRow();

            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(frame, "Please select a row to delete");
                return;
            }

            String paidBy = tableModel.getValueAt(selectedRow, 0).toString();
            String product = tableModel.getValueAt(selectedRow, 1).toString();
            double amount = Double.parseDouble(tableModel.getValueAt(selectedRow, 2).toString());

            // DB se delete
            dao.ExpenseDAO.deleteExpense(paidBy, product, amount);

            // Table se delete
            tableModel.removeRow(selectedRow);

            JOptionPane.showMessageDialog(frame, "Expense deleted successfully!");
        });




        frame.setVisible(true);
    }
}
