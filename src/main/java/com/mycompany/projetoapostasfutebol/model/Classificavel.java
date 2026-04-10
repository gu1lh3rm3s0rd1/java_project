/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.projetoapostasfutebol.model;

/**
 *
 * @author gsord
 */
// interface para representar um objeto classificavel, com metodos para obter o nome e a pontuacao total do objeto, garantindo que as informacoes sejam consistentes e que o sistema funcione de forma organizada
public interface Classificavel {
    
    String getNome();

    int getPontuacaoTotal();
}