public class ExpenseItem {
    public String id;
    public String name;      // ten khoan chi hoac thu
    public double money;     // so tien
    public String type;      // "chi" hoac "thu"
    public String date;      // ngay ghi nhan

    public ExpenseItem() {}

    public ExpenseItem(String id, String name, double money, String type, String date) {
        this.id = id;
        this.name = name;
        this.money = money;
        this.type = type;
        this.date = date;
    }

    public void showInfo() {
        System.out.println(date + " | " + name + " | " + type + ": " + money);
    }
}
