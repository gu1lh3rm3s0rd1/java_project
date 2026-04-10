/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.projetoapostasfutebol.model;

import java.util.Objects;

/**
 *
 * @author gsord
 */
// classe para representar um clube de futebol, com um nome e metodos para obter o nome do clube, comparar clubes e gerar um hash code para o clube, garantindo que as informacoes sejam consistentes e que o sistema funcione de forma organizada
public class Clube {
    
    private String nome;

    // public Clube() {}

    // construtor do clube, para inicializar o nome do clube, garantindo que as informacoes sejam consistentes e que o sistema funcione de forma organizada
    public Clube(String nome) {
        this.nome = nome;
    }

    // getters e setters para o nome do clube, para permitir o acesso e a modificacao do nome de forma controlada, garantindo que as informacoes sejam consistentes e que o sistema funcione de forma organizada
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Clube)) {
            return false;
        }

        Clube other = (Clube) obj;
        return Objects.equals(nome, other.nome);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nome);
    }

    @Override
    public String toString() {
        return nome;
    }
}