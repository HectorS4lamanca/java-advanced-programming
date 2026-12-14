package payroll;

//Class Structure: Use constructors, getter methods, and setter methods for the Salesman class. 

public class SalesmanInfo {
    private String staffId, name, ic, bank, month;
    private int year, numCars;
    private double totalSales;

    public SalesmanInfo(String staffId, String name, String ic, String bank, String month, int year, double totalSales, int numCars) {
        this.staffId = staffId;
        this.name = name;
        this.ic = ic;
        this.bank = bank;
        this.month = month;
        this.year = year;
        this.totalSales = totalSales;
        this.numCars = numCars;
    }

    //getter
    public String getStaffId() { return staffId; }
    public String getName() { return name; }
    public String getIc() { return ic; }
    public String getBank() { return bank; }
    public String getMonth() { return month; }
    public int getYear() { return year; }
    public double getTotalSales() { return totalSales; }
    public int getNumCars() { return numCars; }

    //setter
    public void setStaffId(String staffId) { this.staffId = staffId; }
    public void setName(String name) { this.name = name; }
    public void setIc(String ic) { this.ic = ic; }
    public void setBank(String bank) { this.bank = bank; }
    public void setMonth(String month) { this.month = month; }
    public void setYear(int year) { this.year = year; }
    public void setTotalSales(double totalSales) { this.totalSales = totalSales; }
    public void setNumCars(int numCars) { this.numCars = numCars; }
}
