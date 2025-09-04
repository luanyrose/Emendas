import java.util.*;

class EmendaComissao extends Emenda {
    private String comissao;

    public EmendaComissao(int id, String autor, double valor, Date data, String comissao) {
        super(id, autor, valor, data);
        this.comissao = comissao;
    }

    public String getComissao() { return comissao; }
}
