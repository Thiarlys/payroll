package aplication;

import entities.Employee;
import entities.OutsourcedEmployee;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        List<Employee> emp = new ArrayList<>();

        System.out.println("Enter the number of employees: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.println("Enter emplooyee #" + i + " data:");
            System.out.println("Outsourced? (y/n)");
            char ch = sc.next().charAt(0);
            System.out.println("Name: ");
            sc.nextLine();
            String name = sc.nextLine();
            System.out.println("Hours: ");
            int hours = sc.nextInt();
            System.out.println("Value per hour: ");
            double valuePerHour = sc.nextDouble();
            if (ch == 'y') {
                System.out.println("Additional charge: ");
                double additionalCharge = sc.nextDouble();
                emp.add(new OutsourcedEmployee(name,hours,valuePerHour,additionalCharge));
            }else {
                emp.add(new Employee(name,hours,valuePerHour));
            }
        }

        System.out.println();
        System.out.println("PAYMENTS");
        for (Employee e : emp) {
            System.out.println(e);
        }
        sc.close();
    }
}
