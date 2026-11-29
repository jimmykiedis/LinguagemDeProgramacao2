/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controles;

import entidades.Orçamento;
import interfaces.JanelaCadastroOrçamentos;

/**
 *
 * @author jimmy
 */
public class ControladorCadastroOrçamentos {
    
    public String inserirOrçamento(Orçamento orçamento) {
        if (!Orçamento.existeOrçamento(
                orçamento.getSinistro().getId(),
                orçamento.getSeguradora().getNome())) {
            return Orçamento.inserirOrçamento(orçamento);
        } else {
            return "Orçamento já cadastrado";
        }
    }
    
    public String alterarOrçamento(Orçamento orçamento_informado) {
        Orçamento orçamento_cadastrado =
                Orçamento.buscarOrçamento(orçamento_informado.getSequencial());

        if (orçamento_cadastrado != null
                && orçamento_informado.getSinistro().getId()
                        == orçamento_cadastrado.getSinistro().getId()
                && orçamento_informado.getSeguradora().getNome().equals(
                        orçamento_cadastrado.getSeguradora().getNome())) {
            return Orçamento.alterarOrçamento(orçamento_informado);
        } else {
            return "Alteração não permitida: chave do sinistro e/ou "
                    + "da seguradora foram alteradas";
        }
    }
    
    public String removerOrçamento(int sequencial) {
        if (Orçamento.existeOrçamento(sequencial)) {
            return Orçamento.removerOrçamento(sequencial);
        } else {
            return "Sequencial não corresponde a nenhum orçamento cadastrado";
        }
    }
    
    public ControladorCadastroOrçamentos() {
        new JanelaCadastroOrçamentos(this).setVisible(true);
    }
    
}
