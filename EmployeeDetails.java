import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

class Employee{
    private String name;
    private int age;
    private String department;
    private  double Salary;

    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", department='" + department + '\'' +
                ", Salary=" + Salary +
                '}';
    }

    public double getSalary() {
        return Salary;
    }

    public void setSalary(double salary) {
        Salary = salary;
    }

    public Employee(String name, int age, String department,double Salary) {
        this.name = name;
        this.age = age;
        this.department = department;
        this.Salary=Salary;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getDepartment() {
        return department;
    }
}

public class EmployeeDetails {

    public static void main(String[] args) {

        List<Employee> list = List.of(new Employee("Pooja",24,"ENTC",70000),
                new Employee("Anagha",24,"ENTC",67000),
                new Employee("Amruta",34,"IT",34000),
                new Employee("Aishwarya",45,"MECH",56000));

        //===============find employee whose salary greater than 50k================

        List<Employee> SalaryGreaterThan =list.stream().filter(n->n.getSalary()>50000).toList();

        System.out.println(SalaryGreaterThan);

        //============second highest salary=========================

        Employee SecondHighest =list.stream().sorted(Comparator.comparing(Employee::getSalary)
                .reversed()).skip(1).findFirst().get();

        System.out.println(SecondHighest);

        //===========Find highest salary from dept=================

        Map<String, Optional<Employee>> highestindept =list.stream()
        .collect(Collectors.groupingBy(Employee::getDepartment,Collectors.maxBy(Comparator.comparing(Employee::getSalary))));
        System.out.println(highestindept);

        //=========get names of all employee using stream================

        List<String> allNames= list.stream().collect(Collectors.groupingBy(Employee::getName,Collectors.counting()))
                .entrySet().stream().map(Map.Entry::getKey).toList();

        System.out.println(allNames);

        //=====find total number of Employees======================

        Long totalEmployee =list.stream().count();

        System.out.println(totalEmployee);

        //====================find employee whose age is greater than 30==================

        List<Employee> ageGreater =list.stream().filter(n->n.getAge()>30).toList();

        System.out.println(ageGreater);

        //========convert name to uppercase============================

        List<String> uppercaseName =list.stream().map(n->n.getName().toUpperCase()).toList();

        System.out.println(uppercaseName);


        //========sort employees by salary in dscending order========================

        List<Employee>  descendingSalary =list.stream().sorted(Comparator.comparing(Employee::getSalary).reversed()).toList();

        System.out.println(descendingSalary);


        //========sort employees by salary in ascending order========================
        List<Employee>  ascendingSalary =list.stream().sorted(Comparator.comparing(Employee::getSalary)).toList();

        System.out.println(ascendingSalary);

        //===========sort employee by name======================

        List<Employee> sortByName = list.stream().sorted(Comparator.comparing(Employee::getName)).toList();

        System.out.println(sortByName);

        //=============sort by age=========================

        List<Employee> sortByAge = list.stream().sorted(Comparator.comparing(Employee::getAge)).toList();

        System.out.println(sortByAge);

    //==============Find employee with highest salary.==============

        Employee highestsalary = list.stream().max(Comparator.comparing(Employee::getSalary)).get();

        System.out.println(highestsalary);

        //==============Find employee with lowest salary.==============

        Employee lowestsalary = list.stream().min(Comparator.comparing(Employee::getSalary)).get();

        System.out.println(lowestsalary);

        //==================Find youngest employee.=============================
        Employee youngestEMp = list.stream().min(Comparator.comparing(Employee::getAge)).get();

        System.out.println(youngestEMp);

        //==================Find oldest employee.=============================
        Employee oldestEMp = list.stream().max(Comparator.comparing(Employee::getAge)).get();

        System.out.println(oldestEMp);

        //=========Group employees by department==============================

        Map<String,List<Employee>> groupbydept = list.stream().collect(Collectors.groupingBy(Employee::getDepartment ,Collectors.toList()));

        System.out.println(groupbydept);


        //========Count employees in each department.===================

        Map<String ,Long> countInEachDept =list.stream().collect(Collectors.groupingBy(Employee::getDepartment,Collectors.counting()));

        System.out.println(countInEachDept);

        //=============Find average salary per department.================

        Map<String,Double> AverageSalary =list.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,Collectors.averagingDouble(Employee::getSalary)));

        System.out.println(AverageSalary);


    //=========Find highest salary in each department.============

     Map<String, Optional<Employee>> highestindeptsalary = list.stream()
             .collect(Collectors.groupingBy(Employee::getDepartment,Collectors.maxBy(Comparator.comparing(Employee::getSalary))));

        System.out.println(highestindeptsalary);

        //==List employees from IT department.===================

        List<Employee> empinItDept =list.stream().filter(n->n.getDepartment().equals("IT")).toList();

        System.out.println(empinItDept);

        //===Find average salary of all employees.====================

        double AvgSalary =list.stream().collect(Collectors.averagingDouble(Employee::getSalary));

        System.out.println(AvgSalary);

        double avgsalary1 =list.stream().mapToDouble(Employee::getSalary).average().orElse(0);

        System.out.println(avgsalary1);

        //==============Find total salary paid by company.================

        double sumofSalary = list.stream().mapToDouble(Employee::getSalary).sum();

        System.out.println(sumofSalary);

        //=======Find sum of salary department-wise.===================

        Map<String ,Double> sumdeptsalary = list.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,Collectors.summingDouble(Employee::getSalary)));

        System.out.println(sumdeptsalary);

        //===Convert List<Employee> to Map<id, employee>.================

//        Map<String ,Employee> listtomap=list.stream().collect(Collectors.toMap(Employee::getName ,e->e));
//
//        System.out.println(listtomap);

        //==Group employees by age.=========================

        Map<Integer ,List<Employee>> groupbyage =list.stream().collect(Collectors.groupingBy(Employee::getAge));
        System.out.println(groupbyage);

        //============Find duplicate employee names.================

        List<String> dupname = list.stream().collect(Collectors.groupingBy(Employee::getName,Collectors.counting()))
                .entrySet().stream().filter(n->n.getValue()>1).map(Map.Entry::getKey).toList();
        System.out.println(dupname);

        //==============Find employees whose salary is in top 3.===============

        List<Employee> topthree =list.stream()
                .sorted(Comparator.comparing(Employee::getSalary).reversed()).limit(3).toList();
        System.out.println(topthree);

        //====Find employees whose name starts with 'A'.==================

        List<Employee> startswitha =list.stream().filter(n->n.getName().startsWith("A")).toList();

        System.out.println(startswitha);



    }


}