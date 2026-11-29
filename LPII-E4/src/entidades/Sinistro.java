/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entidades;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import persistência.BD;
import java.sql.Statement;

/**
 *
 * @author jimmy
 */
public class Sinistro {
    
    public enum GrauMonta {
    pequena, media, grande
}
    private int id;
    private String segurado;
    private String telefone;
    private String cidade;
    private GrauMonta grau_monta;
    private boolean perda_total;

    public int getId() {
        return id;
    }

    public String getSegurado() {
        return segurado;
    }

    public String getTelefone() {
        return telefone;
    }

    public String getCidade() {
        return cidade;
    }

    public GrauMonta getGrauMonta() {
        return grau_monta;
    }

    public boolean getPerdaTotal() {
        return perda_total;
    }
    
    public Sinistro(int id, String segurado) {
        this.id = id;
        this.segurado = segurado;
    }

    public Sinistro(
            int id, String segurado, String cidade, GrauMonta grau_monta) {
        this.id = id;
        this.segurado = segurado;
        this.cidade = cidade;
        this.grau_monta = grau_monta;
    }

    public Sinistro getVisão() {
        return new Sinistro(id, segurado, cidade, grau_monta);
    }
    
    public String toStringFull() {
        return id + " - " + segurado + " - " + telefone
                + " - " + cidade + " [" + grau_monta
                + "] - " + perda_total;
    }

    public String toString() {
        String str = "[#" + id + "] " + segurado;
        if (cidade != null && !cidade.isEmpty()) {
            str += " - " + cidade;
        }
        if (grau_monta != null) {
            str += " (" + grau_monta + ")";
        }
        return str;
    }
    
    public void setSegurado(String segurado) {
        this.segurado = segurado;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public void setGrauMonta(GrauMonta grau_monta) {
        this.grau_monta = grau_monta;
    }

    public Sinistro(int id, String segurado, String telefone, String cidade,
            GrauMonta grau_monta, boolean perda_total) {
        this.id = id;
        this.segurado = segurado;
        this.telefone = telefone;
        this.cidade = cidade;
        this.grau_monta = grau_monta;
        this.perda_total = perda_total;
    }

    public Sinistro(String segurado, String telefone, String cidade,
            GrauMonta grau_monta, boolean perda_total) {
        this(0, segurado, telefone, cidade, grau_monta, perda_total);
    }
    
    public static String alterarSinistro(Sinistro sinistro) {
        String sql = "UPDATE sinistros SET segurado = ?, telefone = ?, "
                + "cidade = ?, grau_monta = ?, perda_total = ? WHERE id = ?";
        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);
            comando.setString(1, sinistro.getSegurado());
            comando.setString(2, sinistro.getTelefone());
            comando.setString(3, sinistro.getCidade());
            comando.setInt(4, sinistro.getGrauMonta().ordinal());
            comando.setBoolean(5, sinistro.getPerdaTotal());
            comando.setInt(6, sinistro.getId());
            comando.executeUpdate();
            comando.close();
            return null;
        } catch (SQLException exceção_sql) {
            exceção_sql.printStackTrace();
            return "Erro na Alteração do Sinistro no BD";
        }
    }
    
    public static Sinistro buscarSinistro(int id) {
        String sql = "SELECT * FROM sinistros WHERE id = ?";
        ResultSet lista_resultados = null;
        Sinistro sinistro = null;

        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);
            comando.setInt(1, id);
            lista_resultados = comando.executeQuery();

            while (lista_resultados.next()) {
                sinistro = new Sinistro(
                        id,
                        lista_resultados.getString("segurado"),
                        lista_resultados.getString("telefone"),
                        lista_resultados.getString("cidade"),
                        GrauMonta.values()[lista_resultados.getInt("grau_monta")],
                        lista_resultados.getBoolean("perda_total"));
            }

            lista_resultados.close();
            comando.close();
        } catch (SQLException exceção_sql) {
            exceção_sql.printStackTrace();
            sinistro = null;
        }

        return sinistro;
    }
    
    public static String inserirSinistro(Sinistro sinistro) {
        String sql = "INSERT INTO sinistros "
                + "(segurado, telefone, cidade, grau_monta, perda_total) "
                + "VALUES (?,?,?,?,?)";
        try {
            PreparedStatement comando = BD.conexão.prepareStatement(
                    sql, Statement.RETURN_GENERATED_KEYS);
            comando.setString(1, sinistro.getSegurado());
            comando.setString(2, sinistro.getTelefone());
            comando.setString(3, sinistro.getCidade());
            comando.setInt(4, sinistro.getGrauMonta().ordinal());
            comando.setBoolean(5, sinistro.getPerdaTotal());
            comando.executeUpdate();
            ResultSet chaves_geradas = comando.getGeneratedKeys();
            if (chaves_geradas.next())
                sinistro.id = chaves_geradas.getInt(1);
            chaves_geradas.close();
            comando.close();
            return null;
        } catch (SQLException exceção_sql) {
            exceção_sql.printStackTrace();
            return "Erro na Inserção do Sinistro no BD";
        }
    }
    
    public static String removerSinistro(int id) {
        String sql = "DELETE FROM sinistros WHERE id = ?";
        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);
            comando.setInt(1, id);
            comando.executeUpdate();
            comando.close();
            return null;
        } catch (SQLException exceção_sql) {
            exceção_sql.printStackTrace();
            return "Erro na Remoção do Sinistro no BD";
        }
    }
    
    public static Sinistro[] getVisões() {
        String sql = "SELECT id, segurado, cidade, grau_monta FROM sinistros";
        ResultSet lista_resultados = null;
        ArrayList<Sinistro> visões = new ArrayList();

        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);
            lista_resultados = comando.executeQuery();

            while (lista_resultados.next()) {
                int id = lista_resultados.getInt("id");
                String segurado = lista_resultados.getString("segurado");
                String cidade = lista_resultados.getString("cidade");
                int índice_grau_monta = lista_resultados.getInt("grau_monta");
                GrauMonta grau_monta = lista_resultados.wasNull()
                        ? null : GrauMonta.values()[índice_grau_monta];
                visões.add(new Sinistro(
                        id, segurado, cidade, grau_monta));
            }

            lista_resultados.close();
            comando.close();
        } catch (SQLException exceção_sql) {
            exceção_sql.printStackTrace();
        }

        return visões.toArray(new Sinistro[visões.size()]);
    }
}
