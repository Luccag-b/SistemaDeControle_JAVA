import java.time.Duration;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");

        System.out.print("Digite Horário de entrada (HH:mm): ");
        LocalTime entrada = LocalTime.parse(scanner.next(), formatter);

        System.out.print("Digite sua carga horária (em HORAS): ");
        int horas = scanner.nextInt();

        System.out.print("Digite Horário real de saída: ");
        LocalTime saida = LocalTime.parse(scanner.next(), formatter);

        LocalTime previsto = entrada.plusHours(horas);

        System.out.println("Horário Entrada: " + entrada);
        System.out.println("Horário Saída Previsto: " + previsto);
        System.out.println("Horário Saída: " + saida );


        Duration diferenca = Duration.between (saida, previsto);
        long horasExtras = diferenca.toHours();
        long minutosExtras = diferenca.toMinutesPart();

        if (horasExtras == 0 && minutosExtras == 0) {
            System.out.println("Saldo de horas: 0h 0min");
        } else {
            String sinal;

            if (horasExtras > 0 || minutosExtras > 0) {
                sinal = "-";
            } else {
                sinal = "+";
            }

            System.out.println("Saldo de horas: " + sinal + Math.abs(horasExtras) + "h " + Math.abs(minutosExtras) + "min");

        }
    }
}