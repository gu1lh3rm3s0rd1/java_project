/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.projetoapostasfutebol.model;

/**
 *
 * @author gsord
 */
// classe para representar uma aposta, com uma partida, o numero de gols previstos para o time da casa e o numero de gols previstos para o time visitante, e um metodo para calcular os pontos da aposta com base no resultado real da partida, garantindo que as informacoes sejam consistentes e que o sistema funcione de forma organizada
public class Aposta extends ApostaBase {


    // construtor da aposta, para inicializar a partida e os gols previstos, garantindo que as informacoes sejam consistentes e que o sistema funcione de forma organizada
    public Aposta(Partida partida, int golsCasa, int golsFora) {
        super(partida, golsCasa, golsFora); 
    }


    // método para calcular os pontos da aposta com base no resultado real da partida, comparando os gols previstos com os gols reais, e atribuindo pontos de acordo com a acuracia da previsão, garantindo que as informacoes sejam consistentes e que o sistema funcione de forma organizada
    @Override
    public int calcularPontos(int realCasa, int realFora) {

        // 10 pontos para acerto exato do placar, 5 pontos para acerto do resultado (vitoria do mandante, empate ou vitoria do visitante), e 0 pontos para erro, garantindo que as informacoes sejam consistentes e que o sistema funcione de forma organizada
        if (golsCasa == realCasa && golsFora == realFora) {
            return 10;
        }


        // comparação do resultado previsto com o resultado real, para determinar se a previsão foi correta, e atribuição de pontos de acordo, garantindo que as informacoes sejam consistentes e que o sistema funcione de forma organizada
        if ((golsCasa > golsFora && realCasa > realFora) ||
            (golsCasa < golsFora && realCasa < realFora) ||
            (golsCasa == golsFora && realCasa == realFora)) {
            return 5;
        }

        return 0;
    }
    

    // getters para a partida, os gols previstos e o resultado previsto da aposta, para permitir o acesso as informacoes de forma controlada, garantindo que as informacoes sejam consistentes e que o sistema funcione de forma organizada
    public Partida getPartida() {
        return partida;
    }

    public int getGolsCasa() {
        return golsCasa;
    }

    public int getGolsFora() {
        return golsFora;
    }

    public ResultadoPartida getResultadoPrevisto() {
        return ResultadoPartida.fromPlacar(golsCasa, golsFora);
    }
}