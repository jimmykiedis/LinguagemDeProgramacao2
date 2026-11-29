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

/**
 *
 * @author jimmy
 */
public class PeçaSinistro {
    
    private Peça peça;
    private Sinistro sinistro;
    
    public static Peça[] buscarPeçasPorSinistro(int sinistro_id) {
        String sql = "SELECT peça_codigo FROM peças_sinistros WHERE sinistro_id = ?";
        ResultSet lista_resultados = null;
        ArrayList<Peça> visões = new ArrayList();

        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);
            comando.setInt(1, sinistro_id);
            lista_resultados = comando.executeQuery();

            while (lista_resultados.next()) {
                Peça peça = Peça.buscarPeça(
                        lista_resultados.getInt("peça_codigo"));
                if (peça != null) visões.add(peça.getVisão());
            }

            lista_resultados.close();
            comando.close();
        } catch (SQLException exceção_sql) {
            exceção_sql.printStackTrace();
        }

        return visões.toArray(new Peça[visões.size()]);
    }
    
    public static boolean existePeçasSinistros(
            int chave_peca, int chave_sinistro) {
        String sql = "SELECT peça_codigo FROM peças_sinistros "
                + "WHERE peça_codigo = ? AND sinistro_id = ?";
        ResultSet lista_resultados = null;
        boolean existe = false;

        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);
            comando.setInt(1, chave_peca);
            comando.setInt(2, chave_sinistro);
            lista_resultados = comando.executeQuery();

            while (lista_resultados.next()) existe = true;

            lista_resultados.close();
            comando.close();
        } catch (SQLException exceção_sql) {
            exceção_sql.printStackTrace();
        }

        return existe;
    }
    
    public static String inserirPeçasSinistros(Peça peça, Sinistro sinistro) {
        String sql = "INSERT INTO peças_sinistros "
                + "(peça_codigo, sinistro_id) VALUES (?, ?)";

        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);
            comando.setInt(1, peça.getCódigo());
            comando.setInt(2, sinistro.getId());
            comando.executeUpdate();
            comando.close();
            return null;
        } catch (SQLException exceção_sql) {
            exceção_sql.printStackTrace();
            return "Erro na inserção da peça no sinistro no BD";
        }
    }
    
    public static String removerPeçasSinistros(Peça peça, Sinistro sinistro) {
        String sql = "DELETE FROM peças_sinistros "
                + "WHERE peça_codigo = ? AND sinistro_id = ?";

        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);
            comando.setInt(1, peça.getCódigo());
            comando.setInt(2, sinistro.getId());
            comando.executeUpdate();
            comando.close();
            return null;
        } catch (SQLException exceção_sql) {
            exceção_sql.printStackTrace();
            return "Erro na remoção da peça do sinistro no BD";
        }
    }
    
}
