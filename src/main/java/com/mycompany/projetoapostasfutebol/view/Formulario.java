/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.projetoapostasfutebol.view;

// pacotes, imports do projeto
import com.mycompany.projetoapostasfutebol.model.Aposta;
import com.mycompany.projetoapostasfutebol.model.ApostaTableModel;
import com.mycompany.projetoapostasfutebol.model.Campeonato;
import com.mycompany.projetoapostasfutebol.model.Clube;
import com.mycompany.projetoapostasfutebol.model.Grupo;
import com.mycompany.projetoapostasfutebol.model.Participante;
import com.mycompany.projetoapostasfutebol.model.Partida;
import com.mycompany.projetoapostasfutebol.model.SistemaApostas;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Insets;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.ScrollPaneConstants;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.BorderFactory;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;

// formulario - responsavel por toda a interface grafica e interacao com o usuario
public class Formulario extends javax.swing.JFrame {

    // atributos
    private final SistemaApostas sistema = new SistemaApostas();
    private final ApostaTableModel modelo = new ApostaTableModel();
    private final Map<String, Partida> mapaPartidas = new LinkedHashMap<>();
    private final DateTimeFormatter formatoDataHora = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    // componentes de interface
    private JTextField txtClube;
    private JButton btnCadastrarClube;

    private JTextField txtCampeonato;
    private JButton btnCadastrarCampeonato;

    private JComboBox<String> cbCampeonatoVinculo;
    private JComboBox<String> cbClubeVinculo;
    private JButton btnVincularClube;

    private JTextField txtGrupo;
    private JButton btnCadastrarGrupo;

    private JTextField txtParticipante;
    private JComboBox<String> cbGrupoParticipante;
    private JButton btnCadastrarParticipante;

    private JComboBox<String> cbCampeonatoPartida;
    private JComboBox<String> cbCasa;
    private JComboBox<String> cbFora;
    private JTextField txtDataHoraPartida;
    private JButton btnCadastrarPartida;

    private JComboBox<String> cbParticipanteAposta;
    private JComboBox<String> cbPartidaAposta;
    private JTextField txtGolsCasa;
    private JTextField txtGolsFora;
    private JButton btnRegistrarAposta;

    private JComboBox<String> cbPartidaResultado;
    private JTextField txtResultadoCasa;
    private JTextField txtResultadoFora;
    private JButton btnRegistrarResultado;

    private JComboBox<String> cbGrupoClassificacao;
    private JButton btnMostrarClassificacao;
    private JTextArea areaClassificacao;

    // construtor
    public Formulario() {
        initComponents();

        // preenche combos e tabela com dados iniciais (se houver)
        atualizarCombos();
    }

    // metodos para criar interface, tratar eventos e interagir com o sistema de apostas
    private void initComponents() {
        // Configura o look and feel do sistema para ficar mais nativo
        configurarLookAndFeel();

        setTitle("Sistema de Apostas");
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setSize(1000, 680);
        setMinimumSize(new Dimension(900, 620));
        setLocationRelativeTo(null);

        JPanel painelPrincipal = new JPanel(new BorderLayout());
        painelPrincipal.setBorder(new EmptyBorder(10, 10, 10, 10));

        JPanel painelFormularios = new JPanel(new GridLayout(6, 1, 4, 4));
        painelFormularios.add(criarPainelSecao("Cadastros Base", criarPainelCadastroBase()));
        painelFormularios.add(criarPainelSecao("Grupo e Participante", criarPainelGrupoParticipante()));
        painelFormularios.add(criarPainelSecao("Partida", criarPainelPartida()));
        painelFormularios.add(criarPainelSecao("Aposta", criarPainelAposta()));
        painelFormularios.add(criarPainelSecao("Resultado", criarPainelResultado()));
        painelFormularios.add(criarPainelSecao("Classificacao", criarPainelClassificacao()));
        painelFormularios.setPreferredSize(new Dimension(420, 860));

        JTable tabela = new JTable(modelo);
        tabela.setRowHeight(24);
        tabela.getTableHeader().setReorderingAllowed(false);
        JScrollPane painelTabela = new JScrollPane(tabela);

        JScrollPane painelEsquerdo = new JScrollPane(painelFormularios);
        painelEsquerdo.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        painelEsquerdo.setPreferredSize(new Dimension(430, 0));

        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, painelEsquerdo, painelTabela);
        splitPane.setDividerLocation(430);
        splitPane.setResizeWeight(0.0);

        painelPrincipal.add(splitPane, BorderLayout.CENTER);

        // define o painel principal como o conteúdo da janela
        setContentPane(painelPrincipal);
    }

    // metodos auxiliares para criar componentes, estilizar, mostrar mensagens e atualizar dados na interface
    private JPanel criarPainelCadastroBase() {
        JPanel painel = new JPanel(new BorderLayout(4, 4));
        JPanel campos = new JPanel(new GridLayout(4, 2, 4, 4));
        JPanel botoes = new JPanel(new GridLayout(1, 3, 4, 4));
        // JPanel painel = new JPanel(new BorderLayout(4, 4));
        // JPanel campos = new JPanel(new GridLayout(3, 2, 4, 4));
        // JPanel botoes = new JPanel(new GridLayout(1, 2, 4, 4));

        txtClube = new JTextField();
        btnCadastrarClube = new JButton("Cadastrar Clube");
        btnCadastrarClube.addActionListener(evt -> cadastrarClube());

        txtCampeonato = new JTextField();
        btnCadastrarCampeonato = new JButton("Cadastrar Campeonato");
        btnCadastrarCampeonato.addActionListener(evt -> cadastrarCampeonato());

        cbCampeonatoVinculo = new JComboBox<>();
        cbClubeVinculo = new JComboBox<>();
        btnVincularClube = new JButton("Vincular Clube");
        btnVincularClube.addActionListener(evt -> vincularClubeCampeonato());
        estilizarBotao(btnCadastrarClube);
        estilizarBotao(btnCadastrarCampeonato);
        estilizarBotao(btnVincularClube);

        estilizarCampo(txtClube);
        estilizarCampo(txtCampeonato);
        estilizarCombo(cbCampeonatoVinculo);
        estilizarCombo(cbClubeVinculo);

        campos.add(criarLabel("Nome do Clube"));
        campos.add(txtClube);

        campos.add(criarLabel("Nome do Campeonato"));
        campos.add(txtCampeonato);

        campos.add(criarLabel("Campeonato (vinculo)"));
        campos.add(cbCampeonatoVinculo);

        campos.add(criarLabel("Clube (vinculo)"));
        campos.add(cbClubeVinculo);

        botoes.add(btnCadastrarClube);
        botoes.add(btnCadastrarCampeonato);
        botoes.add(btnVincularClube);

        painel.add(campos, BorderLayout.CENTER);
        painel.add(botoes, BorderLayout.SOUTH);

        return painel;
    }

    // metodo para criar painel de cadastro de grupo e participante
    private JPanel criarPainelGrupoParticipante() {
        JPanel painel = new JPanel(new BorderLayout(4, 4));
        JPanel campos = new JPanel(new GridLayout(3, 2, 4, 4));
        JPanel botoes = new JPanel(new GridLayout(1, 2, 4, 4));

        txtGrupo = new JTextField();
        btnCadastrarGrupo = new JButton("Cadastrar Grupo");
        btnCadastrarGrupo.addActionListener(evt -> cadastrarGrupo());

        txtParticipante = new JTextField();
        cbGrupoParticipante = new JComboBox<>();
        btnCadastrarParticipante = new JButton("Cadastrar Participante");
        btnCadastrarParticipante.addActionListener(evt -> cadastrarParticipante());
        estilizarBotao(btnCadastrarGrupo);
        estilizarBotao(btnCadastrarParticipante);

        estilizarCampo(txtGrupo);
        estilizarCampo(txtParticipante);
        estilizarCombo(cbGrupoParticipante);

        campos.add(criarLabel("Nome do Grupo"));
        campos.add(txtGrupo);
        campos.add(criarLabel("Participante"));
        campos.add(txtParticipante);
        campos.add(criarLabel("Grupo do Participante"));
        campos.add(cbGrupoParticipante);

        botoes.add(btnCadastrarGrupo);
        botoes.add(btnCadastrarParticipante);

        painel.add(campos, BorderLayout.CENTER);
        painel.add(botoes, BorderLayout.SOUTH);

        return painel;
    }

    // metodo para criar painel de cadastro de partida
    private JPanel criarPainelPartida() {
        JPanel painel = new JPanel(new BorderLayout(4, 4));
        JPanel campos = new JPanel(new GridLayout(4, 2, 4, 4));
        JPanel botoes = new JPanel(new GridLayout(1, 1, 4, 4));

        cbCampeonatoPartida = new JComboBox<>();
        cbCampeonatoPartida.addActionListener(evt -> atualizarClubesDoCampeonatoSelecionado());
        cbCasa = new JComboBox<>();
        cbFora = new JComboBox<>();
        txtDataHoraPartida = new JTextField();
        txtDataHoraPartida.setText("dd/MM/yyyy HH:mm");

        btnCadastrarPartida = new JButton("Cadastrar Partida");
        btnCadastrarPartida.addActionListener(evt -> cadastrarPartida());
        estilizarBotao(btnCadastrarPartida);

        estilizarCombo(cbCampeonatoPartida);
        estilizarCombo(cbCasa);
        estilizarCombo(cbFora);
        estilizarCampo(txtDataHoraPartida);

        campos.add(criarLabel("Campeonato"));
        campos.add(cbCampeonatoPartida);

        campos.add(criarLabel("Clube Casa"));
        campos.add(cbCasa);

        campos.add(criarLabel("Clube Fora"));
        campos.add(cbFora);

        campos.add(criarLabel("Data/Hora"));
        campos.add(txtDataHoraPartida);

        botoes.add(btnCadastrarPartida);

        painel.add(campos, BorderLayout.CENTER);
        painel.add(botoes, BorderLayout.SOUTH);

        return painel;
    }

    // metodo para criar painel de cadastro de partida
    private JPanel criarPainelAposta() {
        JPanel painel = new JPanel(new BorderLayout(4, 4));
        JPanel campos = new JPanel(new GridLayout(4, 2, 4, 4));
        JPanel botoes = new JPanel(new GridLayout(1, 1, 4, 4));

        cbParticipanteAposta = new JComboBox<>();
        cbPartidaAposta = new JComboBox<>();
        txtGolsCasa = new JTextField();
        txtGolsFora = new JTextField();

        btnRegistrarAposta = new JButton("Registrar Aposta");
        btnRegistrarAposta.addActionListener(evt -> registrarAposta());
        estilizarBotao(btnRegistrarAposta);

        estilizarCombo(cbParticipanteAposta);
        estilizarCombo(cbPartidaAposta);
        estilizarCampo(txtGolsCasa);
        estilizarCampo(txtGolsFora);

        campos.add(criarLabel("Participante"));
        campos.add(cbParticipanteAposta);

        campos.add(criarLabel("Partida"));
        campos.add(cbPartidaAposta);

        campos.add(criarLabel("Gols Casa"));
        campos.add(txtGolsCasa);

        campos.add(criarLabel("Gols Fora"));
        campos.add(txtGolsFora);

        botoes.add(btnRegistrarAposta);

        painel.add(campos, BorderLayout.CENTER);
        painel.add(botoes, BorderLayout.SOUTH);

        return painel;
    }

    // metodo para criar painel de registro de resultado da partida
    private JPanel criarPainelResultado() {
        JPanel painel = new JPanel(new BorderLayout(4, 4));
        JPanel campos = new JPanel(new GridLayout(3, 2, 4, 4));
        JPanel botoes = new JPanel(new GridLayout(1, 1, 4, 4));

        cbPartidaResultado = new JComboBox<>();
        txtResultadoCasa = new JTextField();
        txtResultadoFora = new JTextField();

        btnRegistrarResultado = new JButton("Registrar Resultado");
        btnRegistrarResultado.addActionListener(evt -> registrarResultado());
        estilizarBotao(btnRegistrarResultado);

        estilizarCombo(cbPartidaResultado);
        estilizarCampo(txtResultadoCasa);
        estilizarCampo(txtResultadoFora);

        campos.add(criarLabel("Partida"));
        campos.add(cbPartidaResultado);

        campos.add(criarLabel("Gols Casa"));
        campos.add(txtResultadoCasa);

        campos.add(criarLabel("Gols Fora"));
        campos.add(txtResultadoFora);

        botoes.add(btnRegistrarResultado);

        painel.add(campos, BorderLayout.CENTER);
        painel.add(botoes, BorderLayout.SOUTH);

        return painel;
    }

    // metodo para criar painel de exibicao da classificacao dos participantes em um grupo
    private JPanel criarPainelClassificacao() {
        JPanel painel = new JPanel(new BorderLayout());

        JPanel campos = new JPanel(new GridLayout(1, 2, 4, 4));
        JPanel botoes = new JPanel(new GridLayout(1, 1, 4, 4));
        cbGrupoClassificacao = new JComboBox<>();
        btnMostrarClassificacao = new JButton("Mostrar Classificacao");
        btnMostrarClassificacao.addActionListener(evt -> mostrarClassificacao());
        estilizarBotao(btnMostrarClassificacao);

        estilizarCombo(cbGrupoClassificacao);

        campos.add(criarLabel("Grupo"));
        campos.add(cbGrupoClassificacao);

        botoes.add(btnMostrarClassificacao);

        areaClassificacao = new JTextArea(6, 40);
        areaClassificacao.setEditable(false);
        areaClassificacao.setLineWrap(true);
        areaClassificacao.setWrapStyleWord(true);

        painel.add(campos, BorderLayout.NORTH);
        painel.add(botoes, BorderLayout.SOUTH);
        painel.add(new JScrollPane(areaClassificacao), BorderLayout.CENTER);

        return painel;
    }

    // metodo auxiliar para criar um painel com borda e titulo padronizados para as sessoes do formulario
    private JPanel criarPainelSecao(String titulo, JPanel conteudo) {
        JPanel painel = new JPanel(new BorderLayout());
        TitledBorder borda = new TitledBorder(titulo);
        borda.setTitleFont(new Font("SansSerif", Font.BOLD, 13));
        painel.setBorder(borda);
        painel.add(conteudo, BorderLayout.CENTER);
        return painel;
    }

    // metodo auxiliar para criar um JLabel com fonte padronizada para os campos do formulario
    private JLabel criarLabel(String texto) {
        JLabel label = new JLabel(texto);
        label.setFont(new Font("SansSerif", Font.BOLD, 11));
        return label;
    }

    // metodos auxiliares para estilizar componentes, configurar look and feel, mostrar mensagens de erro e info, e atualizar dados na interface
    private void estilizarBotao(JButton botao) {
        botao.setMargin(new Insets(4, 8, 4, 8));
        botao.setFocusPainted(false);
        botao.setFont(new Font("SansSerif", Font.PLAIN, 10));
    }

    // metodo para estilizar campos de texto
    private void estilizarCampo(JTextField campo) {
        campo.setMargin(new Insets(2, 4, 2, 4));
        campo.setFont(new Font("SansSerif", Font.PLAIN, 13));
        // campo.setBorder(BorderFactory.createCompoundBorder(
        //         BorderFactory.createLineBorder(new Color(150, 150, 150), 1),
        //         new EmptyBorder(4, 6, 4, 6)));
    }

    // metodo para estilizar combos
    private void estilizarCombo(JComboBox<String> combo) {
        combo.setPrototypeDisplayValue("XXXXXXXXXXXXXXX");
        combo.setFont(new Font("SansSerif", Font.PLAIN, 13));
        combo.setBorder(BorderFactory.createLineBorder(new Color(150, 150, 150), 1));
    }

    // metodo para mostrar mensagens de erro em dialogos
    private void configurarLookAndFeel() {
        try {
            // Tenta aplicar o look and feel do sistema para a interface ficar mais nativa
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ex) {
            // Mantem o look and feel padrao caso nao consiga aplicar o do sistema.
        }
    }

    // metodo para mostrar mensagens de erro em dialogos
    private void cadastrarClube() {
        try {
            sistema.cadastrarClube(txtClube.getText().trim());
            txtClube.setText("");
            atualizarCombos();
            mostrarInfo("Clube cadastrado com sucesso.");
        } catch (RuntimeException ex) {
            mostrarErro(ex.getMessage());
        }
    }

    // metodo para mostrar mensagens de erro em dialogos
    private void cadastrarCampeonato() {
        try {
            sistema.cadastrarCampeonato(txtCampeonato.getText().trim());
            txtCampeonato.setText("");
            atualizarCombos();
            mostrarInfo("Campeonato cadastrado com sucesso.");
        } catch (RuntimeException ex) {
            mostrarErro(ex.getMessage());
        }
    }


    // metodo para vincular um clube a um campeonato
    private void vincularClubeCampeonato() {
        try {
            String campeonato = (String) cbCampeonatoVinculo.getSelectedItem();
            String clube = (String) cbClubeVinculo.getSelectedItem();
            sistema.adicionarClubeAoCampeonato(campeonato, clube);
            atualizarCombos();
            mostrarInfo("Clube adicionado ao campeonato.");
        } catch (RuntimeException ex) {
            mostrarErro(ex.getMessage());
        }
    }


    // metodo para cadastrar um grupo
    private void cadastrarGrupo() {
        try {
            sistema.cadastrarGrupo(txtGrupo.getText().trim());
            txtGrupo.setText("");
            atualizarCombos();
            mostrarInfo("Grupo cadastrado com sucesso.");
        } catch (RuntimeException ex) {
            mostrarErro(ex.getMessage());
        }
    }

    // metodo para cadastrar um participante em um grupo
    private void cadastrarParticipante() {
        try {
            String participante = txtParticipante.getText().trim();
            String grupo = (String) cbGrupoParticipante.getSelectedItem();
            sistema.cadastrarParticipante(participante, grupo);
            txtParticipante.setText("");
            atualizarCombos();
            mostrarInfo("Participante cadastrado com sucesso.");
        } catch (RuntimeException ex) {
            mostrarErro(ex.getMessage());
        }
    }


    // metodo para cadastrar uma partida, associando-a a um campeonato e clubes, e definindo data e hora
    private void cadastrarPartida() {
        try {
            String campeonato = (String) cbCampeonatoPartida.getSelectedItem();
            String casa = (String) cbCasa.getSelectedItem();
            String fora = (String) cbFora.getSelectedItem();
            LocalDateTime dataHora = LocalDateTime.parse(txtDataHoraPartida.getText().trim(), formatoDataHora);

            sistema.cadastrarPartida(campeonato, casa, fora, dataHora);
            atualizarCombos();
            mostrarInfo("Partida cadastrada com sucesso.");
        } catch (DateTimeParseException ex) {
            mostrarErro("Data/Hora invalida. Use o formato dd/MM/yyyy HH:mm.");
        } catch (RuntimeException ex) {
            mostrarErro(ex.getMessage());
        }
    }

    // metodo para registrar uma aposta de um participante em uma partida, informando o palpite de gols e calculando os pontos se o resultado ja tiver sido registrado
    private void registrarAposta() {
        try {
            // obtem os dados selecionados e informados pelo usuario
            String nomeParticipante = (String) cbParticipanteAposta.getSelectedItem();
            String chavePartida = (String) cbPartidaAposta.getSelectedItem();
            Partida partida = mapaPartidas.get(chavePartida);

            // converte os palpites de gols para numeros inteiros
            int golsCasa = Integer.parseInt(txtGolsCasa.getText().trim());
            int golsFora = Integer.parseInt(txtGolsFora.getText().trim());

            // registra a aposta no sistema e calcula os pontos se o resultado da partida ja tiver sido registrado
            Aposta aposta = sistema.registrarAposta(nomeParticipante, partida, golsCasa, golsFora);
            int pontos = 0;
            if (partida.isResultadoRegistrado()) {
                pontos = aposta.calcularPontos(partida.getGolsCasa(), partida.getGolsFora());
            }

            // adiciona a aposta na tabela de apostas exibida na interface
            modelo.adicionar(
                    new ApostaTableModel.LinhaAposta(
                            nomeParticipante,
                            chavePartida,
                            golsCasa + " x " + golsFora,
                            pontos));

            txtGolsCasa.setText("");
            txtGolsFora.setText("");
            mostrarInfo("Aposta registrada com sucesso.");
        } catch (NumberFormatException ex) {
            mostrarErro("Informe valores numericos para os gols.");
        } catch (RuntimeException ex) {
            mostrarErro(ex.getMessage());
        }
    }

    // metodo para registrar o resultado de uma partida, informando os gols marcados por cada clube, e atualizando os pontos das apostas relacionadas a essa partida
    private void registrarResultado() {
        try {
            // obtem os dados selecionados e informados pelo usuario
            String chavePartida = (String) cbPartidaResultado.getSelectedItem();
            Partida partida = mapaPartidas.get(chavePartida);

            // converte os gols para numeros inteiros
            int golsCasa = Integer.parseInt(txtResultadoCasa.getText().trim());
            int golsFora = Integer.parseInt(txtResultadoFora.getText().trim());

            // registra o resultado da partida no sistema, o que automaticamente atualiza os pontos de todas as apostas relacionadas a essa partida
            sistema.registrarResultado(partida, golsCasa, golsFora);

            txtResultadoCasa.setText("");
            txtResultadoFora.setText("");
            mostrarInfo("Resultado registrado com sucesso.");
        } catch (NumberFormatException ex) {
            mostrarErro("Informe valores numericos para os gols.");
        } catch (RuntimeException ex) {
            mostrarErro(ex.getMessage());
        }
    }

    // metodo para exibir a classificacao dos participantes de um grupo, ordenados por pontuacao total, e atualizando os pontos na tabela de apostas para refletir o resultado mais recente das partidas
    private void mostrarClassificacao() {
        try {
            // atualiza os pontos de todas as apostas na tabela para refletir o resultado mais recente das partidas, garantindo que a classificacao exibida esteja correta e atualizada
            atualizarPontosDaTabela();

            // obtem o nome do grupo selecionado e a classificacao dos participantes nesse grupo, ordenada por pontuacao total
            String nomeGrupo = (String) cbGrupoClassificacao.getSelectedItem();
            List<Participante> classificacao = sistema.obterClassificacao(nomeGrupo);

            // constrói um texto formatado para exibir a classificacao dos participantes, mostrando a posicao, nome e pontuacao total de cada um
            StringBuilder texto = new StringBuilder();
            int posicao = 1;
            for (Participante participante : classificacao) {
                texto.append(posicao)
                        .append(" - ")
                        .append(participante.getNome())
                        .append(" : ")
                        .append(participante.getPontuacaoTotal())
                        .append(" pontos")
                        .append("\n");
                posicao++;
            }

            // exibe a classificacao formatada na area de texto da interface
            areaClassificacao.setText(texto.toString());
        } catch (RuntimeException ex) {
            mostrarErro(ex.getMessage());
        }
    }


    // metodo auxiliar para atualizar os pontos de todas as apostas exibidas na tabela, recalculando os pontos com base nos resultados mais recentes das partidas, garantindo que a pontuacao exibida na tabela esteja sempre correta e atualizada
    private void atualizarPontosDaTabela() {
        for (Participante participante : sistema.listarParticipantes()) {
            for (Aposta aposta : participante.getApostas()) {
                Partida partida = aposta.getPartida();
                if (partida.isResultadoRegistrado()) {
                    int pontos = aposta.calcularPontos(partida.getGolsCasa(), partida.getGolsFora());
                    modelo.atualizarPontosLinha(
                            participante.getNome(),
                            construirChavePartida(partida),
                            pontos);
                }
            }
        }
    }

    // metodo auxiliar para atualizar os dados exibidos nos combos e tabela da interface, garantindo que as informacoes estejam sempre atualizadas com o estado mais recente do sistema de apostas
    private void atualizarCombos() {
        carregarCampeonatos();
        carregarClubes();
        carregarGrupos();
        carregarParticipantes();
        atualizarClubesDoCampeonatoSelecionado();
        atualizarPartidas();
    }


    // metodos auxiliares para carregar os dados dos campeonatos, clubes, grupos, participantes e partidas nos combos da interface, garantindo que as opcoes disponiveis para o usuario estejam sempre atualizadas com o estado mais recente do sistema de apostas
    private void carregarCampeonatos() {
        DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>();
        for (Campeonato campeonato : sistema.listarCampeonatos()) {
            model.addElement(campeonato.getNome());
        }

        cbCampeonatoVinculo.setModel(model);
        cbCampeonatoPartida.setModel(new DefaultComboBoxModel<>(obterElementos(model)));
    }
    // metodo para carregar os clubes nos combos da interface, garantindo que as opcoes disponiveis para o usuario estejam sempre atualizadas com o estado mais recente do sistema de apostas
    private void carregarClubes() {
        DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>();
        for (Clube clube : sistema.listarClubes()) {
            model.addElement(clube.getNome());
        }
        cbClubeVinculo.setModel(model);
    }

    // metodo para carregar os grupos nos combos da interface, garantindo que as opcoes disponiveis para o usuario estejam sempre atualizadas com o estado mais recente do sistema de apostas
    private void carregarGrupos() {
        DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>();
        for (Grupo grupo : sistema.listarGrupos()) {
            model.addElement(grupo.getNome());
        }

        String[] elementos = obterElementos(model);
        cbGrupoParticipante.setModel(new DefaultComboBoxModel<>(elementos));
        cbGrupoClassificacao.setModel(new DefaultComboBoxModel<>(elementos));
    }

    // metodo para carregar os participantes nos combos da interface, garantindo que as opcoes disponiveis para o usuario estejam sempre atualizadas com o estado mais recente do sistema de apostas
    private void carregarParticipantes() {
        DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>();
        for (Participante participante : sistema.listarParticipantes()) {
            model.addElement(participante.getNome());
        }
        cbParticipanteAposta.setModel(model);
    }

    // metodo para atualizar os clubes exibidos nos combos de selecao de clube casa e clube fora ao cadastrar uma partida, filtrando os clubes para exibir apenas aqueles que estao vinculados ao campeonato selecionado, garantindo que o usuario possa selecionar apenas clubes validos para a partida que esta cadastrando
    private void atualizarClubesDoCampeonatoSelecionado() {

        // obtem o nome do campeonato selecionado no combo de cadastro de partida e cria novos modelos para os combos de clube casa e clube fora, preenchendo-os apenas com os clubes que estao vinculados ao campeonato selecionado, garantindo que o usuario possa selecionar apenas clubes validos para a partida que esta cadastrando
        String nomeCampeonato = (String) cbCampeonatoPartida.getSelectedItem();
        DefaultComboBoxModel<String> modelCasa = new DefaultComboBoxModel<>();
        DefaultComboBoxModel<String> modelFora = new DefaultComboBoxModel<>();

        // percorre os campeonatos cadastrados no sistema para encontrar o campeonato selecionado e preencher os combos de clube casa e clube fora apenas com os clubes vinculados a esse campeonato, garantindo que o usuario possa selecionar apenas clubes validos para a partida que esta cadastr
        if (nomeCampeonato != null) {
            for (Campeonato campeonato : sistema.listarCampeonatos()) {
                if (nomeCampeonato.equals(campeonato.getNome())) {
                    for (Clube clube : campeonato.getClubes()) {
                        modelCasa.addElement(clube.getNome());
                        modelFora.addElement(clube.getNome());
                    }
                    break;
                }
            }
        }

        // atualiza os modelos dos combos de clube casa e clube fora para exibir apenas os clubes vinculados ao campeonato selecionado, garantindo que o usuario possa selecionar apenas clubes validos para a partida que esta cadastrando
        cbCasa.setModel(modelCasa);
        cbFora.setModel(modelFora);
    }


    // metodo para atualizar os dados das partidas exibidos nos combos de selecao de partida ao registrar uma aposta ou um resultado, garantindo que as informacoes exibidas estejam sempre atualizadas com o estado mais recente do sistema de apostas

    private void atualizarPartidas() {
        mapaPartidas.clear();
        for (Campeonato campeonato : sistema.listarCampeonatos()) {
            for (Partida partida : campeonato.getPartidas()) {
                String chave = construirChavePartida(partida);
                mapaPartidas.put(chave, partida);
            }
        }



        // atualiza os modelos dos combos de selecao de partida para exibir as partidas cadastradas no sistema, garantindo que o usuario possa selecionar as partidas mais recentes ao registrar uma aposta ou um resultado
        String[] partidas = mapaPartidas.keySet().toArray(new String[0]);
        cbPartidaAposta.setModel(new DefaultComboBoxModel<>(partidas));
        cbPartidaResultado.setModel(new DefaultComboBoxModel<>(partidas));
    }

    // metodo auxiliar para construir uma chave unica e legivel para identificar uma partida nos combos de selecao de partida, combinando o nome do campeonato, os nomes dos clubes envolvidos e a data/hora da partida, garantindo que o usuario possa identificar facilmente as partidas ao registrar uma aposta ou um resultado
    private String construirChavePartida(Partida partida) {
        for (Campeonato campeonato : sistema.listarCampeonatos()) {
            if (campeonato.getPartidas().contains(partida)) {
                return campeonato.getNome() + " - "
                        + partida.getCasa().getNome() + " x " + partida.getFora().getNome()
                        + " (" + partida.getDataHora().format(formatoDataHora) + ")";
            }
        }

        return partida.toString() + " (" + partida.getDataHora().format(formatoDataHora) + ")";
    }

    // metodo auxiliar para extrair os elementos de um modelo de combo e retornar como um array de strings, facilitando a reutilizacao dos dados dos combos em diferentes partes da interface, garantindo que as informacoes exibidas estejam sempre atualizadas com o estado mais recente do sistema de apostas
    private String[] obterElementos(DefaultComboBoxModel<String> model) {
        String[] elementos = new String[model.getSize()];
        for (int i = 0; i < model.getSize(); i++) {
            elementos[i] = model.getElementAt(i);
        }
        return elementos;
    }

    // metodo auxiliar para mostrar mensagens de erro em dialogos, garantindo que o usuario receba feedback claro e imediato sobre qualquer problema ou erro que ocorra durante a interacao com o sistema de apostas
    private void mostrarErro(String mensagem) {
        // exibe a mensagem de erro em um dialogo, com o titulo "Erro" e o icone de erro padrao do sistema, garantindo que o usuario receba feedback claro e imediato sobre qualquer problema ou erro que ocorra durante a interacao com o sistema de apostas
        JOptionPane.showMessageDialog(this, mensagem, "Erro", JOptionPane.ERROR_MESSAGE);
    }

    // metodo auxiliar para mostrar mensagens de informacao em dialogos, garantindo que o usuario receba feedback claro e imediato sobre as acoes realizadas com sucesso no sistema de apostas
    private void mostrarInfo(String mensagem) {
        // exibe a mensagem de informacao em um dialogo, com o titulo "Informacao" e o icone de informacao padrao do sistema, garantindo que o usuario receba feedback claro e imediato sobre as acoes realizadas com sucesso no sistema de apostas
        JOptionPane.showMessageDialog(this, mensagem, "Informacao", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Formulario().setVisible(true));
    }
}
