import managers.*;
import repositories.*;

import java.io.IOException;
import java.sql.SQLException;

public class Main {
     public static void main(String[] args) throws SQLException {
         try {
             APICommunication api = new APICommunication();
             api.iniciar();

         } catch (IOException e) {
             System.out.println("Erro ao iniciar a API: " + e.getMessage());
         }
     }
}