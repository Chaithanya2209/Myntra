import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DataService {

    public void saveDetails(String name,int age,String type) throws SQLException {

        String sql= "INSERT INTO animal_details(name,age,species_type) VALUES(?,?,?)";

        try(Connection connection = DBConfig.getConnection();
            PreparedStatement preparedStatement=connection.prepareStatement(sql)){

            preparedStatement.setString(1,name);
            preparedStatement.setInt(2,age);
            preparedStatement.setString(3,type);

           int rows = preparedStatement.executeUpdate();
           if(rows>0){
               System.out.println("Data Saved Successfully");
           }

        }
        catch (SQLException e){
            e.printStackTrace();
            System.out.println("Data Save Failed");
        }

    }

    public void getData() throws SQLException {
        String sql= "SELECT * FROM animal_details";

        try(Connection connection = DBConfig.getConnection();
        PreparedStatement preparedStatement = connection.prepareStatement(sql)){
            ResultSet resultSet = preparedStatement.executeQuery();
            while(resultSet.next()){
                String name = resultSet.getString("name");
                int age = resultSet.getInt("age");
                String type = resultSet.getString("species_type");
//                DataService dataService = new DataService();
//                dataService.saveDetails(name,age,type);
                System.out.println("Name : "+name+" Age : "+age+" Type : "+type);
            }
        }
        catch (SQLException e){
            e.printStackTrace();
            System.out.println("Data Save Failed");
        }

    }
}
