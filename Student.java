class Student{
    String name;
    int age;
    void display(){
        System.out.print(name);
        System.out.print(age);
    }
    Student(String name, int age){
        System.out.print(name);
        System.out.print(age);
    }

    public static void main(String[] args){
        Student s = new Student("Aman",20);
        s.name="Aman";
        s.age=20;
        s.display();
    }
}
