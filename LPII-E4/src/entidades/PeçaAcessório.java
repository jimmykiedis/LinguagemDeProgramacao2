/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entidades;

/**
 *
 * @author jimmy
 */
public class PeçaAcessório extends Peça {

    public enum CategoriaAcessório {
        carroceria, farol_lanterna, parabrisas_vigia, painel,
        pedal, assento, assoalho
    }

    private CategoriaAcessório categoria_acessório;
    private String cor;
    private boolean funileiro_próprio;

    public PeçaAcessório(int código, String nome, Peça.Marca marca,
            double preço, boolean sob_encomenda,
            CategoriaAcessório categoria, String cor, boolean funileiroPróprio) {
        super(código, nome, marca, preço, sob_encomenda);
        this.categoria_acessório = categoria;
        this.cor = cor;
        this.funileiro_próprio = funileiroPróprio;
    }

    public PeçaAcessório getVisão() {
        return new PeçaAcessório(
                getCódigo(), getNome(),
                categoria_acessório, cor, funileiro_próprio);
    }

    public PeçaAcessório(int código, String nome,
            CategoriaAcessório categoria, String cor, boolean funileiroPróprio) {
        super(código, nome);
        this.categoria_acessório = categoria;
        this.cor = cor;
        this.funileiro_próprio = funileiroPróprio;
    }

    public String toString() {
        return "[" + getCódigo() + "] " + getNome()
                + " - Peça Acessório: " + categoria_acessório
                + ", cor: " + (cor == null ? "" : cor)
                + ", funileiro próprio: "
                + (funileiro_próprio ? "sim" : "não");
    }

    public CategoriaAcessório getCategoriaAcessório() {
        return categoria_acessório;
    }

    public String getCor() {
        return cor;
    }

    public boolean isFunileiroPróprio() {
        return funileiro_próprio;
    }
}
