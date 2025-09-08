import java.util.Scanner;

public class Conversor {
    Scanner scanner = new Scanner(System.in);
    boolean continuar = true;

    public void entradaDeDadosDoUsuario(){
        do {
            exibirMenuPrincipal();
            try {
                int opcao = scanner.nextInt();
                switch (opcao) {
                    case 1:
                        converterDeCelsius(scanner);
                        break;
                    case 2:
                        converterDeFahrenheit(scanner);
                        break;
                    case 3:
                        continuar = false;
                        System.out.println("Obrigado por usar o conversor!");
                        break;
                    default:
                        System.out.println("Opção inválida. Por favor, escolha uma opção do menu.");
                }
            }catch (Exception e) {
                System.out.println("Entrada inválida! Digite um número.");
                scanner.nextLine(); // limpar buffer
            }
        } while (continuar);
        exibirMenuPrincipal();
    }

    private static void exibirMenuPrincipal() {
        System.out.println("\n--- CONVERSOR DE TEMPERATURA ---");
        System.out.println("1. Converter de Celsius");
        System.out.println("2. Converter de Fahrenheit");
        System.out.println("3. Sair");
        System.out.print("Escolha uma opção: ");
    }

    private static void converterDeCelsius(Scanner scanner){
        System.out.print("Digite a temperatura em Celsius: ");
        double celsius = scanner.nextDouble();
        System.out.println("--- Resultados ---");
        System.out.printf("Fahrenheit: %.2f°F\n", (celsius * 1.8) + 32);
        System.out.printf("Kelvin: %.2fK\n", celsius + 273.15);
    }

    private static void converterDeFahrenheit(Scanner scanner){
        System.out.print("Digite a temperatura em Fahrenheit: ");
        double fahrenheit = scanner.nextDouble();
        System.out.println("--- Resultados ---");
        System.out.printf("Celsius: %.2f°C\n", (fahrenheit - 32) / 1.8);
        System.out.printf("Kelvin: %.2fK\n", (fahrenheit - 32) * 5/9.0 + 273.15);
    }
}
