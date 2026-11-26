package managers;

import entities.Lactacao;
import entities.Reproducao;
import entities.Vaca;
import repositories.LactacaoRepository;
import repositories.ReproducaoRepository;
import repositories.VacaRepository;
import utils.StatusReproducao;
import utils.TransactionMaker;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ReproducaoManager {
    protected ReproducaoRepository reproducaoRepository;
    protected VacaRepository vacaRepository;
    protected LactacaoRepository lactacaoRepository;

    public ReproducaoManager(ReproducaoRepository reproducaoRepository, VacaRepository vacaRepository, LactacaoRepository lactacaoRepository) {
        this.reproducaoRepository = reproducaoRepository;
        this.vacaRepository = vacaRepository;
        this.lactacaoRepository = lactacaoRepository;
    }

    // Aux query
    public Reproducao getReproducaoById(int id) throws SQLException {
        Reproducao reproducao = this.reproducaoRepository.findById(id);
        return reproducao;
    }

    // Main flux
    public void registerReproducao() throws SQLException {
        Scanner input = new Scanner(System.in);

        // Input
        System.out.print("Registrar reprodução do animal: ");
        int idVaca = input.nextInt();

        Vaca vaca = this.vacaRepository.findById(idVaca);
        if (vaca == null) {
            System.out.println("Não foi possível encontrar vaca");
            return;
        }

        // Já existe reprodução ativa?
        Reproducao reproducaoAtiva = this.reproducaoRepository.findReproducaoAtiva(idVaca);
        if (reproducaoAtiva != null) {
            System.out.println("O animal já possui uma reprodução ativa");
            return;
        }

        // Data ou automática
        System.out.print("Data da prenhez: ");
        String dataPrenhezInput = input.nextLine().trim();


        LocalDate dataPrenhez = null;
        if (dataPrenhezInput.equals("a")) {
            dataPrenhez = LocalDate.now();
        } else {
            dataPrenhez = LocalDate.parse(dataPrenhezInput);
        }

        Reproducao reproducao = new Reproducao(idVaca, dataPrenhez); // Construtor apenas para inicializar registro

        // Insert
        if (vaca.getIsNovilha()) {
            // Transaction for novilha
            TransactionMaker.executeTransaction(() -> {
                this.reproducaoRepository.insert(reproducao);
                this.vacaRepository.updateNovilhaToVaca(vaca);
            });
        } else {
            // Transaction for vaca
            TransactionMaker.executeTransaction(() -> {
                this.reproducaoRepository.insert(reproducao);
            });
        }
    }

    public Reproducao getReproducaoAtiva(int idVaca) throws SQLException {
        Reproducao reproducao = this.reproducaoRepository.findReproducaoAtiva(idVaca);
        return reproducao;
    }


    // Main flux
    public void registerSecagem() throws SQLException {
        Scanner input = new Scanner(System.in);

        // Quick ID input
        int idReproducao = this.inputId(input);

        // Data ou automática
        System.out.print("Data de secagem: ");
        String dataSecagemInput = input.nextLine().trim();


        LocalDate dataSecagem = null;
        if (dataSecagemInput.equals("a")) {
            dataSecagem = LocalDate.now();
        } else {
            dataSecagem = LocalDate.parse(dataSecagemInput);
        }

        // Reproducao
        Reproducao reproducao = this.reproducaoRepository.findById(idReproducao);

        // Updating entity
        reproducao.setStatusReproducao("SECA");
        reproducao.setDataSecagem(dataSecagem);

        // Updating register
        this.reproducaoRepository.updateStatusToSeca(reproducao);
    }

    public void registerParto() throws SQLException {
        Scanner input = new Scanner(System.in);

        // Quick ID input
        int idReproducao = this.inputId(input);

        // Data ou automática
        System.out.print("Data do parto: ");
        String dataPartoInput = input.nextLine().trim();


        LocalDate dataParto = null;
        if (dataPartoInput.equals("a")) {
            dataParto = LocalDate.now();
        } else {
            dataParto = LocalDate.parse(dataPartoInput);
        }

        // Reproducao
        Reproducao reproducao = this.reproducaoRepository.findById(idReproducao);

        // Updating entity
        reproducao.setStatusReproducao("PARIDA");
        reproducao.setDataParto(dataParto);

        // Updating register
        this.reproducaoRepository.updateStatusToParida(reproducao);

        // Gera Lactação quando chamada pelo CicloManager
    }

    public void remove(Integer id) {

    }

    // Auxiliar
    public int inputId(Scanner input) {
        // Input
        System.out.print("ID da reprodução:  ");
        int idReproducao = input.nextInt();

        return idReproducao;
    }
}