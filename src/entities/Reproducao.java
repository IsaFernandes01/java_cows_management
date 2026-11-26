package entities;

import utils.StatusReproducao;

import java.time.LocalDate;

public class Reproducao {
    protected int id;
    protected int idVaca;
    protected String statusReproducao;
    protected LocalDate dataPrenhez;
    protected LocalDate dataSecagem;
    protected LocalDate dataParto;

    // Insertion Constructor
    public Reproducao(int idVaca, LocalDate dataPrenhez) {
        this.idVaca = idVaca;

        if (dataPrenhez == null) {
            this.dataPrenhez = LocalDate.now();
        } else {
            this.dataPrenhez = dataPrenhez;
        }
    }

    public Reproducao(int id, int idVaca, String statusReproducao, LocalDate dataPrenhez, LocalDate dataSecagem) {
        this.id = id;
        this.idVaca = idVaca;
        this.statusReproducao = statusReproducao;

        this.dataPrenhez = dataPrenhez;
        this.dataSecagem = dataSecagem;
    }

    public Reproducao(int id, int idVaca, String statusReproducao, LocalDate dataPrenhez, LocalDate dataSecagem, LocalDate dataParto) {
        this.id = id;
        this.idVaca = idVaca;
        this.statusReproducao = statusReproducao;

        this.dataPrenhez = dataPrenhez;
        this.dataSecagem = dataSecagem;
        this.dataParto = dataParto;
    }

    public Reproducao(Reproducao reproducao) {
        this.id = reproducao.id;
        this.idVaca = reproducao.idVaca;
        this.statusReproducao = reproducao.statusReproducao;

        this.dataPrenhez = reproducao.dataPrenhez;
        this.dataSecagem = reproducao.dataSecagem;
        this.dataParto = reproducao.dataParto;
    }

    public String toString() {
        return "[ID: " + this.id + "] - Status da reprodução: " + this.statusReproducao;
    }

    // Getters
    public int getId() {
        return this.id;
    }

    public int getIdVaca() {
        return this.idVaca;
    }

    public String getStatusReproducao() {
        return this.statusReproducao;
    }

    public LocalDate getDataSecagem() {
        return this.dataSecagem;
    }

    public LocalDate getDataParto() {
        return this.dataParto;
    }

    public LocalDate getDataPrenhez() {
        return this.dataPrenhez;
    }

    // Setters
    public void setStatusReproducao(String statusReproducao) {
        // Status changing order
        byte newStatusReproducaoOrder = StatusReproducao.valueOf(statusReproducao).getOrdem();
        byte oldStatusReproducaoOrder = StatusReproducao.valueOf(this.statusReproducao).getOrdem();

        if (newStatusReproducaoOrder < oldStatusReproducaoOrder) {
            System.out.println("Não é possível retroceder status de reprodução");
            return;
        }

        this.statusReproducao = statusReproducao;
    }

    public void setDataSecagem(LocalDate dataSecagem) {
        this.dataSecagem = dataSecagem;
    }

    public void setDataParto(LocalDate dataParto) {
        this.dataParto = dataParto;
    }
}