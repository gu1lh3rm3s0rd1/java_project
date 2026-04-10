/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.projetoapostasfutebol.model;

/**
 *
 * @author gsord
 */
// enum para representar o resultado de uma partida, com as opcoes de vitoria do mandante, empate e vitoria do visitante, e um metodo para determinar o resultado a partir do placar da partida, garantindo que as informacoes sejam consistentes e que o sistema funcione de forma organizada
public enum ResultadoPartida {
    VITORIA_CASA("Vitoria do mandante"),
    EMPATE("Empate"),
    VITORIA_FORA("Vitoria do visitante");

    // descricao do resultado, para facilitar a exibicao das informacoes e garantir que o sistema funcione de forma organizada
    private final String descricao;


    // construtor do enum, para inicializar a descricao do resultado, garantindo que as informacoes sejam consistentes e que o sistema funcione de forma organizada
    ResultadoPartida(String descricao) {
        this.descricao = descricao;
    }

    // metodo para determinar o resultado de uma partida a partir do placar, comparando os gols do mandante e do visitante, e retornando o resultado correspondente, garantindo que as informacoes sejam consistentes e que o sistema funcione de forma organizada
    public static ResultadoPartida fromPlacar(int golsCasa, int golsFora) {
        if (golsCasa > golsFora) {
            return VITORIA_CASA;
        }
        if (golsCasa < golsFora) {
            return VITORIA_FORA;
        }

        return EMPATE;
    }

    // metodo para obter a descricao do resultado, para facilitar a exibicao das informacoes e garantir que o sistema funcione de forma organizada
    public String getDescricao() {
        return descricao;
    }
}