import java.util.*;

public class Main {
    public static void main(String[] args) {
        Date hoje = new Date(); //cria a data atual

        // Emendas Individuais (3 instances)
        EmendaIndividual ei1 = new EmendaIndividual(1, "ARNALDO JARDIM", 2375975.0, hoje, "Definida");
        ei1.addDocumento("Empenho", 2375975.0);
        ei1.addDocumento("Pagamento", 2375975.0);

        EmendaIndividual ei2 = new EmendaIndividual(2, "FRANCIANE BAYER", 2050000.0, hoje, "Definida");
        ei2.addDocumento("Liquidação", 2050000.0);

        EmendaIndividual ei3 = new EmendaIndividual(3, "PAULAO", 4314000.0, hoje, "Definida");
        ei3.addDocumento("Empenho", 4600000.0);
        ei3.addDocumento("Liquidação", 4314000.0);

        // Emenda PIX
        EmendaIndividual pix1 = new EmendaIndividual(4, "ABILIO BRUNINI", 8485793.0, hoje, "PIX");
        pix1.addDocumento("Empenho", 8485793.0);
        pix1.addDocumento("Liquidação", 8485793.0);
        pix1.addDocumento("Pagamento", 8485793.0);

        // Emendas de Bancada
        EmendaBancada eb1 = new EmendaBancada(5, "BANCADA DO ESPIRITO SANTO", 80331204.98, hoje, "ESPÍRITO SANTO (UF)");
        eb1.addDocumento("Previsto", 80331204.98);

        EmendaBancada eb2 = new EmendaBancada(6, "BANCADA DE RORAIMA", 639883.43, hoje, "RORAIMA (UF)");
        eb2.addDocumento("Realizado", 0.0);

        EmendaBancada eb3 = new EmendaBancada(7, "BANCADA DE RONDONIA", 14367645.21, hoje, "RONDÔNIA (UF)");
        eb3.addDocumento("Previsto", 14367645.21);
        eb3.addDocumento("Realizado", 38229.03);

        // Emendas de Comissão
        EmendaComissao ec1 = new EmendaComissao(8, "COM. DESENV REGIONAL E TURISMO", 61608686.53, hoje, "Turismo");
        ec1.addDocumento("Previsto", 61608686.53);

        EmendaComissao ec2 = new EmendaComissao(9, "COM. MISTA PERMANENTE SOBRE MUDANCAS CLIMATICAS", 8975173.0, hoje, "Gestão ambiental");
        ec2.addDocumento("Realizado", 8975173.0);

        EmendaComissao ec3 = new EmendaComissao(10, "COM. DEFESA DOS DIREITOS DA MULHER", 5999999.0, hoje, "Direitos da cidadania");
        ec3.addDocumento("Previsto", 5999999.0);
        ec3.addDocumento("Realizado", 0.0);

        // Emendas de Relator
        EmendaRelator er1 = new EmendaRelator(11, "RELATOR GERAL", 170965831.37, hoje, "RELATOR GERAL", "APOIO A PROJETOS DE DESENVOLVIMENTO SUSTENTAVEL LOCAL INTEGRADO");
        er1.addDocumento("Previsto", 170965831.37);

        EmendaRelator er2 = new EmendaRelator(12, "RELATOR GERAL", 2237341.51, hoje, "RELATOR GERAL", "ASSISTENCIA TECNICA E EXTENSAO RURAL");
        er2.addDocumento("Realizado", 690659.90);

        EmendaRelator er3 = new EmendaRelator(13, "RELATOR GERAL", 16309024.94, hoje, "RELATOR GERAL", "FUNCIONAMENTO DE ESPACOS E EQUIPAMENTOS CULTURAIS");
        er3.addDocumento("Previsto", 16309024.94);
        er3.addDocumento("Realizado", 11679442.85);

        // Saída
        System.out.println("EI1 - Empenho Total: " + ei1.calcularTotal("Empenho"));
        System.out.println("PIX1 - Pagamento Total: " + pix1.calcularTotal("Pagamento"));
        System.out.println("EB3 - Realizado Total: " + eb3.calcularTotal("Realizado"));
        System.out.println("EC3 - Previsto Total: " + ec3.calcularTotal("Previsto"));
        System.out.println("ER3 - Previsto Total: " + er3.calcularTotal("Previsto"));
    }
}
