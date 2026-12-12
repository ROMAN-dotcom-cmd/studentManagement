import java.util.ArrayList;
import java.util.Scanner;

public class App {
    

        static ArrayList<student> students=new ArrayList<>();
    
        static Scanner sc = new Scanner(System.in);
        public static void main(String[] args) {


            while(true){
                System.out.println("student mangement ");
                System.out.println("1-Add students");
                System.out.println("2.view student");
                System.out.println("3.searchbyid");
                System.out.println("4.update id");
                 System.out.println("5.delete id");
                System.out.println("6.exit");

                System.out.println("enter choice (1,2,3,4,5)");
                int choice=sc.nextInt();

                switch (choice) {
                    case 1:
                        addStudents();
                        
                        break;
                    case 2:
                        viewStudents();
                        break;
                    case 3:
                        searchStudent();
                        break;

                    case 4:
                        updateStudent();
                        break;

                    case 5:
                        deleteStudent();
                        break;

                    case 6:
                        System.out.println("exiting>>>>");
                        return ;
                
                    default:
                        System.out.println("invalid choice");

                }

            }
        

 
}

static  void addStudents(){
    System.out.println("enter id");
    int id= sc.nextInt();
    sc.nextLine();
    if(id<=0){
        System.out.println("invalid ID");
        return ;
    }
    for(student s:students){
        if(s.id==id){
            System.out.println("id already exists");
            return ;
            
        }
    }

    System.out.println("enter name");
    String name= sc.nextLine();

    System.out.println("enter age");
    int age=sc.nextInt();
    sc.nextLine();
    if(age<=0){
        System.out.println("invalid age");
        return ;
    }

    System.out.println("enter course");
    String course=sc.nextLine();

    student s = new student(id,name, age,course);
    students.add(s);

    System.out.println("student added succesfully");
}

static void viewStudents(){
    if(students.isEmpty()){
        System.out.println("no students found");
        return ;
    }
    for(student s:students){
        System.out.println("\nID"+s.id);
        System.out.println("\nName"+s.name);
        System.out.println("\nAge"+s.age);
        System.out.println("\nCourse"+s.course);
    }
}

static void searchStudent(){
    System.out.println("enter the student id");
    int searchId= sc.nextInt();

    boolean found=false;

    for(student s:students){
        if(s.id==searchId){
        System.out.println("student found");
        System.out.println("\nID"+s.id);
        System.out.println("\nName"+s.name);
        System.out.println("\nAge"+s.age);
        System.out.println("\nCourse"+s.course);
        found=true;
        break;

        }
    }
    if(found==false){
        System.out.println("not found");
    }
}
static void updateStudent(){
    System.out.println("enter id to update");
    int searchid = sc.nextInt();
    sc.nextLine();

    boolean found= false;

    for(student s: students){
        if(s.id==searchid){
            System.out.println("enter new name");
            s.name=sc.nextLine();
            System.out.println("enter age which has to be updated");
            s.age=sc.nextInt();
            sc.nextLine();
            System.out.println("enter the new course name if needed to be updated");
            s.course=sc.nextLine();
            System.out.println("updated succesfully");
            found=true;
            break;
        }
    }
    if(!found){
        System.out.println("id not found");
    }
}

static void deleteStudent(){
    System.out.println("enter the student id to delete");
    int searchid= sc.nextInt();
    sc.nextLine();

    boolean found= false;
    for(int i =0;i<students.size();i++){
        if(students.get(i).id==searchid){
            students.remove(i);
            System.out.println("student deleted succcesfully");
            found= true;
            break;
        }
    }
    if(!found){
        System.out.println("no id found");
    }
}
}
