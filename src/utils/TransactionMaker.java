package utils;

import connection.Conn;
import interfaces.TransactionAction;
import java.sql.Connection;
import java.sql.SQLException;

public class TransactionMaker {
    public static void executeTransaction(TransactionAction action) throws SQLException {
        Connection conn = Conn.getConn();

        try {
            conn.setAutoCommit(false);
            action.execute();

            conn.commit();
        } catch(SQLException e) {
            try {
                conn.rollback();
            } catch(SQLException rollbackError) {
                e.addSuppressed(rollbackError);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            conn.setAutoCommit(true);
        }
    }
}
