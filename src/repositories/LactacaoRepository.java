package repositories;

import connection.Conn;
import entities.Lactacao;

import java.sql.*;
import java.time.LocalDate;

public class LactacaoRepository {
    public Lactacao findByIdReproducao(int idReproducao) throws SQLException{
        Lactacao lactacao = null;
        String sql = "SELECT * FROM lactacoes WHERE idReproducao = ?";

        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            Connection conn = Conn.getConn();
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, idReproducao);

            rs = stmt.executeQuery();
            if (rs.next()) {
                int id = rs.getInt("id");
                int idReproducaoSQL = rs.getInt("idReproducao");
                LocalDate dataInicio = rs.getDate("dataInicio").toLocalDate();

                lactacao = new Lactacao(id, idReproducaoSQL, dataInicio);
            }
        } catch(SQLException e) {
            throw e;
        }

        return lactacao;
    }

    public Lactacao findById(int id) throws SQLException {
        Lactacao lactacao = null;
        String sql = "SELECT * FROM lactacoes WHERE id = ?";

        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            Connection conn = Conn.getConn();
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);

            rs = stmt.executeQuery();
            if (rs.next()) {
                int idSQL = rs.getInt("id");
                int idReproducao = rs.getInt("idReproducao");
                LocalDate dataInicio = rs.getDate("dataInicio").toLocalDate();

                lactacao = new Lactacao(idSQL, idReproducao, dataInicio);
            }
        } catch (SQLException e) {
            throw e;
        }
        return lactacao;
    }

    public void insert(Lactacao lactacao) throws SQLException {
        String sql = "INSERT INTO lactacoes(idReproducao, dataInicio) VALUES (?, ?)";

        PreparedStatement stmt = null;

        try {
            Connection conn = Conn.getConn();
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, lactacao.getIdReproducao());
            stmt.setDate(2, Date.valueOf(lactacao.getDataInicio()));

            stmt.executeUpdate();

            System.out.println("Lactação registrada com sucesso no banco!");
        } catch (SQLException e) {
            throw e;
        }
    }

    public void remove(Integer id) {
        String sql = "DELETE FROM lactacoes WHERE id = ?";
    }
}
