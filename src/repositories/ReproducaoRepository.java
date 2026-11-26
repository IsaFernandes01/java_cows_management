package repositories;

import connection.Conn;
import entities.Reproducao;

import java.sql.*;
import java.time.LocalDate;
import java.util.List;

public class ReproducaoRepository {

    // Common methods
    public void insert(Reproducao reproducao) throws SQLException {
        String sql = "INSERT INTO reproducoes(idVaca, dataPrenhez) VALUES (?, ?)";

        PreparedStatement stmt = null;

        try {
            Connection conn = Conn.getConn();
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, reproducao.getIdVaca());
            stmt.setDate(2, Date.valueOf(reproducao.getDataPrenhez()));

            stmt.executeUpdate();
            System.out.println("Reprodução registrada com sucesso no banco!");

        } catch (SQLException e) {
            throw e;
        }
    }

    public void remove(Integer id) throws SQLException {
        String sql = "DELETE FROM reproducoes WHERE id = ?";

        PreparedStatement stmt = null;

        try {
            Connection conn = Conn.getConn();
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);

            int rowCountAffected = stmt.executeUpdate();
            if (rowCountAffected > 0) {
                System.out.println("Reprodução removida com sucesso!");
                return;
            } else {
                System.out.println("Nenhuma reprodução encontrada com o ID " + id);
                return;
            }
        } catch (SQLException e) {
            throw e;
        }
    }

    public List<Reproducao> findReproducoesByIdVaca(int idVaca) throws SQLException {
        List<Reproducao> reproducoes = null;
        String sql = "SELECT * FROM reproducoes WHERE idVaca = ?";

        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            Connection conn = Conn.getConn();
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, idVaca);

            rs = stmt.executeQuery();
            while (rs.next()) {
                int idSQL = rs.getInt("id");
                int idVacaSQL = rs.getInt("idVaca");
                String statusReproducao = rs.getString("statusReproducao");
                LocalDate dataInicio = rs.getDate("dataInicio").toLocalDate();
                LocalDate dataSecagem = rs.getDate("dataSecagem").toLocalDate();
                LocalDate dataParto = rs.getDate("dataParto").toLocalDate();

                Reproducao reproducao = new Reproducao(idSQL, idVacaSQL, statusReproducao, dataInicio, dataSecagem, dataParto);
                reproducoes.add(reproducao);
            }
        } catch (SQLException e) {
            throw e;
        }

        return reproducoes;
    }

    public Reproducao findById(int id) throws SQLException {
        Reproducao reproducao = null;
        String sql = "SELECT * FROM reproducoes WHERE id = ?";

        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            Connection conn = Conn.getConn();
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);

            rs = stmt.executeQuery();
            if (rs.next()) {
                int idSQL = rs.getInt("id");
                int idVacaSQL = rs.getInt("idVaca");
                String statusReproducao = rs.getString("statusReproducao");
                LocalDate dataInicio = rs.getDate("dataInicio").toLocalDate();
                LocalDate dataSecagem = rs.getDate("dataSecagem").toLocalDate();
                LocalDate dataParto = rs.getDate("dataParto").toLocalDate();

                reproducao = new Reproducao(idSQL, idVacaSQL, statusReproducao, dataInicio, dataSecagem, dataParto);
            }
        } catch (SQLException e) {
            throw e;
        }

        return reproducao;
    }

    // Especific actions
    public Reproducao findReproducaoAtiva(int idVaca) throws SQLException {
        Reproducao reproducao = null;
        String sql = "SELECT * FROM reproducoes WHERE idVaca = ? AND statusReproducao != 'PRENHA'";

        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            Connection conn = Conn.getConn();
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, idVaca);

            rs = stmt.executeQuery();
            if (rs.next()) {
                int idSQL = rs.getInt("id");
                int idVacaSQL = rs.getInt("idVaca");
                String statusReproducao = rs.getString("statusReproducao");
                LocalDate dataInicio = rs.getDate("dataInicio").toLocalDate();
                LocalDate dataSecagem = rs.getDate("dataSecagem").toLocalDate();
                LocalDate dataParto = rs.getDate("dataParto").toLocalDate();

                reproducao = new Reproducao(idSQL, idVacaSQL, statusReproducao, dataInicio, dataSecagem, dataParto);
            }
        } catch (SQLException e) {
            throw e;
        }

        return reproducao;
    }

    public void update(Reproducao reproducao) {
        String sql = """
                UPDATE reproducoes SET
                statusReproducao
                
                """;
    }

    public void updateStatusReproducao(Reproducao reproducao) throws SQLException {
        String sql = "UPDATE reproducoes SET statusReproducao = ? WHERE id = ?";

        PreparedStatement stmt = null;

        try {
            Connection conn = Conn.getConn();
            stmt = conn.prepareStatement(sql);

            int rowCountAffected = stmt.executeUpdate();
            if (rowCountAffected > 0) {
                System.out.println("Status da reprodução atualizada com sucesso!");
                return;
            } else {
                System.out.println("Nenhuma reprodução encontrada com o ID " + reproducao.getId());
                return;
            }
        } catch (SQLException e) {
            throw e;
        }
    }

    public void updateStatusToSeca(Reproducao reproducao) throws SQLException {
        String sql = "UPDATE reproducoes SET statusReproducao = 'SECA', dataSecagem = ? WHERE id = ?";

        PreparedStatement stmt = null;

        try {
            Connection conn = Conn.getConn();
            stmt = conn.prepareStatement(sql);
            stmt.setDate(1, Date.valueOf(reproducao.getDataSecagem()));
            stmt.setInt(2, reproducao.getId());

            int rowCountAffected = stmt.executeUpdate();
            if (rowCountAffected > 0) {
                System.out.println("Reprodução atualizada com sucesso!");
                return;
            } else {
                System.out.println("Nenhuma reprodução encontrada com o ID " + reproducao.getId());
                return;
            }
        } catch (SQLException e) {
            throw e;
        }
    }

    public void updateStatusToParida(Reproducao reproducao) throws SQLException {
        String sql = "UPDATE reproducoes SET statusReproducao = 'PARIDA', dataParto = ? WHERE id = ?";

        PreparedStatement stmt = null;

        try {
            Connection conn = Conn.getConn();
            stmt = conn.prepareStatement(sql);
            stmt.setDate(1, Date.valueOf(reproducao.getDataParto()));
            stmt.setInt(2, reproducao.getId());

            int rowCountAffected = stmt.executeUpdate();
            if (rowCountAffected > 0) {
                System.out.println("Reprodução atualizada com sucesso!");
                return;
            } else {
                System.out.println("Nenhuma reprodução encontrada com o ID " + reproducao.getId());
                return;
            }
        } catch (SQLException e) {
            throw e;
        }
    }
}
