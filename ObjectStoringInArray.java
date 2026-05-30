class Employee{
    int id;
    String name;        //member variables
    Double salary;
    Employee(int id,String name,Double salary){
        this.id=id;
        this.name=name;             //local variables
        this.salary=salary;
    }
    public String toString(){
        return this.id+" "+this.name+" "+this.salary;
    }
}
class ObjectStoringInArray{
    public static void main(String[] args) {
        Employee e1 = new Employee(101, "Anil", 200.89);
        Employee e2 = new Employee(102, "Bhanu", 120.52);
        Employee e3 = new Employee(103, "Suresh", 56.15);
        Employee[] e = new Employee[3];
        e[0]=e1;
        e[1]=e2;
        e[2]=e3;
        //without overriding ToString Method
        for(int i=0;i<e.length;i++){
            System.out.println(e[i]);
            System.out.println(e[i].id+" "+e[i].name+" "+e[i].salary);
        }
        System.out.println();
        //with overriden string method
        for(int i=0;i<e.length;i++){
            System.out.println(e[i]);
        }
    }
}