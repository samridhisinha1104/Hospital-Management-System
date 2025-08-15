public class Patient {
    private static int idCounter = 1; // Keep track on the unique id of patients
    private int id;
    private String name;
    private int age;
    private String gender;

    public Patient(String name, int age, String gender) {
        this.id = idCounter++; //Referencing the Current Object
        this.name = name;
        this.age = age;
        this.gender = gender;
    }

    public int getId() { //it is a method name which is used to retrieve private field value
        return id;
    }

    @Override //overrides is a  method to provide a more meaningful string representation of an object
    public String toString() { //Java method for representing an object's data as a string.
        return "Patient ID: " + id + ", Name: " + name + ", Age: " + age + ", Gender: " + gender;
    }
}

//we have used encapsulation which provides security to the most important component of object.





















































































