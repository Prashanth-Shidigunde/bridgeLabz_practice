package day10;

import java.util.ArrayList;


interface IWageBuilderUC14 {

    void addCompany(String companyName,
                    int wagePerHour,
                    int workingDays,
                    int maxHours);

    void computeWages();

    int getTotalWage(String companyName);
}
class CompanyWageInfoUC14 {

    String companyName;
    int wagePerHour;
    int workingDays;
    int maxHours;
    int totalWage;

    ArrayList<Integer> dailyWages;

    public CompanyWageInfoUC14(String companyName,
                               int wagePerHour,
                               int workingDays,
                               int maxHours) {

        this.companyName = companyName;
        this.wagePerHour = wagePerHour;
        this.workingDays = workingDays;
        this.maxHours = maxHours;

        dailyWages = new ArrayList<>();
    }

    public void setTotalWage(int totalWage) {
        this.totalWage = totalWage;
    }

    @Override
    public String toString() {

        return "\nCompany : " + companyName +
                "\nDaily Wages : " + dailyWages +
                "\nTotal Wage : " + totalWage;
    }
}

class MultiCompanyWageBuilderUC14
        implements IWageBuilderUC14 {

    private ArrayList<CompanyWageInfoUC14> companyList;

    public MultiCompanyWageBuilderUC14() {
        companyList = new ArrayList<>();
    }

    @Override
    public void addCompany(String companyName,
                           int wagePerHour,
                           int workingDays,
                           int maxHours) {

        companyList.add(
                new CompanyWageInfoUC14(
                        companyName,
                        wagePerHour,
                        workingDays,
                        maxHours));
    }

    private int computeCompanyWage(
            CompanyWageInfoUC14 company) {

        int totalHours = 0;
        int totalDays = 0;

        while (totalHours < company.maxHours
                && totalDays < company.workingDays) {

            totalDays++;

            int empCheck =
                    (int) (Math.random() * 3);

            int empHours;

            switch (empCheck) {

                case 1:
                    empHours = 4;
                    break;

                case 2:
                    empHours = 8;
                    break;

                default:
                    empHours = 0;
            }

            totalHours += empHours;

            int dailyWage =
                    empHours * company.wagePerHour;

            company.dailyWages.add(dailyWage);
        }

        return totalHours * company.wagePerHour;
    }

    @Override
    public void computeWages() {

        for (CompanyWageInfoUC14 company
                : companyList) {

            int totalWage =
                    computeCompanyWage(company);

            company.setTotalWage(totalWage);

            System.out.println(company);
        }
    }

    @Override
    public int getTotalWage(String companyName) {

        for (CompanyWageInfoUC14 company
                : companyList) {

            if (company.companyName
                    .equalsIgnoreCase(companyName)) {

                return company.totalWage;
            }
        }

        return -1;
    }
}

public class EmployeeWageRunnerUC14 {

    public static void main(String[] args) {

        IWageBuilderUC14 wageBuilder =
                new MultiCompanyWageBuilderUC14();

        wageBuilder.addCompany(
                "TCS", 20, 20, 100);

        wageBuilder.addCompany(
                "Infosys", 25, 22, 120);

        wageBuilder.addCompany(
                "Wipro", 30, 25, 150);

        wageBuilder.computeWages();

        System.out.println(
                "\nTCS Total Wage = "
                        + wageBuilder.getTotalWage("TCS"));

        System.out.println(
                "Infosys Total Wage = "
                        + wageBuilder.getTotalWage("Infosys"));

        System.out.println(
                "Wipro Total Wage = "
                        + wageBuilder.getTotalWage("Wipro"));
    }
}