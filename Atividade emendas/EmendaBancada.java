import java.util.*;

class EmendaBancada extends Emenda { //extends = herda atributos e métodos da classe mãe
    private String bancada;

    public EmendaBancada(int id, String autor, double valor, Date data, String bancada) {
        super(id, autor, valor, data);//super = chama o construtor da classe mãe
        this.bancada = bancada;
    }

    public String getBancada() { return bancada; }
}
