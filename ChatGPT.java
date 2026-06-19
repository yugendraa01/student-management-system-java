import java.util.Scanner;
import java.util.HashSet;
import java.util.HashMap;

class StudentManager{
    HashMap<Integer, Student> map = new HashMap<>();

    Scanner sc2 = new Scanner(System.in);
    void addStudent(){
        System.out.print("Enter student Id : ");
        int id = sc2.nextInt();
        if(map.containsKey(id)){
            System.out.println("Duplicate Id's are not allowed !!!");
            return;
        }
        System.out.print("Enter Student Name : ");
        String name = sc2.next();
        System.out.print("Enter Student Marsk : ");
        int marks = sc2.nextInt();
        Student s = new Student(id, name, marks);
        map.put(id, s);
    }
    void removeStudent(){
        System.out.print("Enter Student ID : ");
        int id = sc2.nextInt();
        if(map.containsKey(id)){
            map.remove(id);
        }else{
            System.out.println("Invalid Id");
        }
    }
    void updateMarks(){
        System.out.println("Enter studnet Id : ");
        int id = sc2.nextInt();
        if(map.containsKey(id)){
            System.out.println("Enter marks : ");
            int marks = sc2.nextInt();
            map.get(id).setMarks(marks);
            return;
        }
        System.out.println("Inalid Id");
    }
    void displayStudents(){
        for(var s: map.entrySet()){
            s.getValue().displayInfo();
        }
    }
    void searchStudent(int id){
        Student s = map.get(id);
        if(s != null){
            s.displayInfo();
            return;
        }
        System.out.println("Invalid Id");
    }
}

class Student{
    private int id;
    private String name;
    private int marks;
    Student(int id, String name, int marks){
        this.id = id;
        this.name = name;
        this.marks = marks;
    }
    int getId(){
        return id;
    }
    void setMarks(int marks){
        if(marks >= 0 && marks <= 100){
            this.marks = marks;
            return;
        }
        System.out.println("Invalid marks");
    }
    int getMarks(){
        return marks;
    }
    String getName(){
        return name;
    }
    void displayInfo(){
        System.out.println("Id " + id + " | Name " + name + " | Marks " + marks);
    }
}
public class ChatGPT{
    public static void main(String[] args){
        StudentManager sm = new StudentManager();
        Scanner sc = new Scanner(System.in);
        while(true){
            System.out.println("-----Enter Your Choice-----");
            System.out.println("1. Add Student");
            System.out.println("2. Display Student");
            System.out.println("3. Update Marks ");
            System.out.println("4. Remove Student ");
            System.out.println("5. Exit");
            int choice = sc.nextInt();
            switch(choice){
                case 1:
                    sm.addStudent();
                    break;
                case 2:
                    sm.displayStudents();
                    break;
                case 3:
                    sm.updateMarks();
                    break;
                case 4:
                    sm.removeStudent();
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Invalid Choice !!!");
            }
        }
    }
}