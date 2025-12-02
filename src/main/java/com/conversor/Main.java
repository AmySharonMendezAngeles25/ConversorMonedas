package com.conversor;

import com.conversor.models.ConversionResultado;
import com.conversor.models.LatestRates;
import com.conversor.service.CurrencyService;
import java.io.IOException;
import java.sql.SQLOutput;
import java.util.Scanner;

public class Main {

    // CODIGOS DE COLOR (SOLO FUNCIONAN EN WINDOWS)
    public static final String RESET = "\u001B[0m";
    public static final String CYAN = "\u001B[36m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String BLUE = "\u001B[34m";
    public static final String PURPLE = "\u001B[35m";


    public static void main(String[] args) throws IOException {

        Scanner input = new Scanner(System.in);
        CurrencyService service = new CurrencyService();
        while (true) {

            System.out.println(CYAN +
                    "\n===================================================");
            System.out.println("         CONVERSOR DE MONEDAS   ");
            System.out.println("==================================================" + RESET);

            System.out.print(YELLOW + " Moneda origen (ej: USD): " + RESET);
            String base = input.nextLine().toUpperCase();

            System.out.print(YELLOW + "Moneda destino (ej:MXN): " + RESET);
            String target = input.nextLine().toUpperCase();

            System.out.print(YELLOW + "Cantidad a convertir: " + RESET);
            double amount = input.nextDouble();
            input.nextLine();

            ConversionResultado r = service.convertir(base, target, amount);
            System.out.println(GREEN +
                    "\n====================================================");
            System.out.println("                 RESULTADO");
            System.out.println("===================================================" + RESET);

            System.out.println(BLUE + " ♦ De:      " + RESET + r.getBaseCode());
            System.out.println(BLUE + " ♦ A :      " + RESET + r.getTargetCode());
            System.out.println(BLUE + " ♦ Tasa     " + RESET + r.getConversionRate());
            System.out.println(BLUE + "♦ Total     " + RESET + r.getConversionResult());

            System.out.println(PURPLE +
                    "\n=================================================");
            System.out.println("¿Quieres ver todas las tasas desde " + base + "? (si/no) ");
            System.out.println("======================================" + RESET);

            String answer = input.nextLine();

            if (answer.equalsIgnoreCase("si")) {
                LatestRates latest = service.obtenerLatest(base);

                System.out.println(CYAN +
                        "\n ==================================================");
                System.out.println("       TODAS LAS TASAS DESDE " + latest.getBaseCode());
                System.out.println(" ========================================== " + RESET);

                latest.getConversionRates().forEach((moneda, tasa) -> {
                    System.out.println(YELLOW + moneda + RESET + " : " + GREEN + tasa + RESET);
                });
            }
            System.out.println(PURPLE +
                    "\n¿Deseas realizar otra conversion? (si/no): " + RESET);
            String again = input.nextLine();
            if (!again.equalsIgnoreCase("si")) {
                System.out.println(GREEN + "GRACIAS POR USAR EL CONVERSOR. VUELVE PRONTO!" + RESET);
                break;
            }
        }
    }
}
