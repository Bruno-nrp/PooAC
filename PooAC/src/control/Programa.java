package control;

// "model.*" importa todas as classes dentro do package model, o asterisco é um coringa (acho que é isso)
// Aprendi no gigantesco curso da oracle
import model.*;

public class Programa {

    public static void main(String[] args) {

        System.out.println("Sistema de Gestão de Eventos Acadêmicos");

        Instrutor instrutor1 = new Instrutor();
        instrutor1.setNome("Prof. Thiago Souza");
        instrutor1.setEmail("thiagosouza@professores.ibmec.br");
        instrutor1.setFormacao("Doutorado em Ciência de Dados e Inteligência Artificial");
        instrutor1.setAreaEspecializacao("Inteligência Artificial");

        Organizador org1 = new Organizador();
        org1.setNome("Clayton Silva");
        org1.setEmail("claytonsilva@coordenadores.ibmec.br");
        org1.setFuncaoAdministrativa("Coordenador de Eventos");

        Palestrante palestrante1 = new Palestrante();
        palestrante1.setNome("Dra. Rosana Nemec");
        palestrante1.setEmail("rosananemec@bancodobrasil.com");
        palestrante1.setInstituicao("Banco do Brasil");

        Sala sala1 = new Sala();
        sala1.setNomeIdentificador("Sala 220-B");
        sala1.setNumeroSala("220");
        sala1.setBlocoPredio("Bloco B");
        sala1.setCapacidadeMaxima(100);
        sala1.setTemEquipamentoMultimidia(true);

        Auditorio aud1 = new Auditorio();
        aud1.setNomeIdentificador("Auditório do Lobby");
        aud1.setBlocoPredio("Bloco A");
        aud1.setCapacidadeMaxima(500);
        aud1.setTemSistemaSom(true);
        aud1.setTemEstruturaTraducao(true);

        Laboratorio lab1 = new Laboratorio();
        lab1.setNomeIdentificador("Tech 03");
        lab1.setBlocoPredio("Bloco C");
        lab1.setCapacidadeMaxima(60);
        lab1.setNumeroComputadores(40);
        lab1.setTipo("informática");

        Palestra palestra1 = new Palestra();
        palestra1.setTitulo("Career Day Ibmec");
        palestra1.setData("10/11/2025");
        palestra1.setDuracaoHoras(2);
        palestra1.setOrcamento(1460.00);

        Minicurso minicurso1 = new Minicurso();
        minicurso1.setTitulo("Desenvolvimento de Jogos");
        minicurso1.setData("15/11/2025");
        minicurso1.setDuracaoHoras(10);
        minicurso1.setOrcamento(500.00);
        minicurso1.setCargaHoraria(10);
        minicurso1.addMaterialApoio("Pdf de instruções da Unity");
        minicurso1.addMaterialApoio("Pdf de instruções da Unreal Engine");

        Seminario seminario1 = new Seminario();
        seminario1.setTitulo("Apresentação do TCC - Cyber Security");
        seminario1.setData("27/11/2025");
        seminario1.setDuracaoHoras(1);
        seminario1.setOrcamento(0.00);
        seminario1.setTema("Cyber Segurança em start-ups");
        seminario1.setNomeAlunoApresentador("João Pedro Nicácio");
        seminario1.setNomeOrientador("Prof. Cassius");

        Participante p1 = new Participante();
        p1.setNome("Bruno Norton");
        p1.setCpf("123.456.789-00");
        p1.setEmail("brunonorton30@gmail.com");
        p1.setCurso("Engenharia de Computação");

        Participante p2 = new Participante();
        p2.setNome("Letícia");
        p2.setCpf("666.666.666-13");
        p2.setEmail("leticia@gmail.com");
        p2.setCurso("Moda de Bebês Reborn");

        palestra1.setLocal(aud1);
        aud1.addEvento(palestra1);

        minicurso1.setLocal(lab1);
        lab1.addEvento(minicurso1);

        seminario1.setLocal(sala1);
        sala1.addEvento(seminario1);

        palestra1.setPalestrante(palestrante1);
        palestrante1.addPalestra(palestra1);

        minicurso1.addInstrutor(instrutor1);
        instrutor1.addMinicurso(minicurso1);

        p1.addEvento(palestra1);
        palestra1.addParticipante(p1);

        p1.addEvento(minicurso1);
        minicurso1.addParticipante(p1);

        p2.addEvento(palestra1);
        palestra1.addParticipante(p2);

        System.out.println("Dados Cadastrados");
        System.out.println("Evento: " + palestra1.getTitulo());
        System.out.println("Palestrante: " + palestra1.getPalestrante().getNome());
        System.out.println("Local: " + palestra1.getLocal().getNomeIdentificador());
        System.out.println("Data: " + palestra1.getData());
        System.out.println("Duração: " + palestra1.getDuracaoHoras() + " horas");
        System.out.println("Número de inscritos: " + palestra1.getParticipantes().size());
        System.out.println("Lista de Inscritos (" + palestra1.getTitulo() + "):");
        for (Participante p : palestra1.getParticipantes()) {
            System.out.println("Nome: " + p.getNome() + " / Curso: " + p.getCurso() + " / Cpf: " + p.getCpf());
        }

        System.out.println("==========================================================");

        System.out.println("Evento: " + minicurso1.getTitulo());
        System.out.println("Instrutor: " + minicurso1.getInstrutores().get(0).getNome());
        System.out.println("Local: " + minicurso1.getLocal().getNomeIdentificador());
        System.out.println("Data: " + minicurso1.getData());
        System.out.println("Duração: " + minicurso1.getDuracaoHoras() + " horas");
        System.out.println("Número de inscritos: " + minicurso1.getParticipantes().size());
        for (Participante p : minicurso1.getParticipantes()) {
            System.out.println("Nome: " + p.getNome() + " / Curso: " + p.getCurso() + " / Cpf: " + p.getCpf());
        }

    }
}