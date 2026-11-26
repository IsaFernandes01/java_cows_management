package managers;

import entities.Lactacao;
import repositories.LactacaoRepository;
import repositories.ReproducaoRepository;
import repositories.VacaRepository;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Scanner;

public class LactacaoManager {
    public LactacaoRepository lactacaoRepository;
    public VacaRepository vacaRepository;
    public ReproducaoRepository reproducaoRepository;

    public LactacaoManager(LactacaoRepository lactacaoRepository, VacaRepository vacaRepository, ReproducaoRepository reproducaoRepository) {
        this.lactacaoRepository = lactacaoRepository;
        this.vacaRepository = vacaRepository;
        this.reproducaoRepository = reproducaoRepository;
    }

    // Aux query
    public Lactacao getLactacaoById(int id) throws SQLException {
        Lactacao lactacao = this.lactacaoRepository.findById(id);
        return lactacao;
    }

    public Lactacao getLactacaoByReproducaoId(int idReproducao) throws SQLException {
        Lactacao lactacao = this.lactacaoRepository.findByIdReproducao(idReproducao);
        return lactacao;
    }

    public void initLactacao() throws SQLException {
        Scanner input = new Scanner(System.in);

        // Input
        System.out.print("Registrar lactação referente à reprodução...: ");
        int idReproducao = input.nextInt();

        System.out.print("Data de inicio da lactação: ");
        String dataInicioInput = input.nextLine().trim();

        LocalDate dataInicio = null;
        if (dataInicioInput.equals("a")) {
            dataInicio = LocalDate.now();
        } else {
            dataInicio = LocalDate.parse(dataInicioInput);
        }

        // Lactação
        Lactacao lactacao = new Lactacao(idReproducao, dataInicio);

        // Insert
        this.lactacaoRepository.insert(lactacao);
    }
}
