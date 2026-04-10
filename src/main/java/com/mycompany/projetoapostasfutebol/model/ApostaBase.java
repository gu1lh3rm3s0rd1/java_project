/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.projetoapostasfutebol.model;

/**
 *
 * @author gsord
 */
// classe abstrata para representar uma aposta, com uma partida, o numero de gols previstos para o time da casa e o numero de gols previstos para o time visitante, e um metodo abstrato para calcular os pontos da aposta com base no resultado real da partida, garantindo que as informacoes sejam consistentes e que o sistema funcione de forma organizada
public abstract class ApostaBase {
    

    // atributos da aposta, incluindo a partida, o numero de gols previstos para o time da casa e o numero de gols previstos para o time visitante, garantindo que as informacoes sejam consistentes e que o sistema funcione de forma organizada
    protected Partida partida;
    protected int golsCasa;
    protected int golsFora;

    // construtor da aposta, para inicializar a partida e os gols previstos, garantindo que as informacoes sejam consistentes e que o sistema funcione de forma organizada
    public ApostaBase(Partida partida, int golsCasa, int golsFora) {
        this.partida = partida;
        this.golsCasa = golsCasa;
        this.golsFora = golsFora;
    }

    // método abstrato para calcular os pontos da aposta com base no resultado real da partida, garantindo que as informacoes sejam consistentes e que o sistema funcione de forma organizada
    public abstract int calcularPontos(int realCasa, int realFora);
}