package entities;

import java.util.List;

public class CicloReproducao {
    protected Vaca vaca;
    protected Reproducao reproducao;
    protected Lactacao lactacao;

    public CicloReproducao(Vaca vaca, Reproducao reproducao, Lactacao lactacao) {
        this.vaca = vaca;
        this.reproducao = reproducao;
        this.lactacao = lactacao;
    }
}
