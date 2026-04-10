/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.projetoapostasfutebol.model;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author gsord
 */
// classe para representar um campeonato de futebol, com um nome, uma lista de clubes participantes e uma lista de partidas realizadas, e metodos para adicionar clubes e partidas ao campeonato, obter as informacoes do campeonato e verificar se um clube pertence ao campeonato, garantindo que as informacoes sejam consistentes e que o sistema funcione de forma organizada
public class Campeonato {

    public static final int MAX_CLUBES = 8;
    
    // atributos do campeonato, incluindo o nome, a lista de clubes participantes e a lista de partidas realizadas, garantindo que as informacoes sejam consistentes e que o sistema funcione de forma organizada
    private String nome;
    private List<Clube> clubes = new ArrayList<>();
    private List<Partida> partidas = new ArrayList<>();

    // public Campeonato() {}

    // construtor do campeonato, para inicializar o nome do campeonato, garantindo que as informacoes sejam consistentes e que o sistema funcione de forma organizada
    public Campeonato(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome de campeonato invalido.");
        }
        this.nome = nome;
    }

    // metodo para adicionar um clube ao campeonato, verificando se o clube e valido, se ja esta cadastrado no campeonato e se o numero maximo de clubes permitido foi atingido, garantindo que as informacoes sejam consistentes e que o sistema funcione de forma organizada
    public void adicionarClube(Clube c) {
        if (c == null) {
            throw new IllegalArgumentException("Clube invalido.");
        }
        if (clubes.contains(c)) {
            throw new IllegalStateException("Clube ja cadastrado no campeonato.");
        }
        if (clubes.size() >= MAX_CLUBES) {
            throw new IllegalStateException("O campeonato permite no maximo 8 clubes.");
        }

        clubes.add(c);
    }

    // metodo para adicionar uma partida ao campeonato, verificando se a partida e valida e se os clubes envolvidos pertencem ao campeonato, garantindo que as informacoes sejam consistentes e que o sistema funcione de forma organizada
    public void adicionarPartida(Partida p) {
        // verificar se a partida e valida e se os clubes envolvidos pertencem ao campeonato, garantindo que as informacoes sejam consistentes e que o sistema funcione de forma organizada
        if (p == null) {
            throw new IllegalArgumentException("Partida invalida.");
        }
        // verificar se os clubes envolvidos na partida pertencem ao campeonato, garantindo que as informacoes sejam consistentes e que o sistema funcione de forma organizada
        if (!clubes.contains(p.getCasa()) || !clubes.contains(p.getFora())) {
            throw new IllegalStateException("Os clubes da partida devem pertencer ao campeonato.");
        }

        partidas.add(p);
    }

    // getters para o nome, os clubes e as partidas do campeonato, para permitir o acesso as informacoes de forma controlada, garantindo que as informacoes sejam consistentes e que o sistema funcione de forma organizada
    public String getNome() {
        return nome;
    }

    public List<Clube> getClubes() {
        return List.copyOf(clubes);
    }

    public List<Partida> getPartidas() {
        return List.copyOf(partidas);
    }

    public boolean possuiClube(Clube clube) {
        return clubes.contains(clube);
    }
}
