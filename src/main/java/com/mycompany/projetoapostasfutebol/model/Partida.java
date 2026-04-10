/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.projetoapostasfutebol.model;

import java.time.LocalDateTime;

/**
 *
 * @author gsord
 */
// classe para representar uma partida de futebol, com os clubes envolvidos, o placar, a data e hora da partida, e metodos para registrar o resultado, verificar se a partida pode receber apostas ou registrar resultados, e obter o resultado da partida, garantindo que as informacoes sejam consistentes e que o sistema funcione de forma organizada
public class Partida {
    

    // atributos da partida, incluindo os clubes envolvidos, o placar, a data e hora da partida, e um indicador de se o resultado foi registrado, garantindo que as informacoes sejam consistentes e que o sistema funcione de forma organizada
    private Clube casa;
    private Clube fora;
    private int golsCasa;
    private int golsFora;
    private LocalDateTime dataHora;
    private boolean resultadoRegistrado;

    // public Partida() {}

    // public Partida(Clube casa, Clube fora) {
    //     this.casa = casa;
    //     this.fora = fora;
    // }
    // construtor da partida, para inicializar os clubes envolvidos e a data e hora da partida, garantindo que as informacoes sejam consistentes e que o sistema funcione de forma organizada
    public Partida(Clube casa, Clube fora, LocalDateTime dataHora) {
        this.casa = casa;
        this.fora = fora;
        this.dataHora = dataHora;
    }
    // getters e setters para os atributos da partida, para permitir o acesso e a modificacao das informacoes de forma controlada, garantindo que as informacoes sejam consistentes e que o sistema funcione de forma organizada
    public Clube getCasa() {
        return casa;
    }
    
    public Clube getFora() {
        return fora;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public void setResultado(int golsCasa, int golsFora) {
        if (golsCasa < 0 || golsFora < 0) {
            throw new IllegalArgumentException("O placar nao pode ser negativo.");
        }

        this.golsCasa = golsCasa;
        this.golsFora = golsFora;
        this.resultadoRegistrado = true;
    }

    public int getGolsCasa() {
        return golsCasa;
    }

    public int getGolsFora() {
        return golsFora;
    }

    public boolean isResultadoRegistrado() {
        return resultadoRegistrado;
    }

    public ResultadoPartida getResultadoPartida() {
        if (!resultadoRegistrado) {
            throw new IllegalStateException("O resultado da partida ainda nao foi registrado.");
        }

        return ResultadoPartida.fromPlacar(golsCasa, golsFora);
    }

    public boolean podeReceberAposta(LocalDateTime horarioAposta) {
        if (dataHora == null) {
            throw new IllegalStateException("A partida nao possui data e horario definidos.");
        }

        return !horarioAposta.isAfter(dataHora.minusMinutes(20));
    }

    public boolean podeRegistrarResultado(LocalDateTime horarioAtual) {
        if (dataHora == null) {
            throw new IllegalStateException("A partida nao possui data e horario definidos.");
        }

        return !horarioAtual.isBefore(dataHora);
    }

    @Override
    public String toString() {
        return casa + " x " + fora;
    }
}