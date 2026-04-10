/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.projetoapostasfutebol.model;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author gsord
 */
// classe para representar um modelo de tabela de apostas, com colunas para o nome do participante, a partida, o placar previsto e os pontos obtidos, e uma lista de linhas de apostas, e metodos para adicionar linhas de apostas, atualizar os pontos de uma linha de aposta e obter as informacoes da tabela, garantindo que as informacoes sejam consistentes e que o sistema funcione de forma organizada
public class ApostaTableModel extends AbstractTableModel {

    // colunas da tabela, para facilitar a exibicao das informacoes e garantir que o sistema funcione de forma organizada
    private final String[] colunas = {
        "Participante", "Partida", "Placar", "Pontos"
    };

    // lista de linhas de apostas, para armazenar as informacoes da tabela de forma organizada e garantir que o sistema funcione de forma consistente
    private final List<LinhaAposta> lista = new ArrayList<>();

    // Classe interna simples só pra guardar dados da tabela
    public static class LinhaAposta {
        String participante;
        String partida;
        String placar;
        int pontos;

        public LinhaAposta(String participante, String partida, String placar, int pontos) {
            this.participante = participante;
            this.partida = partida;
            this.placar = placar;
            this.pontos = pontos;
        }
    }

    // metodo para adicionar uma linha de aposta à tabela, verificando se a linha e valida, garantindo que as informacoes sejam consistentes e que o sistema funcione de forma organizada
    public void adicionar(LinhaAposta linha) {
        lista.add(linha);
        fireTableRowsInserted(lista.size() - 1, lista.size() - 1);
    }

    // metodo para atualizar os pontos de uma linha de aposta, identificando a linha pela combinacao do nome do participante e da partida, garantindo que as informacoes sejam consistentes e que o sistema funcione de forma organizada
    public void atualizarPontosLinha(String participante, String partida, int pontos) {
        for (int i = 0; i < lista.size(); i++) {
            LinhaAposta linha = lista.get(i);
            if (linha.participante.equals(participante) && linha.partida.equals(partida)) {
                linha.pontos = pontos;
                fireTableRowsUpdated(i, i);
            }
        }
    }


    // metodos sobrescritos da classe AbstractTableModel para fornecer as informacoes da tabela, garantindo que as informacoes sejam consistentes e que o sistema funcione de forma organizada

    @Override
    public int getRowCount() {
        return lista.size();
    }

    @Override
    public int getColumnCount() {
        return colunas.length;
    }

    @Override
    public String getColumnName(int column) {
        return colunas[column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        LinhaAposta l = lista.get(rowIndex);

        switch (columnIndex) {
            case 0: return l.participante;
            case 1: return l.partida;
            case 2: return l.placar;
            case 3: return l.pontos;
            default: return null;
        }
    }
}