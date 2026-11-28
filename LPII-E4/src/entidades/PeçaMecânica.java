/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entidades;

/**
 *
 * @author jimmy
 */
public class PeçaMecânica extends Peça {

    public enum CategoriaMecânica {
        motor, transmissão, arrefecimento, suspensão, direção
    }

    private CategoriaMecânica categoria_mecânica;
    private int prazo_garantia;
    private boolean mecânico_próprio;

    public PeçaMecânica(int código, String nome, Peça.Marca marca,
            double preço, boolean sob_encomenda,
            CategoriaMecânica categoria, int prazo, boolean mecânicoPróprio) {
        super(código, nome, marca, preço, sob_encomenda);
        this.categoria_mecânica = categoria;
        this.prazo_garantia = prazo;
        this.mecânico_próprio = mecânicoPróprio;
    }

    public PeçaMecânica getVisão() {
        return new PeçaMecânica(
                getCódigo(), getNome(),
                categoria_mecânica, prazo_garantia, mecânico_próprio);
    }
    
    public PeçaMecânica(int código, String nome,
            CategoriaMecânica categoria, int prazo, boolean mecânicoPróprio) {
        super(código, nome);
        this.categoria_mecânica = categoria;
        this.prazo_garantia = prazo;
        this.mecânico_próprio = mecânicoPróprio;
    }

    public String toString() {
        return "[" + getCódigo() + "] " + getNome()
                + " - Peça Mecânica: " + categoria_mecânica
                + ", garantia: " + prazo_garantia + " dias"
                + ", mecânico próprio: " + (mecânico_próprio ? "sim" : "não");
    }
    
    public CategoriaMecânica getCategoriaMecânica() {
        return categoria_mecânica;
    }

    public int getPrazoGarantia() {
        return prazo_garantia;
    }

    public boolean isMecânicoPróprio() {
        return mecânico_próprio;
    }
}
