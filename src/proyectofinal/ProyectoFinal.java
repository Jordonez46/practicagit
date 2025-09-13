package proyectofinal;
import Conexion.CreateConection;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Connection;
import java.sql.PreparedStatement;
public class ProyectoFinal {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws SQLException {
        // TODO code application logic here
        
        CreateConection connPos = new CreateConection();
        Connection con = connPos.getConection();
        try {
            Statement smt = con.createStatement();
            String qry = "insert into public.cliente (nombre, apellido, limite_credito) values ('Pedro', 'Pedrito', '1000')";
            int filasInsertadas = smt.executeUpdate(qry);
            System.out.println("Total de registros insertados" + filasInsertadas);
            smt.close();
        } catch (SQLException e) {
            e.getMessage();
        }
    }
}
