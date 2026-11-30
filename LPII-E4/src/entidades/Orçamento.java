/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entidades;

import java.sql.Timestamp;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Locale;
import persistência.BD;
/**
 *
 * @author jimmy
 */
public class Orçamento {
    
    public enum Status {
        aprovado, pendente, recusado
    }

    private int sequencial;
    private Sinistro sinistro;
    private Seguradora seguradora;
    private Status status;
    private Timestamp data;
    private double valor_total;
    private boolean veículos_terceiros;
    
    public int getSequencial() {
        return sequencial;
    }

    public Sinistro getSinistro() {
        return sinistro;
    }

    public Seguradora getSeguradora() {
        return seguradora;
    }

    public Status getStatus() {
        return status;
    }

    public Timestamp getData() {
        return data;
    }

    public double getValorTotal() {
        return valor_total;
    }

    public boolean getVeículosTerceiros() {
        return veículos_terceiros;
    }
    
    public void setSequencial(int sequencial) {
        this.sequencial = sequencial;
    }
    
    public Orçamento(
            int sequencial,
            Sinistro sinistro,
            Seguradora seguradora,
            Status status,
            Timestamp data,
            double valor_total,
            boolean veículos_terceiros) {
        this.sequencial = sequencial;
        this.sinistro = sinistro;
        this.seguradora = seguradora;
        this.status = status;
        this.data = data;
        this.valor_total = valor_total;
        this.veículos_terceiros = veículos_terceiros;
    }

    public Orçamento(
            int sequencial,
            Sinistro sinistro,
            Seguradora seguradora,
            Status status,
            double valor_total) {
        this.sequencial = sequencial;
        this.sinistro = sinistro;
        this.seguradora = seguradora;
        this.status = status;
        this.valor_total = valor_total;
    }
    
    public Orçamento getVisão() {
        return new Orçamento(
                sequencial,
                sinistro.getVisão(),
                seguradora.getVisão(),
                status,
                valor_total);
    }
    
    public static boolean existeOrçamento(
            int chave_sinistro, String chave_seguradora) {
        String sql = "SELECT sequencial FROM Orçamentos "
                + "WHERE sinistro = ? AND seguradora = ?";
        ResultSet lista_resultados = null;
        boolean existe = false;

        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);
            comando.setInt(1, chave_sinistro);
            comando.setString(2, chave_seguradora);
            lista_resultados = comando.executeQuery();

            while (lista_resultados.next()) {
                existe = true;
            }

            lista_resultados.close();
            comando.close();
        } catch (SQLException exceção_sql) {
            exceção_sql.printStackTrace();
        }

        return existe;
    }
    
    public static boolean existeOrçamento(int sequencial) {
        String sql = "SELECT COUNT(sequencial) FROM Orçamentos "
                + "WHERE sequencial = ?";
        ResultSet lista_resultados = null;
        boolean existe = false;

        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);
            comando.setInt(1, sequencial);
            lista_resultados = comando.executeQuery();

            while (lista_resultados.next()) {
                existe = true;
            }

            lista_resultados.close();
            comando.close();
        } catch (SQLException exceção_sql) {
            exceção_sql.printStackTrace();
        }

        return existe;
    }
    
    public static String inserirOrçamento(Orçamento orçamento) {
        String sql = "INSERT INTO Orçamentos "
                + "(data, sinistro, seguradora, status, valor_total, "
                + "veículos_terceiros) VALUES (?, ?, ?, ?, ?, ?)";

        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);
            comando.setTimestamp(1, orçamento.data);
            comando.setInt(2, orçamento.sinistro.getId());
            comando.setString(3, orçamento.seguradora.getNome());
            comando.setInt(4, orçamento.status.ordinal());
            comando.setDouble(5, orçamento.valor_total);
            comando.setBoolean(6, orçamento.veículos_terceiros);
            comando.executeUpdate();
            comando.close();
            return null;
        } catch (SQLException exceção_sql) {
            exceção_sql.printStackTrace();
            return "Erro na Inserção do Orçamento no BD";
        }
    }
    
    public static String alterarOrçamento(Orçamento orçamento) {
        String sql = "UPDATE Orçamentos "
                + "SET status = ?, valor_total = ?, veículos_terceiros = ? "
                + "WHERE sequencial = ?";

        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);
            comando.setInt(1, orçamento.status.ordinal());
            comando.setDouble(2, orçamento.valor_total);
            comando.setBoolean(3, orçamento.veículos_terceiros);
            comando.setInt(4, orçamento.sequencial);
            comando.executeUpdate();
            comando.close();
            return null;
        } catch (SQLException exceção_sql) {
            exceção_sql.printStackTrace();
            return "Erro na Alteração do Orçamento no BD";
        }
    }
    
    public static String removerOrçamento(int sequencial) {
        String sql = "DELETE FROM Orçamentos WHERE sequencial = ?";

        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);
            comando.setInt(1, sequencial);
            comando.executeUpdate();
            comando.close();
            return null;
        } catch (SQLException exceção_sql) {
            exceção_sql.printStackTrace();
            return "Erro na Remoção do Orçamento no BD";
        }
    }
    
    public static String formatarDataHora(String data_bd) {
        String[] data_hora = data_bd.split(" ");
        String[] ano_mês_dia = data_hora[0].split("-");
        String[] hora_minuto_resto = data_hora[1].split(":");

        String data_hora_formatada = ano_mês_dia[2] + "/"
                + ano_mês_dia[1] + "/" + ano_mês_dia[0]
                + " " + hora_minuto_resto[0] + ":"
                + hora_minuto_resto[1] + "hs";

        return data_hora_formatada;
    }
    
    public static Orçamento buscarOrçamento(int sequencial) {
        String sql = "SELECT * FROM Orçamentos WHERE sequencial = ?";
        ResultSet lista_resultados = null;
        Orçamento orçamento = null;

        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);
            comando.setInt(1, sequencial);
            lista_resultados = comando.executeQuery();

            while (lista_resultados.next()) {
                orçamento = new Orçamento(
                        sequencial,
                        Sinistro.buscarSinistro(
                                lista_resultados.getInt("sinistro")),
                        Seguradora.buscarSeguradora(
                                lista_resultados.getString("seguradora")),
                        Status.values()[lista_resultados.getInt("status")],
                        lista_resultados.getTimestamp("data"),
                        lista_resultados.getDouble("valor_total"),
                        lista_resultados.getBoolean("veículos_terceiros"));
            }

            lista_resultados.close();
            comando.close();
        } catch (SQLException exceção_sql) {
            exceção_sql.printStackTrace();
            orçamento = null;
        }

        return orçamento;
    }
    
    public static Orçamento[] getVisões() {
        String sql = "SELECT sequencial, sinistro, seguradora, status, "
                + "valor_total FROM Orçamentos";
        ResultSet lista_resultados = null;
        ArrayList<Orçamento> visões = new ArrayList();

        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);
            lista_resultados = comando.executeQuery();

            while (lista_resultados.next()) {
                visões.add(new Orçamento(
                        lista_resultados.getInt("sequencial"),
                        Sinistro.buscarSinistro(
                                lista_resultados.getInt("sinistro")).getVisão(),
                        Seguradora.buscarSeguradora(
                                lista_resultados.getString("seguradora")).getVisão(),
                        Status.values()[lista_resultados.getInt("status")],
                        lista_resultados.getDouble("valor_total")));
            }

            lista_resultados.close();
            comando.close();
        } catch (SQLException exceção_sql) {
            exceção_sql.printStackTrace();
        }

        return visões.toArray(new Orçamento[visões.size()]);
    }  
    
    public static ArrayList<Orçamento> pesquisarOrçamentos(
            Boolean atendimento_24h,
            Peça.Marca marca,
            boolean para_todos,
            Sinistro.GrauMonta grau_monta,
            int prazo_garantia_mínimo,
            String cor,
            Timestamp data_mínima) {
        String sql = "SELECT O.sequencial, O.sinistro "
                + "FROM Orçamentos O, sinistros Si, seguradoras Seg "
                + "WHERE O.sinistro = Si.id AND O.seguradora = Seg.nome";

        if (atendimento_24h != null) {
            sql += " AND Seg.possui_atendimento_24h = ?";
        }
        if (grau_monta != null) {
            sql += " AND Si.grau_monta = ?";
        }
        if (data_mínima != null) {
            sql += " AND O.data >= ?";
        }

        sql += " ORDER BY O.sequencial";

        ResultSet lista_resultados = null;
        ArrayList<Orçamento> orçamentos_selecionados = new ArrayList();
        int índice = 0;

        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);

            if (atendimento_24h != null) {
                comando.setBoolean(++índice, atendimento_24h);
            }
            if (grau_monta != null) {
                comando.setInt(++índice, grau_monta.ordinal());
            }
            if (data_mínima != null) {
                comando.setTimestamp(++índice, data_mínima);
            }

            lista_resultados = comando.executeQuery();

            while (lista_resultados.next()) {
                int sinistro_id = lista_resultados.getInt("sinistro");
                Orçamento orçamento_pesquisado =
                        buscarOrçamento(lista_resultados.getInt("sequencial"));

                if (!peçasSinistroAtendemFiltros(
                        sinistro_id, marca, para_todos,
                        prazo_garantia_mínimo, cor)) {
                    continue;
                }

                orçamentos_selecionados.add(orçamento_pesquisado);
            }

            lista_resultados.close();
            comando.close();
        } catch (SQLException exceção_sql) {
            exceção_sql.printStackTrace();
        }

        return orçamentos_selecionados;
    }
    
    private static boolean peçasSinistroAtendemFiltros(
            int sinistro_id,
            Peça.Marca marca,
            boolean para_todos,
            int prazo_garantia_mínimo,
            String cor) {
        Peça[] peças_sinistro =
                PeçaSinistro.buscarPeçasPorSinistro(sinistro_id);
        int total_peças_não_atendem_filtros = 0;

        for (Peça visão_peça : peças_sinistro) {
            Peça peça = Peça.buscarPeça(visão_peça.getCódigo());
            boolean atende_filtros = true;

            if (para_todos && marca != null && peça.getMarca() != marca) {
                return false;
            }

            if (marca != null && peça.getMarca() != marca) {
                atende_filtros = false;
            }

            if (prazo_garantia_mínimo > -1
                    && (!(peça instanceof PeçaMecânica)
                    || ((PeçaMecânica) peça).getPrazoGarantia()
                            < prazo_garantia_mínimo)) {
                atende_filtros = false;
            }

            if (cor != null
                    && (!(peça instanceof PeçaAcessório)
                    || !cor.equals(((PeçaAcessório) peça).getCor()))) {
                atende_filtros = false;
            }

            if (!atende_filtros) {
                total_peças_não_atendem_filtros++;
            }
        }

        if (total_peças_não_atendem_filtros == 0) {
            return true;
        }
        if (total_peças_não_atendem_filtros == peças_sinistro.length) {
            return false;
        }
        return true;
    }
    
    private static boolean isOkPesquisaEmPeçasMecânicas(
            int sinistro_id, int prazo_garantia_mínimo) {
        boolean pesquisa_ok = false;
        String sql = "SELECT * FROM peças_sinistros PS, peça_mecânica PM "
                + "WHERE PS.sinistro_id = ? "
                + "AND PS.peça_código = PM.codigoId";
        if (prazo_garantia_mínimo > -1) {
            sql += " AND PM.prazo_garantia >= ?";
        }

        ResultSet lista_resultados = null;
        int índice = 1;

        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);
            comando.setInt(índice++, sinistro_id);

            if (prazo_garantia_mínimo > -1) {
                comando.setInt(índice, prazo_garantia_mínimo);
            }

            lista_resultados = comando.executeQuery();
            while (lista_resultados.next()) {
                pesquisa_ok = true;
            }

            lista_resultados.close();
            comando.close();
        } catch (SQLException exceção_sql) {
            exceção_sql.printStackTrace();
        }

        return pesquisa_ok;
    }
    
    public String toString() {
        return "[" + sequencial + "] " + sinistro.getSegurado()
                + " {" + sinistro.getGrauMonta() + "} - "
                + seguradora.getNome() + " {" + seguradora.getCidade()
                + "} - " + status + " {" + formatarMoeda(valor_total) + "}";
    }

    private static String formatarMoeda(double valor) {
        return NumberFormat.getCurrencyInstance(new Locale("pt", "BR"))
                .format(valor);
    }

    public String toStringFull() {
        StringBuilder str = new StringBuilder();
        str.append(seguradora.getNome())
                .append(" [").append(textoOuVazio(seguradora.getCidade()))
                .append("] - Cobertura Percentual: ")
                .append(NumberFormat.getNumberInstance(new Locale("pt", "BR"))
                        .format(seguradora.getCoberturaPercentual()))
                .append("%");

        if (seguradora.getPossuiAtendimento24h()) {
            str.append(" - Atendimento 24h");
        }

        str.append(" - Pagamento Preferencial: ")
                .append(seguradora.getFormaPagamentoPreferencial());

        str.append(" -- ")
                .append(sinistro.getSegurado())
                .append(" {").append(sinistro.getGrauMonta()).append("} - ")
                .append(textoOuVazio(sinistro.getCidade()))
                .append(" - ").append(textoOuVazio(sinistro.getTelefone()));

        if (sinistro.getPerdaTotal()) {
            str.append(" - Perda Total");
        }

        Peça[] visões_peças =
                PeçaSinistro.buscarPeçasPorSinistro(sinistro.getId());
        for (Peça visão_peça : visões_peças) {
            Peça peça = Peça.buscarPeça(visão_peça.getCódigo());
            if (peça == null) {
                continue;
            }

            str.append("\n\t-- ");
            if (peça instanceof PeçaMecânica) {
                PeçaMecânica mecânica = (PeçaMecânica) peça;
                str.append("Mecânica - ").append(peça.getNome())
                        .append(" [").append(peça.getMarca()).append("] - ")
                        .append(formatarMoeda(peça.getPreço()));
                if (peça.isSobEncomenda()) {
                    str.append(" - Sob encomenda");
                }
                if (mecânica.getPrazoGarantia() >= 0) {
                    str.append(" - Prazo de garantia: ")
                            .append(mecânica.getPrazoGarantia()).append(" dias");
                }
                if (mecânica.isMecânicoPróprio()) {
                    str.append(" - Mecânico próprio");
                }
            } else if (peça instanceof PeçaAcessório) {
                PeçaAcessório acessório = (PeçaAcessório) peça;
                str.append("Acessório - ").append(peça.getNome())
                        .append(" [").append(peça.getMarca()).append("] - ")
                        .append(formatarMoeda(peça.getPreço()));
                if (peça.isSobEncomenda()) {
                    str.append(" - Sob encomenda");
                }
                if (acessório.getCor() != null
                        && !acessório.getCor().isEmpty()) {
                    str.append(" - Cor: ").append(acessório.getCor());
                }
                if (acessório.isFunileiroPróprio()) {
                    str.append(" - Funileiro próprio");
                }
            }
        }

        str.append("\n\tStatus: ").append(status)
                .append(" - ").append(formatarMoeda(valor_total))
                .append(" - ")
                .append(data == null ? "" : formatarDataHora(data.toString()));
        if (veículos_terceiros) {
            str.append(" - Carro de terceiro");
        }

        return str.toString();
    }

    private static String textoOuVazio(String texto) {
        return texto == null ? "" : texto;
    }
    
        public static int últimoSequencial() {
        String sql = "SELECT MAX(sequencial) FROM Orçamentos";
        ResultSet lista_resultados = null;
        int sequencial = 0;

        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);
            lista_resultados = comando.executeQuery();

            while (lista_resultados.next()) {
                sequencial = lista_resultados.getInt(1);
            }

            lista_resultados.close();
            comando.close();
        } catch (SQLException exceção_sql) {
            exceção_sql.printStackTrace();
        }

        return sequencial;
    }
    
    
}
