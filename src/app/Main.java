package app;

import entities.Employee;
import services.PensionService;
import services.SalaryService;
import services.TaxService;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        Employee employee1 = new Employee(10000000.0, "Judson Paiva");

        TaxService taxService = new TaxService();
        System.out.println("TaxService =  " +taxService.tax(4000));

        PensionService pensionService = new PensionService();
        System.out.println("PensionService = " +pensionService.discount(4000));

        SalaryService salaryService = new SalaryService(taxService, pensionService);
        System.out.println("netSalary =  " +salaryService.netSalary(employee1));

        sc.close();

    }
}