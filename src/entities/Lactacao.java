package entities;

import java.time.LocalDate;
import java.util.Date;

public class Lactacao {
    protected int id;
    protected int idReproducao;
    protected LocalDate dataInicio;
    protected LocalDate dataPrevisaoFim;

    public Lactacao(int idReproducao, LocalDate dataInicio) {
        this.idReproducao = idReproducao;
        this.dataInicio = dataInicio;

        if (dataInicio != null) {
            dataPrevisaoFim = dataInicio.plusDays(305);
        }
    }

    // Repo
    public Lactacao(int id, int idReproducao, LocalDate dataInicio) {
        this.id = id;
        this.idReproducao = idReproducao;
        this.dataInicio = dataInicio;
    }

    // Getters
    public int getIdReproducao() {
        return idReproducao;
    }

    public LocalDate getDataInicio() {
        return getDataInicio();
    }
}
