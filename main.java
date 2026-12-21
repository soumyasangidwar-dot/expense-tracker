import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Scanner;
class main{
    public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

    expenseservice s=new expenseservice();
    int choice;
     
do{
     System.out.println("\n ===== EXPENSE TRACKER =====");
            System.out.println("1. Add Expense");
            System.out.println("2. Display Expenses");
            System.out.println("9. Exit");
            System.out.println("10.deletion");
            System.out.println("5.updation");
            System.out.println("Enter your choice:"); 

              choice = sc.nextInt();
               sc.nextLine();

         switch (choice) {

        case 1:
             System.out.println("Enter Expense ID:");
    int id = sc.nextInt();
    sc.nextLine();

    System.out.println("Enter Expense Name:");
    String name = sc.nextLine();

    System.out.println("Enter Account:");
    String account = sc.nextLine();

    System.out.println("Enter Category:");
    String category = sc.nextLine();

    System.out.println("Enter Date:");
    String date = sc.nextLine();

    System.out.println("Enter Amount:");
   int amount = sc.nextInt();

    expense e = new expense(id, name, account, category, date, amount);


   s.addexp(e);


            break;

        case 2:
            
            s.disexp();
            
            break;

        case 3:
            System.out.println("Exiting...");
            break;

        case 4:
           System.out.println("Enter Expense ID:");
             id = sc.nextInt();
             s.deleteExp(id);
              break;
        case 5:
            System.out.println("enter  id");
             id = sc.nextInt();
             System.out.println("enter amount ");
            amount = sc.nextInt();
            s.updateExp(id, amount);
             break;
        case 6:
            System.out.println("enter category to search:");
            category=sc.nextLine();
            
             ArrayList<expense>exp= s.searchByCategory(category);
             for (expense num : exp) {
          System.out.println(num.getCategory());
          System.out.println(num.getAccount());
          System.out.println(num.getAmount());
          System.out.println(num.getDate());
          System.out.println(num.getId());
          System.out.println();
          System.out.println();
             }
        break;

            

        default:
            System.out.println("Invalid choice!");
             

    }
}while(choice!=9);

} 



    }
