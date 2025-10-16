
package jdbcstudent;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Scanner;

public class service {
    
     dao obj=new dao();
     model mo=new model();
     Scanner let = new Scanner(System.in);
     Scanner num = new Scanner(System.in);
     public void choose() throws ClassNotFoundException, SQLException
     {
         System.out.println("1.Add a new student");
         System.out.println("2.Viwe all student");
         System.out.println("3.Update marks by ID");
         System.out.println("4.Delete students by Id");
         int op=num.nextInt();
         service ser= new service();
         if(op==1)
         {
            ser.insertstu();
         }
         else if(op==2)
         {
             ser.viweallstudent();
         }
         else if(op==3)
         {
             ser.updatemark();
         }
         else if(op==4)
         {
             ser.deletestudent();
         }
     }
    
    public void insertstu() throws ClassNotFoundException, SQLException
    {
        System.out.print("ENTER STUDENT ID :");
        mo.setId(num.nextInt());
        System.out.print("ENTER STUDENT NAME :");
        mo.setName(let.next());
        System.out.print("ENTER STUDENT AGE :");
        mo.setAge(num.nextInt());
        System.out.print("ENTER STUDENT MARK :");
        mo.setMark(num.nextInt());
        obj.insertsudent(mo);
    }
    public void viweallstudent() throws ClassNotFoundException, SQLException
    {
        ArrayList<model> al = obj.viweallstudent();
        for(model temp : al)
        {
            System.out.println("Student name Id : "+temp.getId());
            System.out.println("Student name Name : "+temp.getName());
            System.out.println("Student name Mark : "+temp.getMark());
            System.out.println("Student name Age : "+temp.getAge());
            System.out.println("--------------------------------------");
            
        }
    }
    public void updatemark() throws ClassNotFoundException, SQLException
    {
        System.out.print("Enter your mark :");
        mo.setMark(num.nextInt());
        System.out.print("Enter yoru id :");
        mo.setId(num.nextInt());
        System.out.println("Mark is updated....");
        obj.updatemark(mo);
    }
    public void deletestudent() throws ClassNotFoundException, SQLException
    {
        System.out.print("Enter Student id :");
        mo.setId(num.nextInt());
        obj.deletestudent(mo);
        System.out.println("This id = "+mo.getId()+" Student was deleted..");
    }
}
