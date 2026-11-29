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
                getCódigo(), getNome(), getMarca(),
                categoria_mecânica, prazo_garantia, mecânico_próprio);
    }
    
    public PeçaMecânica(int código, String nome, Peça.Marca marca,
            CategoriaMecânica categoria, int prazo, boolean mecânicoPróprio) {
        super(código, nome, marca, 0, false);
        this.categoria_mecânica = categoria;
        this.prazo_garantia = prazo;
        this.mecânico_próprio = mecânicoPróprio;
    }

    public String toStringFull() {
        String str = super.toStringFull() + " - Peça Mecânica: "
                + categoria_mecânica + ", garantia: "
                + prazo_garantia + " dias";

        if (mecânico_próprio) {
            str += " - Mecânico próprio";
        }

        return str;
    }
    
    public String toString() {
        return "[" + getCódigo() + "] Mecânica: "
                + getNome() + " [" + getMarca() + "]";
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
