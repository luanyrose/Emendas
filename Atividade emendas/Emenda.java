import java.util.*; //importa classes prontas do Java, como Date e HashMap

abstract class Emenda { //abstract = não pode ser usada sozinha, só como base
    private int id;
    private String autor;
    private double valor;
    private Date data;
    private HashMap<String, Double> documentos = new HashMap<>(); //armazena as fases e valores de cada uma (são dois valores no objeto documentos)

//Construtor
    public Emenda(int id, String autor, double valor, Date data) {
        this.id = id;
        this.autor = autor;
        this.valor = valor;
        this.data = data;
    }

//Métodos
    public void addDocumento(String fase, double valor) {
        documentos.put(fase, documentos.getOrDefault(fase, 0.0) + valor);
    }

    public double calcularTotal(String fase) {
        return documentos.getOrDefault(fase, 0.0);
    }

// Getters
    public int getId() { return id; }
    public String getAutor() { return autor; }
    public double getValor() { return valor; }
    public Date getData() { return data; }
}
