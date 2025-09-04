import java.util.*;

class EmendaRelator extends Emenda {
    private String relator;
    private String beneficiario;

    public EmendaRelator(int id, String autor, double valor, Date data, String relator, String beneficiario) {
        super(id, autor, valor, data);
        this.relator = relator;
        this.beneficiario = beneficiario;
    }

    public String getRelator() { return relator; }
    public String getBeneficiario() { return beneficiario; }
}
