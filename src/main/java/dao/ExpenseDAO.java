package dao;

import db.DBConnection;
import model.Expense;
import java.sql.ResultSet;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.ArrayList;

public class ExpenseDAO {


    public static void addExpense(Expense e) {
        String sql = "INSERT INTO expenses(paid_by, product, amount, expense_date) VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, e.getPaidBy());
            ps.setString(2, e.getProduct());
            ps.setDouble(3, e.getAmount());
            ps.setString(4, e.getDate());

            ps.executeUpdate();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public static void deleteExpense(String paidBy, String product, double amount) {
        String sql = "DELETE FROM expenses WHERE paid_by = ? AND product = ? AND amount = ? LIMIT 1";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, paidBy);
            ps.setString(2, product);
            ps.setDouble(3, amount);

            int rows = ps.executeUpdate();
            System.out.println("Rows deleted: " + rows);

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }



    public static ArrayList<Expense> getAllExpenses() {
        ArrayList<Expense> list = new ArrayList<>();
        String sql = "SELECT paid_by, product, amount, expense_date FROM expenses";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             java.sql.ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                String paidBy = rs.getString("paid_by");
                String product = rs.getString("product");
                double amount = rs.getDouble("amount");
                String date = rs.getString("expense_date");
                list.add(new Expense(paidBy, product, amount, date));
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }

        return list;
    }

    public static ArrayList<Expense> getExpensesByDate(String fromDate, String toDate) {
        ArrayList<Expense> list = new ArrayList<>();

        String sql = "SELECT paid_by, product, amount, expense_date " +
                "FROM expenses WHERE expense_date BETWEEN ? AND ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, fromDate);
            ps.setString(2, toDate);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new Expense(
                        rs.getString("paid_by"),
                        rs.getString("product"),
                        rs.getDouble("amount"),
                        rs.getString("expense_date")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }



}
