package jdbcstudent;

import java.sql.SQLException;

public class controller
{
    public void controller() throws ClassNotFoundException, SQLException
    {
        service obj=new service();
        obj.choose();
    }
}
