package Atividade_Dia_a_Dia03.Aplicativo;

import Atividade_Dia_a_Dia03.Entidades.Clinica;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        Clinica clinica = new Clinica();
        System.out.println("Digite seu nome:");
        clinica.nome = sc.nextLine();
        ArrayList<String> cpfsCadastrados = new ArrayList<>();
        cpfsCadastrados.add("15003557639");
        cpfsCadastrados.add("01973839636");

        System.out.println("Digite o seu CPF:");
        clinica.cpf = sc.nextLine();
        if (cpfsCadastrados.contains(clinica.cpf)) {
            System.out.println("Paciente cadastrado");

        } else {
            System.out.println("Paciente não cadastrado");
            return;
        }

        System.out.println("Qual a especialidade desejada?");
        clinica.especialidade = sc.nextLine();
        System.out.println("Horários disponíveis: 13:00  16:00  20:00");
        System.out.println("Digite o horario escolhido:");
        clinica.horario = sc.nextLine();

        if (clinica.horario.equals("13:00") ||
                clinica.horario.equals("16:00") ||
                clinica.horario.equals("20:00")) {
            System.out.println("Horário disponivel");
        } else {
            System.out.println("Horário indisponivel");
        }

        System.out.println("Deseja confirmar a consulta?");
        clinica.consulta = sc.nextLine();
        if (clinica.consulta.equals("sim")) {
            System.out.println("Consulta confirmada");
        } else
            System.out.println("Atendimento encerrado");

    }

}




