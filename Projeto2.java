import java.util.Scanner; // ler o que o usuário digita

public class Projeto2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite a temperatura em Celsius: "); // Pede a temperatura
        double celsius = scanner.nextDouble(); // Guarda o que o usuário digitou

        // resulta a  conta para transformar em Fahrenheit
        double fahrenheit = (celsius * 9 / 5) + 32;
        // prepara a conta e transformar em Kelvin
        double kelvin = celsius + 273.15;

        // Exibe a temperatura original em Celsius
        System.out.println("Temperatura em Celsius: " + celsius + " °C");
        // Mostra a temperatura em Fahrenheit
        System.out.println("Temperatura em Fahrenheit: " + fahrenheit + " °F");
        // Exibe a temperatura em Kelvin
        System.out.println("Temperatura em Kelvin: " + kelvin + " K");

        scanner.close(); // Fecha o scanner Assim que o usúario terminou de dar os valores
    }
}
