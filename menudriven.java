
import java.sql.*;
import java.util.*;
public class menudriven {

	public static void main(String[] args) {
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:XE","System","Sonaa@1021");
			System.out.println("connected");
			Statement st=con.createStatement();
			String query="Create table Student4 (id4 number primary key,name4 varchar(20))";
			st.executeUpdate(query);
			System.out.println("table created");
			
			Scanner sc= new Scanner(System.in);
			int n;
			do {
				System.out.println("enter choice:");
				 n= sc.nextInt();
				 sc.nextLine();
				switch(n){
	        	case 1:
	      
	        		System.out.println("enter name to be insered");
	        		String n1=sc.nextLine();
	        		
	        		System.out.println("enter id to be insered");
	        		int i1=sc.nextInt();
	        		String query1="INSERT INTO Student4 (id, name) VALUES (?,?)";
	        		PreparedStatement pst=con.prepareStatement(query1);
	        		
	        		pst.setInt(1, i1);
	        		pst.setString(2, n1);
	        		pst.executeUpdate();
	        		System.out.println("data inserted");
	        		break;
	        	case 2:
	        		System.out.println("enter name to be updated");
	        		String n2=sc.nextLine();
	        		String query2="UPDATE  Student4 set name= ? where id=?";
	        		PreparedStatement pst1=con.prepareStatement(query2);
	        		pst1.setString(1, n2);
	        		pst1.setInt(2, 40);
	        		pst1.executeUpdate();
	        		System.out.println("data updated");
	        		break;
	        	case 3:
	        		System.out.println("enter id to be deleted");
	        		int i3=sc.nextInt();
	        		String query3="DELETE  from Student4  where id =?";
	        		PreparedStatement pst3=con.prepareStatement(query3);
	        		pst3.setInt(1, i3);
	        		pst3.executeUpdate();
	        		System.out.println("data deleted");
	        		break;
	        		
	        	case 4:
	        		String query4="SELECT * FROM Student4";
	        		PreparedStatement pst4=con.prepareStatement(query4);
	        		ResultSet rs= pst4.executeQuery(query4);
	        		while(rs.next()) {
	        			System.out.println( rs.getInt(1)+" "+rs.getString(2));
	        		}
	        		break;
	        	case 5:
	        		System.out.println("exit");
	        		break;
	        	default:
	        		System.out.println("do nothing invalid choice");
	        	
	        };
			}while(n!=5);
			con.close();
		}catch(Exception e){
			e.printStackTrace();
			
		}
	}

}