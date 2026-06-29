import java.sql.Connection;
import java.sql.SQLException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main{
   public  static void main(String[] args) throws SQLException {
        try{
            Connection connection= DBConfig.getConnection();
            if(connection!=null){
                System.out.println("Connected to the database");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        DataService dataService = new DataService();

//        dataService.saveDetails("Leo",5,"Lion");
//       dataService.saveDetails("Chaithanya",22,"Human");
       dataService.getData();

   }
}
