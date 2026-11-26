package managers;

import entities.CicloReproducao;
import repositories.CicloReproducaoRepository;
import utils.TransactionMaker;

import java.sql.SQLException;
import java.util.List;

public class CicloReproducaoManager {
    // Lida com ambos reprodução e lactação
    protected ReproducaoManager reproducaoManager;
    protected LactacaoManager lactacaoManager;
    protected VacaManager vacaManager;

    protected CicloReproducaoRepository cicloReproducaoRepository;

    public CicloReproducaoManager(
            ReproducaoManager reproducaoManager,
            LactacaoManager lactacaoManager,
            VacaManager vacaManager,
            CicloReproducaoRepository cicloReproducaoRepository
    ) {
        this.reproducaoManager = reproducaoManager;
        this.lactacaoManager = lactacaoManager;
        this.vacaManager = vacaManager;
        this.cicloReproducaoRepository = cicloReproducaoRepository;
    }

    public List<CicloReproducao> getCiclosByVacaId(int idVaca) throws SQLException {
        List<CicloReproducao> ciclosVaca = this.cicloReproducaoRepository.findCiclosByIdVaca(idVaca);
        return ciclosVaca;
    }

    public CicloReproducao getUltimoCicloByVacaId(int idVaca) throws SQLException {
        CicloReproducao ultimoCicloVaca = this.cicloReproducaoRepository.findUltimoCicloByIdVaca(idVaca);
        return ultimoCicloVaca;
    }

    // Main flux
    public void iniciarGestacao() throws SQLException {
        this.reproducaoManager.registerReproducao();
    }

    // Main flux
    public void concluirGestacao() throws SQLException  {
        TransactionMaker.executeTransaction(() -> {
            this.reproducaoManager.registerParto(); // update
            this.lactacaoManager.initLactacao(); // insert
        });
    }
}
