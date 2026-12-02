package records;

record Employee(String name, int idNum){}

public class RecordDemo {
    public static void main(String[] args) {
        Employee[] list = new Employee[4];

        list[0] = new Employee("Dave", 0);
        list[1] = new Employee("Kim", 1);
        list[2] = new Employee("Jr", 2);
        list[3] = new Employee("Chief", 3);

        for(Employee e: list){
            System.out.printf("The employee named %s has id: %d\n", e.name(), e.idNum());
        }
    }
}
