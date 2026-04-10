/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.projetoapostasfutebol.model;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 *
 * @author gsord
 */
// classe para representar um grupo de participantes, com um nome e uma lista de participantes, e metodos para adicionar participantes, obter a classificacao do grupo com base na pontuacao total dos participantes, e obter o nome e os participantes do grupo, garantindo que as informacoes sejam consistentes e que o sistema funcione de forma organizada
public class Grupo {

    public static final int MAX_GRUPOS = 5;
    

    // atributos do grupo, incluindo o nome e a lista de participantes, garantindo que as informacoes sejam consistentes e que o sistema funcione de forma organizada
    private String nome;
    private List<Participante> participantes = new ArrayList<>();

    // public Grupo() {}
    // construtor do grupo, para inicializar o nome do grupo, garantindo que as informacoes sejam consistentes e que o sistema funcione de forma organizada
    public Grupo(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome de grupo invalido.");
        }
        this.nome = nome;
    }

    // metodo para adicionar um participante ao grupo, verificando se o participante e valido e se ja esta no grupo, garantindo que as informacoes sejam consistentes e que o sistema funcione de forma organizada

    public void adicionarParticipante(Participante p) {
        if (p == null) {
            throw new IllegalArgumentException("Participante invalido.");
        }
        if (participantes.contains(p)) {
            throw new IllegalStateException("Participante ja esta no grupo.");
        }

        participantes.add(p);
    }

    // getters para o nome e os participantes do grupo, para permitir o acesso as informacoes de forma controlada, garantindo que as informacoes sejam consistentes e que o sistema funcione de forma organizada

    public String getNome() {
        return nome;
    }

    public List<Participante> getParticipantes() {
        return List.copyOf(participantes);
    }

    public List<Participante> getClassificacao() {
        List<Participante> classificacao = new ArrayList<>(participantes);
        classificacao.sort(
            Comparator.comparingInt(Participante::getPontuacaoTotal)
                .reversed()
                .thenComparing(Participante::getNome)
        );
        return classificacao;
    }
}
