/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controles;

import entidades.Peça;
import entidades.PeçaSinistro;
import entidades.Sinistro;
import interfaces.JanelaCadastroPeçasSinistros;
import interfaces.JanelaCadastroSinistros;

/**
 *
 * @author jimmy
 */
public class ControladorCadastroPeçasSinistros {
    
    public ControladorCadastroPeçasSinistros(
            JanelaCadastroSinistros janela_cadastro_sinistros,
            int id_sinistro) {
        new JanelaCadastroPeçasSinistros(
                this, janela_cadastro_sinistros, id_sinistro)
                .setVisible(true);
    }
    
    public String inserirPeçasSinistros(Peça peça, Sinistro sinistro) {
        boolean existe_peca_sinistro =
                PeçaSinistro.existePeçasSinistros(
                        peça.getCódigo(), sinistro.getId());

        if (!existe_peca_sinistro)
            return PeçaSinistro.inserirPeçasSinistros(peça, sinistro);
        else
            return "Peça já associada ao sinistro";
    }
    
    public String removerPeçasSinistros(Peça peça, Sinistro sinistro) {
        boolean existe_peca_sinistro =
                PeçaSinistro.existePeçasSinistros(
                        peça.getCódigo(), sinistro.getId());

        if (existe_peca_sinistro)
            return PeçaSinistro.removerPeçasSinistros(peça, sinistro);
        else
            return "Peça não está associada ao sinistro";
    }
    
}


