import java.util.Random;

public class Main {

    public static void main(String[] args) {

        Random random = new Random();

        double distancia = 350.0;
        int dia = 1;

        System.out.println("DIARIO DEL VIAJE DE MARCO");
        System.out.println("=========================");

        while (distancia > 0) {

            System.out.println("DIA " + dia);

            // ===================== MARCO =====================
            double horasMarco = 8 + random.nextDouble() * 2; // 8 a 10 horas
            double velocidadMarco = 10 + random.nextDouble() * 5; // 10 a 15 km/h

            double climaMarco = random.nextDouble();

            if (climaMarco < 0.10) {
                velocidadMarco *= 0.25;
                System.out.println("¡Ha llovido muchísimo!");
            } else if (climaMarco < 0.40) {
                velocidadMarco *= 0.75;
                System.out.println("Ha llovido un poco");
            } else {
                System.out.println("Ha hecho un buen día");
            }

            // Mono Amedio
            boolean amedioEscapa = random.nextDouble() < 0.15;
            boolean amedioCansa = random.nextDouble() < 0.25;

            if (amedioEscapa) {
                horasMarco -= 2;
                System.out.println("¡He perdido tiempo buscando a Amedio!");
            }

            if (amedioCansa) {
                velocidadMarco *= 0.90;
            }

            if (horasMarco < 0) {
                horasMarco = 0;
            }

            double avanceMarco = horasMarco * velocidadMarco;

            System.out.printf(
                "Avance %.2f horas a %.2f Km/h recorriendo %.2f Km%n%n",
                horasMarco, velocidadMarco, avanceMarco
            );

            // ===================== MADRE =====================
            double horasMadre = 6 + random.nextDouble() * 3; // 6 a 9 horas
            double velocidadMadre = 6 + random.nextDouble() * 3; // 6 a 9 km/h

            double climaMadre = random.nextDouble();

            if (climaMadre < 0.10) {
                velocidadMadre *= 0.50;
                System.out.println("¡A mamá le ha llovido muchísimo!");
            } else if (climaMadre < 0.40) {
                velocidadMadre *= 0.75;
                System.out.println("A mamá le ha llovido un poco");
            } else {
                System.out.println("A mamá le ha hecho un buen día");
            }

            double avanceMadre = horasMadre * velocidadMadre;

            System.out.printf(
                "Mama pudo avanzar %.2f horas a %.2f Km/h recorriendo %.2f Km%n",
                horasMadre, velocidadMadre, avanceMadre
            );

            // ===================== DISTANCIA =====================
            distancia = distancia - avanceMarco + avanceMadre;

            // Evento especial (Pregunta 1.1.1)
            if (distancia < 50 && distancia > 0) {
                if (random.nextDouble() < 0.50) {
                    System.out.println("A Marco le dicen que han visto a su mamá, y rompe a correr!!!");
                    distancia -= 25;
                }
            }

            if (distancia < 0) {
                distancia = 0;
            }

            System.out.printf(
                "Al final del día %d la distancia entre Marco y su Madre es de %.2f Km%n",
                dia, distancia
            );

            System.out.println("- - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -");

            dia++;
        }

        System.out.println("************************************************************");
        System.out.println("Al final del día " + (dia - 1) + " Marco encuentra a su madre!!!");
    }
}

