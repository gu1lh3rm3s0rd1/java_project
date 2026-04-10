/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.projetoapostasfutebol.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 *
 * @author gsord
 */
// classe para representar um participante do sistema de apostas, com um nome e uma lista de apostas realizadas, e metodos para adicionar apostas, calcular a pontuacao total do participante com base nas apostas realizadas e nos resultados das partidas, e obter o nome e as apostas do participante, garantindo que as informacoes sejam consistentes e que o sistema funcione de forma organizada
public class Participante implements Classificavel {
    
    // atributos do participante, incluindo o nome e a lista de apostas realizadas, garantindo que as informacoes sejam consistentes e que o sistema funcione de forma organizada
    private String nome;
    private List<Aposta> apostas = new ArrayList<>();

    // public Participante() {}
    // construtor do participante, para inicializar o nome do participante, garantindo que as informacoes sejam consistentes e que o sistema funcione de forma organizada
    public Participante(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome de participante invalido.");
        }
        this.nome = nome;
    }

    // metodo para adicionar uma aposta ao participante, verificando se a aposta e valida e se o participante ja realizou uma aposta para a mesma partida, garantindo que as informacoes sejam consistentes e que o sistema funcione de forma organizada
    public void adicionarAposta(Aposta a) {
        if (a == null) {
            throw new IllegalArgumentException("Aposta invalida.");
        }

        for (Aposta apostaExistente : apostas) {
            if (Objects.equals(apostaExistente.getPartida(), a.getPartida())) {
                throw new IllegalStateException("O participante ja apostou nesta partida.");
            }
        }

        apostas.add(a);
    }

    // metodo para calcular a pontuacao total do participante, somando os pontos de todas as apostas realizadas, com base nos resultados das partidas, garantindo que as informacoes sejam consistentes e que o sistema funcione de forma organizada
    public int calcularPontosTotal() {
        int total = 0;

        for (Aposta a : apostas) {
            Partida p = a.getPartida();
            if (p.isResultadoRegistrado()) {
                total += a.calcularPontos(p.getGolsCasa(), p.getGolsFora());
            }
        }

        return total;
    }

    // getters para o nome e as apostas do participante, para permitir o acesso as informacoes de forma controlada, garantindo que as informacoes sejam consistentes e que o sistema funcione de forma organizada
    @Override
    public String getNome() {
        return nome;
    }

    public List<Aposta> getApostas() {
        return apostas;
    }

    @Override
    public int getPontuacaoTotal() {
        return calcularPontosTotal();
    }
}