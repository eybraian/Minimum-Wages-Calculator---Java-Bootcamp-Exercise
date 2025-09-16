import java.util.Scanner;

public class Minimum_Wage_Salary {
    public static void main(String[] args) {
        Scanner obj_minimum_wage = new Scanner (System.in);
        Scanner obj_employee_salary = new Scanner (System.in);

        System.out.println("Insert the current minimum wage salary: ");
        Float min_wage = obj_minimum_wage.nextFloat();

        System.out.println("Insert the employee salary: ");
        Float employee_salary = obj_employee_salary.nextFloat();

        Float calculum = employee_salary/min_wage;
        String formatted_calculum = String.format("%.1f", calculum);

        System.out.println("The employee currently receives "+ formatted_calculum +" minimum wages!");
    }
}