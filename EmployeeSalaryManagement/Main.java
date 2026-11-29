package EmployeeSalaryManagement;

class Main{
    public static void main(String[] args){

        EmployeeDAO dao=new EmployeeDAO();

        System.out.println("Employee Details");
        dao.searchEmployee(301);

        dao.updateSalary(301,600000);

        System.out.println("After Salary Update");
        dao.searchEmployee(301);

        dao.updateSalary(301,600000,10);

        System.out.println("After Percentage Increment");
        dao.searchEmployee(301);
    }
}