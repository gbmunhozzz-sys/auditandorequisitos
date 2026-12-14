package org.example;
import java.util.Scanner;

public class Main {
    static void main() {
        Scanner teclado = new Scanner(System.in);
        int opcao = -1;

        // ---------- RF-01, RF-02, RF-03: emergência, estado, cor e programa ----------
        boolean emergencia = false;
        String estadorobo = "Pronto";
        String cordorobo = "verde";
        boolean programaHabilitado = false;

        // ---------- RF-04: comunicação ----------
        String comunicacao = "Online";

        // ---------- RF-05, RF-06, RF-07, RF-14: produção ----------
        int totalPecas = 0;
        int pecasCorretas = 0;
        int somaCiclos = 0;                 // soma dos tempos de ciclo (segundos)
        int[] pecasPorCor = new int[3];     // posição 0 = vermelha, 1 = verde, 2 = azul

        // ---------- RF-08, RF-09, RF-10: câmera, REC e visão ----------
        boolean cameraLigada = false;
        boolean rec = false;
        String estadoVisao = "Câmera desconectada";

        // ---------- RF-11: logs ----------
        String[] logs = new String[100];
        int totalLogs = 0;

        // ---------- RF-12, RF-13: OEE ----------
        // (os dados são pedidos na hora de calcular)

        while (opcao != 0) {

            // ---------- RF-15: menu de navegação ----------
            System.out.println();
            System.out.println("===== SUPERVISÓRIO DA CÉLULA ROBÓTICA =====");
            System.out.println(" 1- Parada de emergência ");
            System.out.println(" 2- Ver estado do robô ");
            System.out.println(" 3- Habilitar/Desabilitar programa ");
            System.out.println(" 4- Verificar comunicação ");
            System.out.println(" 5- Processar peça ");
            System.out.println(" 6- Ligar/Desligar câmera ");
            System.out.println(" 7- Ver logs ");
            System.out.println(" 8- Painel de produção ");
            System.out.println(" 9- Calcular OEE ");
            System.out.println(" 10- Liberar emergência ");
            System.out.println(" 0- Sair ");
            System.out.print("Escolha: ");
            opcao = teclado.nextInt();

            switch (opcao) {

                case 1:
                    // RF-01: parada de emergência
                    if (emergencia == false) {
                        emergencia = true;
                        System.out.println("Parada de emergência acionada");
                        if (totalLogs < 100) {
                            logs[totalLogs] = "Parada de emergência acionada";
                            totalLogs++;
                        }
                    } else {
                        System.out.println("Já foi acionado o botão de emergência");
                    }
                    break;

                case 2:
                    // RF-02, RF-03, RF-04, RF-08, RF-09, RF-10: painel de estado
                    System.out.println("Estado do robô: " + estadorobo);
                    System.out.println("Cor do status: " + cordorobo);
                    if (programaHabilitado == true) {
                        System.out.println("Programa: HABILITADO");
                    } else {
                        System.out.println("Programa: DESABILITADO");
                    }
                    System.out.println("Comunicação: " + comunicacao);
                    if (cameraLigada == true) {
                        System.out.println("Câmera: LIGADA");
                    } else {
                        System.out.println("Câmera: DESLIGADA");
                    }
                    if (rec == true) {
                        System.out.println("REC: ATIVO");
                    } else {
                        System.out.println("REC: INATIVO");
                    }
                    System.out.println("Visão computacional: " + estadoVisao);
                    break;

                case 3:
                    // RF-03: habilitar / desabilitar o programa
                    if (programaHabilitado == false) {
                        programaHabilitado = true;
                        System.out.println("Programa HABILITADO");
                        if (totalLogs < 100) {
                            logs[totalLogs] = "Programa habilitado";
                            totalLogs++;
                        }
                    } else {
                        programaHabilitado = false;
                        System.out.println("Programa DESABILITADO");
                        if (totalLogs < 100) {
                            logs[totalLogs] = "Programa desabilitado";
                            totalLogs++;
                        }
                    }
                    break;

                case 4:
                    // RF-04: mais de 3 segundos sem resposta = offline
                    System.out.print("Segundos sem resposta do robô: ");
                    int segundosSemResposta = teclado.nextInt();
                    if (segundosSemResposta > 3) {
                        comunicacao = "Offline";
                        System.out.println("Comunicação OFFLINE");
                        if (totalLogs < 100) {
                            logs[totalLogs] = "Comunicação perdida (" + segundosSemResposta + " s sem resposta)";
                            totalLogs++;
                        }
                    } else {
                        comunicacao = "Online";
                        System.out.println("Comunicação ONLINE");
                    }
                    break;

                case 5:
                    // RF-05, RF-06, RF-07, RF-14: processar uma peça
                    if (emergencia == true) {
                        System.out.println("Não é possível processar: emergência acionada.");
                    } else if (programaHabilitado == false) {
                        System.out.println("Não é possível processar: programa desabilitado.");
                    } else {
                        System.out.println("Cor da peça: 1- Vermelha  2- Verde  3- Azul");
                        int cor = teclado.nextInt();
                        if (cor < 1 || cor > 3) {
                            System.out.println("Cor inválida.");
                        } else {
                            System.out.print("Tempo de ciclo (segundos): ");
                            int ciclo = teclado.nextInt();
                            System.out.print("Peça separada corretamente? 1- Sim  0- Não: ");
                            int correta = teclado.nextInt();

                            totalPecas++;                      // RF-05
                            somaCiclos = somaCiclos + ciclo;   // RF-06
                            pecasPorCor[cor - 1]++;            // RF-14
                            if (correta == 1) {
                                pecasCorretas++;               // RF-07
                            }
                            System.out.println("Peça registrada.");
                            if (totalLogs < 100) {
                                logs[totalLogs] = "Peça " + totalPecas + " processada";
                                totalLogs++;
                            }
                        }
                    }
                    break;

                case 6:
                    // RF-08, RF-09: câmera ao vivo e sinalizador REC
                    if (cameraLigada == false) {
                        cameraLigada = true;
                        rec = true;
                        System.out.println("Câmera LIGADA (REC ativo)");
                        if (totalLogs < 100) {
                            logs[totalLogs] = "Câmera ligada";
                            totalLogs++;
                        }
                    } else {
                        cameraLigada = false;
                        rec = false;
                        System.out.println("Câmera DESLIGADA");
                        if (totalLogs < 100) {
                            logs[totalLogs] = "Câmera desligada";
                            totalLogs++;
                        }
                    }
                    break;

                case 7:
                    // RF-11: histórico de logs
                    if (totalLogs == 0) {
                        System.out.println("Nenhum evento registrado.");
                    } else {
                        System.out.println("--- LOGS ---");
                        for (int i = 0; i < totalLogs; i++) {
                            System.out.println((i + 1) + " - " + logs[i]);
                        }
                    }
                    break;

                case 8:
                    // RF-05, RF-06, RF-07, RF-14: painel de produção
                    System.out.println("--- PRODUÇÃO ---");
                    System.out.println("Peças processadas: " + totalPecas);
                    if (totalPecas == 0) {
                        System.out.println("Tempo médio de ciclo: sem dados");
                        System.out.println("Taxa de acerto: sem dados");
                    } else {
                        double cicloMedio = somaCiclos * 1.0 / totalPecas;
                        double taxaAcerto = pecasCorretas * 100.0 / totalPecas;
                        System.out.println("Tempo médio de ciclo: " + cicloMedio + " s");
                        System.out.println("Taxa de acerto: " + taxaAcerto + " %");
                    }
                    System.out.println("Vermelhas: " + pecasPorCor[0]);
                    System.out.println("Verdes: " + pecasPorCor[1]);
                    System.out.println("Azuis: " + pecasPorCor[2]);
                    break;

                case 9:
                    // RF-12 e RF-13: OEE = Disponibilidade x Desempenho x Qualidade
                    if (totalPecas == 0) {
                        System.out.println("Sem peças processadas: não há dados para calcular o OEE.");
                    } else {
                        System.out.print("Tempo planejado de produção (minutos): ");
                        int planejado = teclado.nextInt();
                        System.out.print("Tempo parado (minutos): ");
                        int parado = teclado.nextInt();
                        System.out.print("Tempo de ciclo ideal (segundos): ");
                        int cicloIdeal = teclado.nextInt();

                        if (planejado <= 0 || parado < 0 || parado > planejado || cicloIdeal <= 0) {
                            System.out.println("Valores inválidos.");
                        } else {
                            // RF-13: disponibilidade
                            double disponibilidade = (planejado - parado) * 100.0 / planejado;
                            // desempenho: ciclo ideal x peças / tempo real gasto
                            double desempenho = cicloIdeal * totalPecas * 100.0 / somaCiclos;
                            if (desempenho > 100) {
                                desempenho = 100;
                            }
                            // qualidade: taxa de acerto
                            double qualidade = pecasCorretas * 100.0 / totalPecas;
                            // RF-12: OEE
                            double oee = disponibilidade * desempenho * qualidade / 10000;

                            System.out.println("Disponibilidade: " + disponibilidade + " %");
                            System.out.println("Desempenho: " + desempenho + " %");
                            System.out.println("Qualidade: " + qualidade + " %");
                            System.out.println("OEE: " + oee + " %");
                        }
                    }
                    break;

                case 10:
                    // libera a emergência para o robô voltar a operar
                    if (emergencia == true) {
                        emergencia = false;
                        System.out.println("Emergência liberada");
                        if (totalLogs < 100) {
                            logs[totalLogs] = "Emergência liberada";
                            totalLogs++;
                        }
                    } else {
                        System.out.println("Não há emergência acionada.");
                    }
                    break;

                case 0:
                    System.out.println("Sair");
                    break;

                default:
                    System.out.println("Esse comando não existe.");
            }

            // ---------- atualiza estado e cor (RF-02 / RNF-08) ----------
            if (emergencia == true) {
                estadorobo = "Parado (emergência)";
                cordorobo = "vermelho";
            } else if (programaHabilitado == true) {
                estadorobo = "Em execução";
                cordorobo = "azul";
            } else {
                estadorobo = "Pronto";
                cordorobo = "verde";
            }

            // ---------- atualiza a visão computacional (RF-10) ----------
            if (cameraLigada == false) {
                estadoVisao = "Câmera desconectada";
            } else if (programaHabilitado == true && emergencia == false) {
                estadoVisao = "Processando";
            } else {
                estadoVisao = "Ocioso";
            }
        }
    }
}

