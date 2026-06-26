package day9;

public class EmployeeWageComputation {

    // Method to compute employee wage for a company
    public static int computeEmpWage(String company,int empRatePerHour,	int maxWorkingDays,int maxWorkingHours) {
    	int totalEmpHours = 0;
        int totalWorkingDays = 0;
        System.out.println("\nCalculating Wage for " + company);
        while (totalEmpHours <= maxWorkingHours &&
               totalWorkingDays < maxWorkingDays) {
            totalWorkingDays++;
            int empCheck = (int) (Math.random() * 3);
            int empHours = 0;
            switch (empCheck) {
                case 1: // Full Time
                    empHours = 8;
                    break;
                case 2: // Part Time
                    empHours = 4;
                    break;
                default: // Absent
                    empHours = 0;
            }
            totalEmpHours += empHours;
            int dailyWage = empHours * empRatePerHour;
            System.out.println("Day " + totalWorkingDays +" | Hours = " + empHours +" | Daily Wage = " + dailyWage);
        }
        int totalWage = totalEmpHours * empRatePerHour;
        System.out.println("----------------------------------");
        System.out.println("Company        : " + company);
        System.out.println("Total Days     : " + totalWorkingDays);
        System.out.println("Total Hours    : " + totalEmpHours);
        System.out.println("Total Wage     : " + totalWage);
        System.out.println("----------------------------------");
        return totalWage;
    }

    public static void main(String[] args) {

        System.out.println("Welcome to Employee Wage Computation Program");

        // UC9 - Multiple Companies

        computeEmpWage("TCS",20,20, 100 );
        computeEmpWage("Infosys",25,22,120);
        computeEmpWage("Wipro",30,25,150);
    }
}