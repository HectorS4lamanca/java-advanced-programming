package payroll;

public class CalculatePayroll {
    
    //Basic Salary = RM 1800 OK
    private static final double BASIC_SALARY = 1800;

    //Car Body Commission 1% of the total price from the sales of cars OK
    public static double getBodyCommission(double totalSales) {
        return 0.01 * totalSales;
    }

    //incentive commission OK
    public static double getIncentiveCommission(int carsSold) {
        if (carsSold >= 2 && carsSold <= 4) return 100 * carsSold;
        if (carsSold >= 5 && carsSold <= 9) return 200 * carsSold;
        if (carsSold >= 10 && carsSold <= 14) return 300 * carsSold;
        if (carsSold > 14) return 400 * carsSold;
        return 0;
    }

    //gross salary (sum of basic salary, car body commission, and incentive commission) OK
    public static double getGross(double body, double incentive) {
        return BASIC_SALARY + body + incentive;
    }

    //income tax calculation OK
    public static double getTax(double gross) {

        double[][] brackets = {
            {0, 416.67, 0.00},
            {416.68, 1666.67, 0.01},
            {1666.68, 2916.67, 0.03},
            {2916.68, 4166.67, 0.08},
            {4166.68, 5833.33, 0.13},
            {5833.34, 8333.33, 0.21},
            {8333.34, 20833.33, 0.24},
            {20833.34, 33333.33, 0.245},
            {33333.34, 50000.00, 0.25},
            {50000.01, 83333.33, 0.26},
            {83333.34, 166666.67, 0.28},
            {166666.68, Double.MAX_VALUE, 0.30}
        };

        for (double[] bracket : brackets) {
            double lower = bracket[0];
            double upper = bracket[1];
            double rate = bracket[2];

            if (gross >= lower && gross <= upper) {
                return gross * rate;
            }
        }

        return 0;
    }


    //Employees Provident Fund (EPF) / KWSP Rate OK
    public static double getEPF(double gross) {
        return 0.11 * gross;
    }

    //Net salary (gross salary minus EPF and monthly income tax) OK
    public static double getNet(double gross, double tax, double epf) {
        return gross - tax - epf;
    }
}
