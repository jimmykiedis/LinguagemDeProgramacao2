/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entidades;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import persistência.BD;
import java.util.ArrayList;

/**
 *
 * @author jimmy
 */
public class Peça {
    public enum Marca {
    original, genuína, OEM
    }

    private int código;
    private String nome;
    private Marca marca;
    private double preço;
    private boolean sob_encomenda;

    public String getNome() {
        return nome;
    }
        
    public Marca getMarca() {
        return marca;
    }
    
    public double getPreço() {
        return preço;
    }   
    
    public boolean isSobEncomenda() {
        return sob_encomenda;
    }
    
    public Peça(int código, String nome, Marca marca, double preço,
            boolean sob_encomenda) {
        this.código = código;
        this.nome = nome;
        this.marca = marca;
        this.preço = preço;
        this.sob_encomenda = sob_encomenda;
    }

    public Peça(int código, String nome) {
        this.código = código;
        this.nome = nome;
    }
    
    public int getCódigo() {
        return código;
    }
    
    public String toStringFull() {
        return código + " - " + nome + " [" + marca + "]"
                + " - preço: " + preço
                + " - sob encomenda: "
                + (sob_encomenda ? "sim" : "não");
    }

    public static Peça[] getVisões() {
        String sql = "SELECT código FROM peças";
        ArrayList<Peça> visões = new ArrayList<>();

        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);
            ResultSet lista_resultados = comando.executeQuery();

            while (lista_resultados.next()) {
                Peça peça = buscarPeça(lista_resultados.getInt("código"));

                if (peça != null) {
                    visões.add(peça.getVisão());
                }
            }

            lista_resultados.close();
            comando.close();
        } catch (SQLException exceção_sql) {
            exceção_sql.printStackTrace();
        }

        return visões.toArray(new Peça[visões.size()]);
    }
    
    public Peça getVisão() {
        return new Peça(código, nome);
    }
    
    public static Peça buscarPeça(int código) {
        String sql = "SELECT nome, marca, preço, sob_encomenda "
                + "FROM peças WHERE código = ?";

        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);
            comando.setInt(1, código);
            ResultSet lista_resultados = comando.executeQuery();

            if (!lista_resultados.next()) {
                lista_resultados.close();
                comando.close();
                return null;
            }

            String nome = lista_resultados.getString("nome");

            int índice_marca = lista_resultados.getInt("marca");
            Marca marca = lista_resultados.wasNull()
                    ? null
                    : Marca.values()[índice_marca];

            double preço = lista_resultados.getDouble("preço");
            boolean sob_encomenda =
                    lista_resultados.getBoolean("sob_encomenda");

            lista_resultados.close();
            comando.close();

            sql = "SELECT categoria_mecânica, prazo_garantia, mecânico_próprio "
                    + "FROM peça_mecânica WHERE código = ?";
            comando = BD.conexão.prepareStatement(sql);
            comando.setInt(1, código);
            lista_resultados = comando.executeQuery();

            if (lista_resultados.next()) {
                PeçaMecânica.CategoriaMecânica categoria =
                        PeçaMecânica.CategoriaMecânica.values()[
                                lista_resultados.getInt("categoria_mecânica")];

                int prazo = lista_resultados.getInt("prazo_garantia");
                if (lista_resultados.wasNull()) {
                    prazo = -1;
                }

                boolean mecânico_próprio =
                        lista_resultados.getBoolean("mecânico_próprio");

                lista_resultados.close();
                comando.close();

                return new PeçaMecânica(
                        código, nome, marca, preço, sob_encomenda,
                        categoria, prazo, mecânico_próprio);
            }

            lista_resultados.close();
            comando.close();

            sql = "SELECT categoria_acessório, cor, funileiro_próprio "
                    + "FROM peça_acessórios WHERE código = ?";
            comando = BD.conexão.prepareStatement(sql);
            comando.setInt(1, código);
            lista_resultados = comando.executeQuery();

            if (lista_resultados.next()) {
                PeçaAcessório.CategoriaAcessório categoria =
                        PeçaAcessório.CategoriaAcessório.values()[
                                lista_resultados.getInt("categoria_acessório")];

                String cor = lista_resultados.getString("cor");
                boolean funileiro_próprio =
                        lista_resultados.getBoolean("funileiro_próprio");

                lista_resultados.close();
                comando.close();

                return new PeçaAcessório(
                        código, nome, marca, preço, sob_encomenda,
                        categoria, cor, funileiro_próprio);
            }

            lista_resultados.close();
            comando.close();

        } catch (SQLException exceção_sql) {
            exceção_sql.printStackTrace();
        }

        return null;
    }

    public static String inserirPeça(Peça peça) {
        if (!(peça instanceof PeçaMecânica)
                && !(peça instanceof PeçaAcessório)) {
            return "Tipo de peça não informado";
        }

        String sql = "INSERT INTO peças "
                + "(código, nome, marca, preço, sob_encomenda) "
                + "VALUES (?, ?, ?, ?, ?)";

        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);
            comando.setInt(1, peça.código);
            comando.setString(2, peça.nome);
            comando.setInt(3, peça.marca.ordinal());
            comando.setDouble(4, peça.preço);
            comando.setBoolean(5, peça.sob_encomenda);
            comando.executeUpdate();
            comando.close();
        } catch (SQLException exceção_sql) {
            exceção_sql.printStackTrace();
            return "Erro na inserção da peça no BD";
        }

        if (peça instanceof PeçaMecânica) {
            PeçaMecânica mecânica = (PeçaMecânica) peça;
            sql = "INSERT INTO peça_mecânica "
                    + "(categoria_mecânica, prazo_garantia, mecânico_próprio, código) "
                    + "VALUES (?, ?, ?, ?)";

            try {
                PreparedStatement comando = BD.conexão.prepareStatement(sql);
                comando.setInt(1, mecânica.getCategoriaMecânica().ordinal());

                if (mecânica.getPrazoGarantia() < 0) {
                    comando.setNull(2, java.sql.Types.INTEGER);
                } else {
                    comando.setInt(2, mecânica.getPrazoGarantia());
                }

                comando.setBoolean(3, mecânica.isMecânicoPróprio());
                comando.setInt(4, mecânica.getCódigo());
                comando.executeUpdate();
                comando.close();
            } catch (SQLException exceção_sql) {
                exceção_sql.printStackTrace();
                return "Erro na inserção da peça mecânica no BD";
            }

        } else {
            PeçaAcessório acessório = (PeçaAcessório) peça;
            sql = "INSERT INTO peça_acessórios "
                    + "(categoria_acessório, cor, funileiro_próprio, código) "
                    + "VALUES (?, ?, ?, ?)";

            try {
                PreparedStatement comando = BD.conexão.prepareStatement(sql);
                comando.setInt(1, acessório.getCategoriaAcessório().ordinal());
                comando.setString(2, acessório.getCor());
                comando.setBoolean(3, acessório.isFunileiroPróprio());
                comando.setInt(4, acessório.getCódigo());
                comando.executeUpdate();
                comando.close();
            } catch (SQLException exceção_sql) {
                exceção_sql.printStackTrace();
                return "Erro na inserção da peça acessório no BD";
            }
        }

        return null;
    }

    public static String alterarPeça(Peça peça) {
        if (!(peça instanceof PeçaMecânica)
                && !(peça instanceof PeçaAcessório)) {
            return "Tipo de peça não informado";
        }

        String sql = "UPDATE peças "
                + "SET nome = ?, marca = ?, preço = ?, sob_encomenda = ? "
                + "WHERE código = ?";

        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);
            comando.setString(1, peça.nome);
            comando.setInt(2, peça.marca.ordinal());
            comando.setDouble(3, peça.preço);
            comando.setBoolean(4, peça.sob_encomenda);
            comando.setInt(5, peça.código);
            comando.executeUpdate();
            comando.close();
        } catch (SQLException exceção_sql) {
            exceção_sql.printStackTrace();
            return "Erro na alteração da peça no BD";
        }

        if (peça instanceof PeçaMecânica) {
            PeçaMecânica mecânica = (PeçaMecânica) peça;

            sql = "UPDATE peça_mecânica "
                    + "SET categoria_mecânica = ?, prazo_garantia = ?, "
                    + "mecânico_próprio = ? WHERE código = ?";

            try {
                PreparedStatement comando = BD.conexão.prepareStatement(sql);
                comando.setInt(1, mecânica.getCategoriaMecânica().ordinal());

                if (mecânica.getPrazoGarantia() < 0) {
                    comando.setNull(2, java.sql.Types.INTEGER);
                } else {
                    comando.setInt(2, mecânica.getPrazoGarantia());
                }

                comando.setBoolean(3, mecânica.isMecânicoPróprio());
                comando.setInt(4, mecânica.getCódigo());
                comando.executeUpdate();
                comando.close();
            } catch (SQLException exceção_sql) {
                exceção_sql.printStackTrace();
                return "Erro na alteração da peça mecânica no BD";
            }

        } else {
            PeçaAcessório acessório = (PeçaAcessório) peça;

            sql = "UPDATE peça_acessórios "
                    + "SET categoria_acessório = ?, cor = ?, "
                    + "funileiro_próprio = ? WHERE código = ?";

            try {
                PreparedStatement comando = BD.conexão.prepareStatement(sql);
                comando.setInt(1, acessório.getCategoriaAcessório().ordinal());
                comando.setString(2, acessório.getCor());
                comando.setBoolean(3, acessório.isFunileiroPróprio());
                comando.setInt(4, acessório.getCódigo());
                comando.executeUpdate();
                comando.close();
            } catch (SQLException exceção_sql) {
                exceção_sql.printStackTrace();
                return "Erro na alteração da peça acessório no BD";
            }
        }

        return null;
    }
    
    public static String removerPeça(int código) {
        String sql = "DELETE FROM peça_mecânica WHERE código = ?";

        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);
            comando.setInt(1, código);
            comando.executeUpdate();
            comando.close();
        } catch (SQLException exceção_sql) {
            exceção_sql.printStackTrace();
            return "Erro na remoção da peça mecânica no BD";
        }

        sql = "DELETE FROM peça_acessórios WHERE código = ?";

        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);
            comando.setInt(1, código);
            comando.executeUpdate();
            comando.close();
        } catch (SQLException exceção_sql) {
            exceção_sql.printStackTrace();
            return "Erro na remoção da peça acessório no BD";
        }

        sql = "DELETE FROM peças WHERE código = ?";

        try {
            PreparedStatement comando = BD.conexão.prepareStatement(sql);
            comando.setInt(1, código);
            comando.executeUpdate();
            comando.close();
            return null;
        } catch (SQLException exceção_sql) {
            exceção_sql.printStackTrace();
            return "Erro na remoção da peça no BD";
        }
    } 
}
