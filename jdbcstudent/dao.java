package jdbcstudent;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class dao 
{
    public Connection connect() throws ClassNotFoundException, SQLException
    {
        Class.forName("org.postgresql.Driver");
        return DriverManager.getConnection("jdbc:postgresql://localhost:5432/student","postgres","2024");   
    }
    public void insertsudent(model mo) throws ClassNotFoundException, SQLException
    {
        Connection con =connect();
        PreparedStatement pstm = con.prepareStatement("insert into students values(?,?,?,?)");
        pstm.setInt(1,mo.getId());
        pstm.setString(2,mo.getName());
        pstm.setInt(3,mo.getAge());
        pstm.setInt(4,mo.getMark());
        pstm.executeUpdate();
        con.close();
        pstm.close();
    }
    
    public ArrayList viweallstudent() throws ClassNotFoundException, SQLException
    {
        Connection con=connect();
        
        PreparedStatement pstm = con.prepareStatement("Select * from students");
        ResultSet rs = pstm.executeQuery();
        
        ArrayList al=new ArrayList();
        while(rs.next())
        {
            model mo = new model();
            mo.setId(rs.getInt(1));
            mo.setName(rs.getString(2));
            mo.setAge(rs.getInt(3));
            mo.setMark(rs.getInt(4));
            al.add(mo);
        }
        return al;
    }
    public void updatemark(model mo) throws ClassNotFoundException, SQLException
    {
        Connection con =connect();                   
        PreparedStatement pstm=con.prepareStatement("update students set marks = ? where id =?");
        pstm.setInt(1, mo.getMark());
        pstm.setInt(2, mo.getId());
        pstm.executeUpdate();
    }
    public void deletestudent(model mo) throws ClassNotFoundException, SQLException
    {
        Connection con  =  connect();
        PreparedStatement pstm = con.prepareStatement(" delete from students where id = ?");
        pstm.setInt(1,mo.getId());
        pstm.executeUpdate();
    }
}
