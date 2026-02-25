class Employee {

    private int empId;
    private String name;
    private String doj;


    Employee() {
        this.empId = 101;
        this.name = "Harshitha";
        this.doj = "01-01-2025";
    }

  
    Employee(int empId, String name, String doj) {
        this.empId = empId;
        this.name = name;
        this.doj = doj;
    }


    int getEmpId() {
        return empId;
    }

    String getName() {
        return name;
    }

    String getDoj() {
        return doj;
    }


    void setEmpId(int empId) {
        this.empId = empId;
    }

    void setName(String name) {
        this.name = name;
    }

    void setDoj(String doj) {
        this.doj = doj;
    }
}
     class EmployeeMain{

    public static void main(String[] args) {


        Employee emp1 = new Employee();


        Employee emp2 = new Employee(102, "Sai", "15-02-2024");

        System.out.println("Employee 1:");
        System.out.println(emp1.getEmpId() + " " + emp1.getName() + " " + emp1.getDoj());

        System.out.println("\nEmployee 2:");
        System.out.println(emp2.getEmpId() + " " + emp2.getName() + " " + emp2.getDoj());


        emp1.setEmpId(103);
        emp1.setName("Siri");
        emp1.setDoj("20-03-2023");

        System.out.println("\nAfter using setters:");
        System.out.println(emp1.getEmpId() + " " + emp1.getName() + " " + emp1.getDoj());
    }
 }