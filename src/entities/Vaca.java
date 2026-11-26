package entities;

import java.util.Date;

public class Vaca {
    protected int id;
    protected String nome;
    protected String brinco;
    protected boolean isManejada;
    protected boolean isNovilha;


    // Insertion Constructor
    public Vaca(String nome, String brinco) {
        this.nome = nome;
        this.brinco = brinco;
    }

    // From Database Constructor
    public Vaca(int id, String nome, String brinco, boolean isManejada, boolean isNovilha) {
        this.id = id;
        this.nome = nome;
        this.brinco = brinco;
        this.isManejada = isManejada;
        this.isNovilha = isNovilha;
    }

    // Services Updates Constructor
    public Vaca(Vaca vaca) {
        this.id = vaca.id;
        this.nome = vaca.nome;
        this.brinco = vaca.brinco;
        this.isManejada = vaca.isManejada;
    }

    public String vacaInfoFormated() {
        String manejadaRep = "";
        if (this.isManejada){
            manejadaRep = "Sim";
        } else {
            manejadaRep = "Não";
        }

        String novilhaRep = "";
        if (this.isNovilha) {
            novilhaRep = "Novilha";
        } else {
            novilhaRep = "Vaca";
        }
        return "[ID: " + this.id + "] Nome: " + this.nome + " - Brinco: " + this.brinco + " - Manejada: " + manejadaRep + " - Categoria: " + novilhaRep ;
    }

    // Getters
    public int getId() {
        return this.id;
    }

    public String getNome() {return this.nome; }

    public String getBrinco() {return this.brinco; }

    public boolean getIsManejada() {
        return this.isManejada;
    }

    public boolean getIsNovilha() {
        return this.isNovilha;
    }

    // Setters
    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setBrinco(String brinco) {
        this.brinco = brinco;
    }

    public void setIsManejada(boolean isManejada) {
        this.isManejada = isManejada;
    }

    public void setIsNovilha(boolean isNovilha) {
        this.isNovilha = isNovilha;
    }
}
