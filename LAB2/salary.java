package LAB2;

public class salary {
    public static void main(String[] args) {

        double grossSalary = 250000.00;

        final double TAX_RATE = 0.10;

        double deduction = grossSalary * TAX_RATE;

        double netSalary = grossSalary - deduction;

        System.out.println("Gross Salary: " + grossSalary);
        System.out.println("Deduction: " + deduction);

        System.out.println("Net Salary: " +
            String.format("%.2f", netSalary));
    }
}
