//CREATE PERSON CLASS WITH NAME AND AGE. USE CONSTRUCTOR PARAMETERS WITH SAME NAMES AS FIELDS AND INITIALIZE THEM USING THIS.

public class Exercise7 {
    public static void main(String[] args) {
        person obj = new person("Aaryan", 19);
        obj.display();
    }
}

class person {
    String name;
    int age;

    person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("Name of the person is: " + name + "\nAge of the person is: " + age);
    }
}