package repositories;

import connection.Conn;
import entities.CicloReproducao;
import entities.Lactacao;
import entities.Reproducao;
import entities.Vaca;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public class CicloReproducaoRepository {

    public List<CicloReproducao> findCiclosByIdVaca(int idVaca) throws SQLException {
        List<CicloReproducao> ciclos = null;
        String sql = """
                SELECT
                v.id AS vaca_id, v.nome, v.brinco, v.isManejada, v.isNovilha,
                r.id AS reproducao_id, r.idVaca, r.statusReproducao, r.dataPrenhez, r.dataSecagem, r.dataParto,
                l.id AS lactacao_id, l.idReproducao, l.dataInicio\s
                FROM vacas AS v
                JOIN reproducoes AS r ON r.idVaca = v.id\s
                JOIN lactacoes AS l ON l.idReproducao = r.id\s
                WHERE v.id = ?;
               """;

        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            Connection conn = Conn.getConn();
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, idVaca);

            rs = stmt.executeQuery();
            while (rs.next()) {
                // Vaca object
                int vaca_id = rs.getInt("vaca_id");
                String vaca_nome = rs.getString("nome");
                String vaca_brinco = rs.getString("brinco");
                boolean vaca_is_manejada = rs.getBoolean("isManejada");
                boolean vaca_is_novilha = rs.getBoolean("isNovilha");

                Vaca vaca = new Vaca(vaca_id, vaca_nome, vaca_brinco, vaca_is_manejada, vaca_is_novilha);

                // Reproducao
                int reproducao_id = rs.getInt("reproducao_id");
                int reproducao_id_vaca = rs.getInt("idVaca");
                String reproducao_status = rs.getString("statusReproducao");
                LocalDate reproducao_data_prenhez = rs.getDate("dataPrenhez").toLocalDate();
                LocalDate reproducao_data_secagem = rs.getDate("dataSecagem").toLocalDate();
                LocalDate reproducao_data_parto = rs.getDate("dataParto").toLocalDate();

                Reproducao reproducao = new Reproducao(reproducao_id, reproducao_id_vaca, reproducao_status, reproducao_data_prenhez, reproducao_data_secagem, reproducao_data_parto);

                // Lactação
                int lactacao_id = rs.getInt("lactacao_id");
                int lactacao_id_reproducao = rs.getInt("idReproducao");
                LocalDate lactacao_data_inicio = rs.getDate("dataInicio").toLocalDate();

                Lactacao lactacao = new Lactacao(lactacao_id, lactacao_id_reproducao, lactacao_data_inicio);

                // Ciclo completo
                CicloReproducao new_ciclo = new CicloReproducao(vaca, reproducao, lactacao);
                ciclos.add(new_ciclo);
            };
        } catch (SQLException e) {
            throw e;
        }

        return ciclos;
    }

    public CicloReproducao findUltimoCicloByIdVaca(int idVaca) throws SQLException {
        CicloReproducao new_ciclo = null;
        String sql = """
                SELECT
                v.id AS vaca_id, v.nome, v.brinco, v.isManejada, v.isNovilha,
                r.id AS reproducao_id, r.idVaca, r.statusReproducao, r.dataPrenhez, r.dataSecagem, r.dataParto,
                l.id AS lactacao_id, l.idReproducao, l.dataInicio\s
                FROM vacas AS v
                JOIN reproducoes AS r ON r.idVaca = v.id\s
                JOIN lactacoes AS l ON l.idReproducao = r.id\s
                WHERE v.id = ? ORDER BY r.id DESC LIMIT 1;
               """;

        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            Connection conn = Conn.getConn();
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, idVaca);

            rs = stmt.executeQuery();
            if (rs.next()) {
                // Vaca object
                int vaca_id = rs.getInt("vaca_id");
                String vaca_nome = rs.getString("nome");
                String vaca_brinco = rs.getString("brinco");
                boolean vaca_is_manejada = rs.getBoolean("isManejada");
                boolean vaca_is_novilha = rs.getBoolean("isNovilha");

                Vaca vaca = new Vaca(vaca_id, vaca_nome, vaca_brinco, vaca_is_manejada, vaca_is_novilha);

                // Reproducao
                int reproducao_id = rs.getInt("reproducao_id");
                int reproducao_id_vaca = rs.getInt("idVaca");
                String reproducao_status = rs.getString("statusReproducao");
                LocalDate reproducao_data_prenhez = rs.getDate("dataPrenhez").toLocalDate();
                LocalDate reproducao_data_secagem = rs.getDate("dataSecagem").toLocalDate();
                LocalDate reproducao_data_parto = rs.getDate("dataParto").toLocalDate();

                Reproducao reproducao = new Reproducao(reproducao_id, reproducao_id_vaca, reproducao_status, reproducao_data_prenhez, reproducao_data_secagem, reproducao_data_parto);

                // Lactação
                int lactacao_id = rs.getInt("lactacao_id");
                int lactacao_id_reproducao = rs.getInt("idReproducao");
                LocalDate lactacao_data_inicio = rs.getDate("dataInicio").toLocalDate();

                Lactacao lactacao = new Lactacao(lactacao_id, lactacao_id_reproducao, lactacao_data_inicio);

                // Ciclo completo
                new_ciclo = new CicloReproducao(vaca, reproducao, lactacao);
            };
        } catch (SQLException e) {
            throw e;
        }

        return new_ciclo;
    }
}
