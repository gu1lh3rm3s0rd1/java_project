/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.projetoapostasfutebol.model;

// importacoes de outras classes do projeto, garantindo que as dependencias entre as classes sejam corretamente resolvidas e que o sistema de apostas funcione de forma integrada e coesa
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 *
 * @author gsord
 */
// classe principal do sistema de apostas, responsavel por gerenciar os clubes, campeonatos, grupos e participantes, bem como as operacoes de cadastro, registro de apostas e resultados, e classificacao dos participantes, garantindo que o sistema funcione de forma organizada e eficiente
public class SistemaApostas {

    public static final int MAX_PARTICIPANTES = 5;

    // estruturas de dados para armazenar os clubes, campeonatos, grupos e participantes cadastrados no sistema, utilizando LinkedHashMap para garantir a ordem de insercao e facilitar a busca por nome, garantindo que as informacoes sejam organizadas e facilmente acessiveis durante a operacao do sistema de apostas
    private final Map<String, Clube> clubes = new LinkedHashMap<>();
    private final Map<String, Campeonato> campeonatos = new LinkedHashMap<>();
    private final Map<String, Grupo> grupos = new LinkedHashMap<>();
    private final Map<String, Participante> participantes = new LinkedHashMap<>();

    // metodo para cadastrar um clube no sistema, validando o nome do clube e garantindo que nao haja clubes duplicados, garantindo que as informacoes dos clubes sejam consistentes e que o sistema funcione de forma organizada
    public Clube cadastrarClube(String nome) {
        validarNome(nome, "clube");
        if (clubes.containsKey(nome)) {
            throw new IllegalStateException("Clube ja cadastrado.");
        }

        Clube clube = new Clube(nome);
        clubes.put(nome, clube);
        return clube;
    }

    // metodo para cadastrar um campeonato no sistema, validando o nome do campeonato e garantindo que nao haja campeonatos duplicados, garantindo que as informacoes dos campeonatos sejam consistentes e que o sistema funcione de forma organizada
    public Campeonato cadastrarCampeonato(String nome) {
        validarNome(nome, "campeonato");
        if (campeonatos.containsKey(nome)) {
            throw new IllegalStateException("Campeonato ja cadastrado.");
        }

        Campeonato campeonato = new Campeonato(nome);
        campeonatos.put(nome, campeonato);
        return campeonato;
    }

    // metodo para cadastrar um grupo no sistema, validando o nome do grupo e garantindo que nao haja grupos duplicados, garantindo que as informacoes dos grupos sejam consistentes e que o sistema funcione de forma organizada
    public Grupo cadastrarGrupo(String nome) {
        validarNome(nome, "grupo");
        if (grupos.containsKey(nome)) {
            throw new IllegalStateException("Grupo ja cadastrado.");
        }
        if (grupos.size() >= Grupo.MAX_GRUPOS) {
            throw new IllegalStateException("O sistema permite no maximo 5 grupos.");
        }

        Grupo grupo = new Grupo(nome);
        grupos.put(nome, grupo);
        return grupo;
    }

    // metodo para cadastrar um participante no sistema, validando o nome do participante e garantindo que nao haja participantes duplicados, garantindo que as informacoes dos participantes sejam consistentes e que o sistema funcione de forma organizada
    public Participante cadastrarParticipante(String nomeParticipante, String nomeGrupo) {
        validarNome(nomeParticipante, "participante");
        Grupo grupo = buscarGrupo(nomeGrupo);

        if (participantes.containsKey(nomeParticipante)) {
            throw new IllegalStateException("Participante ja cadastrado.");
        }
        if (participantes.size() >= MAX_PARTICIPANTES) {
            throw new IllegalStateException("O sistema permite no maximo 5 participantes.");
        }

        Participante participante = new Participante(nomeParticipante);
        participantes.put(nomeParticipante, participante);
        grupo.adicionarParticipante(participante);
        return participante;
    }

    // metodo para adicionar um clube a um campeonato, garantindo que o clube e o campeonato existam no sistema e que o clube seja adicionado corretamente ao campeonato, garantindo que as informacoes dos campeonatos sejam consistentes e que o sistema funcione de forma organizada
    public void adicionarClubeAoCampeonato(String nomeCampeonato, String nomeClube) {
        Campeonato campeonato = buscarCampeonato(nomeCampeonato);
        Clube clube = buscarClube(nomeClube);
        campeonato.adicionarClube(clube);
    }

    // metodo para cadastrar uma partida entre dois clubes em um campeonato, validando os nomes do campeonato e dos clubes, garantindo que os clubes sejam diferentes e que estejam cadastrados no campeonato, e que a data/hora da partida seja definida, garantindo que as informacoes das partidas sejam consistentes e que o sistema funcione de forma organizada
    public Partida cadastrarPartida(String nomeCampeonato, String nomeClubeCasa, String nomeClubeFora, LocalDateTime dataHora) {
        Campeonato campeonato = buscarCampeonato(nomeCampeonato);
        Clube clubeCasa = buscarClube(nomeClubeCasa);
        Clube clubeFora = buscarClube(nomeClubeFora);

        if (clubeCasa.equals(clubeFora)) {
            throw new IllegalStateException("Uma partida precisa de dois clubes diferentes.");
        }
        if (dataHora == null) {
            throw new IllegalArgumentException("A partida precisa de data e horario.");
        }
        if (!campeonato.possuiClube(clubeCasa) || !campeonato.possuiClube(clubeFora)) {
            throw new IllegalStateException("Os clubes precisam estar cadastrados no campeonato.");
        }

        Partida partida = new Partida(clubeCasa, clubeFora, dataHora);
        campeonato.adicionarPartida(partida);
        return partida;
    }

    // metodo para registrar uma aposta de um participante em uma partida, validando o nome do participante e da partida, garantindo que a partida possa receber apostas no momento do registro, e que a aposta seja adicionada corretamente ao participante, garantindo que as informacoes das apostas sejam consistentes e que o sistema funcione de forma organizada
    public Aposta registrarAposta(String nomeParticipante, Partida partida, int golsCasa, int golsFora) {
        Participante participante = buscarParticipante(nomeParticipante);

        if (partida == null) {
            throw new IllegalArgumentException("Partida invalida.");
        }
        if (!partida.podeReceberAposta(LocalDateTime.now())) {
            throw new IllegalStateException("A aposta so pode ser feita ate 20 minutos antes da partida.");
        }

        Aposta aposta = new Aposta(partida, golsCasa, golsFora);
        participante.adicionarAposta(aposta);
        return aposta;
    }

    // metodo para registrar o resultado de uma partida, validando a partida e os gols marcados, garantindo que o resultado seja registrado corretamente na partida, e que as apostas dos participantes sejam atualizadas de acordo com o resultado, garantindo que as informacoes das partidas e apostas sejam consistentes e que o sistema funcione de forma organizada
    public void registrarResultado(Partida partida, int golsCasa, int golsFora) {
        if (partida == null) {
            throw new IllegalArgumentException("Partida invalida.");
        }

        partida.setResultado(golsCasa, golsFora);
    }

    // metodo para registrar o resultado de uma partida de forma forcada, ignorando as validacoes de tempo e permitindo atualizar o resultado mesmo apos a partida ter ocorrido, garantindo que o sistema possa ser corrigido ou atualizado em casos de erros ou mudanças nos resultados, mantendo as informacoes das partidas e apostas consistentes e o sistema funcionando de forma organizada
    public void registrarResultadoForcado(Partida partida, int golsCasa, int golsFora) {
        if (partida == null) {
            throw new IllegalArgumentException("Partida invalida.");
        }

        partida.setResultado(golsCasa, golsFora);
    }
    // metodo para obter a classificacao dos participantes de um grupo, validando o nome do grupo e garantindo que o grupo exista no sistema, e retornando a lista de participantes ordenada por pontuacao total, garantindo que as informacoes dos grupos e participantes sejam consistentes e que o sistema funcione de forma organizada
    public List<Participante> obterClassificacao(String nomeGrupo) {
        return buscarGrupo(nomeGrupo).getClassificacao();
    }
    // metodos auxiliares para listar os clubes, campeonatos, grupos e participantes cadastrados no sistema, retornando as informacoes em listas organizadas, garantindo que as informacoes sejam facilmente acessiveis e que o sistema funcione de forma organizada
    public List<Clube> listarClubes() {
        return new ArrayList<>(clubes.values());
    }
    // metodo para listar os campeonatos cadastrados no sistema, retornando as informacoes em uma lista organizada, garantindo que as informacoes dos campeonatos sejam facilmente acessiveis e que o sistema funcione de forma organizada
    public List<Campeonato> listarCampeonatos() {
        return new ArrayList<>(campeonatos.values());
    }

    // metodo para listar os grupos cadastrados no sistema, retornando as informacoes em uma lista organizada, garantindo que as informacoes dos grupos sejam facilmente acessiveis e que o sistema funcione de forma organizada
    public List<Grupo> listarGrupos() {
        return new ArrayList<>(grupos.values());
    }

    // metodo para listar os participantes cadastrados no sistema, retornando as informacoes em uma lista organizada, garantindo que as informacoes dos participantes sejam facilmente acessiveis e que o sistema funcione de forma organizada
    public List<Participante> listarParticipantes() {
        return new ArrayList<>(participantes.values());
    }

    // metodos auxiliares para buscar um clube, campeonato, grupo ou participante por nome, validando o nome e garantindo que a entidade exista no sistema, e retornando a entidade correspondente, garantindo que as informacoes sejam consistentes e que o sistema funcione de forma organizada
    private Clube buscarClube(String nome) {
        Clube clube = clubes.get(nome);
        if (clube == null) {
            throw new IllegalStateException("Clube nao cadastrado no sistema.");
        }
        return clube;
    }

    // metodo auxiliar para buscar um campeonato por nome, validando o nome e garantindo que o campeonato exista no sistema, e retornando o campeonato correspondente, garantindo que as informacoes sejam consistentes e que o sistema funcione de forma organizada
    private Campeonato buscarCampeonato(String nome) {
        Campeonato campeonato = campeonatos.get(nome);
        if (campeonato == null) {
            throw new IllegalStateException("Campeonato nao cadastrado no sistema.");
        }
        return campeonato;
    }

    // metodo auxiliar para buscar um grupo por nome, validando o nome e garantindo que o grupo exista no sistema, e retornando o grupo correspondente, garantindo que as informacoes sejam consistentes e que o sistema funcione de forma organizada
    private Grupo buscarGrupo(String nome) {
        Grupo grupo = grupos.get(nome);
        if (grupo == null) {
            throw new IllegalStateException("Grupo nao cadastrado no sistema.");
        }
        return grupo;
    }
    // metodo auxiliar para buscar um participante por nome, validando o nome e garantindo que o participante exista no sistema, e retornando o participante correspondente, garantindo que as informacoes sejam consistentes e que o sistema funcione de forma organizada
    private Participante buscarParticipante(String nome) {
        Participante participante = participantes.get(nome);
        if (participante == null) {
            throw new IllegalStateException("Participante nao cadastrado no sistema.");
        }
        return participante;
    }
    // metodo auxiliar para validar o nome de uma entidade (clube, campeonato, grupo ou participante), garantindo que o nome nao seja nulo ou vazio, e lançando uma excecao caso o nome seja invalido, garantindo que as informacoes sejam consistentes e que o sistema funcione de forma organizada
    private void validarNome(String nome, String tipo) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome de " + tipo + " invalido.");
        }
    }
}