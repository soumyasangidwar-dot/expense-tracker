class expense {
 private int id;
private String name;
private String account;
private String category;
private String date;
private int amount;

public expense(int id, String name, String account,String category, String date, int amount) {

        this.id = id;
        this.name = name;
        this.account = account;
        this.category = category;
        this.date = date;
        this.amount = amount;
    }



public int getAmount() {
    return amount;
}



     public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getAccount() {
        return account;
    }

    public String getCategory() {
        return category;
    }

    public String getDate() {
        return date;
    }








}

