import java.util.ArrayList;
import java.sql.*;

class expenseservice{
    private ArrayList<expense> exp = new ArrayList<>();

        public void addexp(expense e) {//adding a new expense in

        String sql = "INSERT INTO expenses " +
                     "(id, name, account, category, date, amount) " +
                     "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, e.getId());
            ps.setString(2, e.getName());
            ps.setString(3, e.getAccount());
            ps.setString(4, e.getCategory());
            ps.setDate(5, Date.valueOf(e.getDate()));
            ps.setInt(6, e.getAmount());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Expense added successfully!");
            }

        } catch (SQLException ex) {
            System.out.println("Unable to add expense.");
            ex.printStackTrace();
        }
    }
    






     public ArrayList<expense> getAllExpenses() {

        ArrayList<expense> list = new ArrayList<>();

        String sql = "SELECT * FROM expenses";

        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                expense e = new expense(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("account"),
                    rs.getString("category"),
                    rs.getDate("date").toString(),
                    rs.getInt("amount")
                );

                list.add(e);
            }

        } catch (SQLException ex) {
            System.out.println("Unable to retrieve expenses.");
            ex.printStackTrace();
        }

        return list;
    }




    public void disexp() {

        ArrayList<expense> list = getAllExpenses();

        if (list.isEmpty()) {
            System.out.println("No expenses found.");
            return;
        }

        for (expense e : list) {

            System.out.println("\nID: " + e.getId());
            System.out.println("Name: " + e.getName());
            System.out.println("Account: " + e.getAccount());
            System.out.println("Category: " + e.getCategory());
            System.out.println("Date: " + e.getDate());
            System.out.println("Amount: " + e.getAmount());

            System.out.println("-------------------------");
        }
    }






public void deleteExp(int id) {

        String sql = "DELETE FROM expenses WHERE id = ?";

        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Expense deleted successfully!");
            } else {
                System.out.println("Expense ID not found.");
            }

        } catch (SQLException ex) {
            System.out.println("Unable to delete expense.");
            ex.printStackTrace();
        }
    }




  public void updateExp(int id, int newAmount) {

        String sql = "UPDATE expenses SET amount = ? WHERE id = ?";

        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, newAmount);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();
             

            if (rows > 0) {
                System.out.println("Expense updated successfully!");
            } else {
                System.out.println("Expense ID not found.");
            }

        } catch (SQLException ex) {
            System.out.println("Unable to update expense.");
            ex.printStackTrace();
        }
    }





   public ArrayList<expense> searchByCategory(String category) {

        ArrayList<expense> list = new ArrayList<>();

        String sql = "SELECT * FROM expenses WHERE category = ?";

        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, category);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    expense e = new expense(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("account"),
                        rs.getString("category"),
                        rs.getDate("date").toString(),
                        rs.getInt("amount")
                    );

                    list.add(e);
                }
            }

        } catch (SQLException ex) {
            System.out.println("Unable to search expenses.");
            ex.printStackTrace();
        }

        return list;
    }


}