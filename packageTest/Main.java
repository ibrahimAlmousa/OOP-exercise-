package packageTest;

public class Main {
    public static void main(String[] args){

        Account a1 = new Account("A11200" , "ibrahim " , 1500);
        Account a2 = new Account("A11201", "ali",2000) ;
        Account a3 = new Account("A11202" , "ahmed", 1000);

        a1.transferTo(a2, 50);

        System.out.println(a1.toString());
        System.out.println(a2.toString());


        Employee emp1 = new Employee("E001", "Ibrahim", 5000);
        Employee emp2 = new Employee("E002", "khalid", 10000);
        Employee emp3 = new Employee("E003", "fahd ", 3600);


        System.out.println(emp1.getName()); // Ibrahim
        System.out.println("Monthly Salary: " + emp1.getSalary()); // 5000
        System.out.println("Annual Salary: " + emp1.getAnnualSalary()); // 60000

        emp1.raisedSalary(10);
        System.out.println("After raise: " + emp1.getSalary());

        System.out.println(emp1.toString());
    }
}
