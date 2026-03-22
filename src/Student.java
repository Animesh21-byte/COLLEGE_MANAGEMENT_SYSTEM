import java.sql.*;
import java.util.Scanner;

public class Student {
    public static void start() {
        Scanner scan = new Scanner(System.in);
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println(e.getMessage());
        }
        try {
            Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/myDB", "root", "Ani21");
            Statement statement = connection.createStatement();

            String loop = "y";
            while(loop.equalsIgnoreCase("y")){
                System.out.println("To insert new student details Press->1");
                System.out.println("To view all student details  Press->2");
                System.out.println("To update a student details Press->3");
                System.out.print("To delete student details Press->4    :");
                int ch = scan.nextInt();
                switch(ch){
                    case 1:
                        System.out.print("Enter student's Id    :");
                        int id = scan.nextInt();
                        scan.nextLine();
                        System.out.print("Enter student's Name    :");
                        String name = scan.nextLine();
                        System.out.print("Enter student's Course    :");
                        String course = scan.nextLine();
                        statement.execute(String.format("insert into student(id,name,course) values(%d,'%s','%s')",id,name,course));
                        System.out.println("Student details Inserted Successfully");
                        break;
                    case 2:
                        statement.execute("select * from student");
                        ResultSet resultSet = statement.getResultSet();
                        while(resultSet.next()){
                            System.out.println(resultSet.getInt(1) + " " + resultSet.getString(2) + " " + resultSet.getString(3));
                        }
                        break;
                    case 3:
                        System.out.print("Enter student ID to be Updated  :");
                        id = scan.nextInt();
                        System.out.print("To edit Name Press->1\nTo edit Course Press->2  :");
                        int option = scan.nextInt();
                        scan.nextLine();
                        if(option == 1){
                            System.out.print("Enter Name of student   :");
                            name = scan.nextLine();
                            statement.execute(String.format("Update student set name = '%s' where id = %d",name,id));
                            System.out.println("Student name updated successfully");
                        }else if(option == 2){
                            System.out.print("Enter Course of student   :");
                            course = scan.nextLine();
                            statement.execute(String.format("Update student set course = '%s' where id = %d",course,id));
                            System.out.println("Student Course updated successfully");
                        }else{
                            System.out.println("Invalid Input");
                        }
                        break;
                    case 4:
                        System.out.print("Enter student ID to be Deleted  :");
                        id = scan.nextInt();
                        statement.execute(String.format("Delete from student where id = %d",id));
                        System.out.printf("Details of student with id = %d deleted Successfully...\n",id);
                        break;
                    default:
                        System.out.println("Invalid Input");        
                    }
                    System.out.print("Do you want to continue(y/n)   :");
                    loop = scan.next();
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}