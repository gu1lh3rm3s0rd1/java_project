package com.mycompany.projetoapostasfutebol.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class SistemaApostasLimitesTest {

    @Test
    void devePermitirNoMaximoOitoClubesPorCampeonato() {
        SistemaApostas sistema = new SistemaApostas();
        sistema.cadastrarCampeonato("Brasileirao");

        for (int indice = 1; indice <= Campeonato.MAX_CLUBES; indice++) {
            String nomeClube = "Clube " + indice;
            sistema.cadastrarClube(nomeClube);
            sistema.adicionarClubeAoCampeonato("Brasileirao", nomeClube);
        }

        sistema.cadastrarClube("Clube 9");

        IllegalStateException excecao = assertThrows(
                IllegalStateException.class,
                () -> sistema.adicionarClubeAoCampeonato("Brasileirao", "Clube 9"));

        assertEquals("O campeonato permite no maximo 8 clubes.", excecao.getMessage());
    }

    @Test
    void devePermitirNoMaximoCincoGrupos() {
        SistemaApostas sistema = new SistemaApostas();

        for (int indice = 1; indice <= Grupo.MAX_GRUPOS; indice++) {
            sistema.cadastrarGrupo("Grupo " + indice);
        }

        IllegalStateException excecao = assertThrows(
                IllegalStateException.class,
                () -> sistema.cadastrarGrupo("Grupo 6"));

        assertEquals("O sistema permite no maximo 5 grupos.", excecao.getMessage());
    }

    @Test
    void devePermitirNoMaximoCincoParticipantes() {
        SistemaApostas sistema = new SistemaApostas();
        sistema.cadastrarGrupo("Grupo Principal");

        for (int indice = 1; indice <= SistemaApostas.MAX_PARTICIPANTES; indice++) {
            sistema.cadastrarParticipante("Participante " + indice, "Grupo Principal");
        }

        IllegalStateException excecao = assertThrows(
                IllegalStateException.class,
                () -> sistema.cadastrarParticipante("Participante 6", "Grupo Principal"));

        assertEquals("O sistema permite no maximo 5 participantes.", excecao.getMessage());
    }

    @Test
    void naoDevePermitirBurlarLimiteDeClubesPelaListaExposta() {
        Campeonato campeonato = new Campeonato("Copa");
        campeonato.adicionarClube(new Clube("Clube 1"));

        assertThrows(
                UnsupportedOperationException.class,
                () -> campeonato.getClubes().add(new Clube("Clube 2")));
    }
}