import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        try {

            Prenda camisa = new Prenda(
                    "Camisa Formal",
                    "Algodón",
                    300.0f,
                    500.0f,
                    "Masculino",
                    "Invierno"
            );

            Lote lote1 = new Lote(
                    1,
                    100,
                    LocalDate.of(2026, 3, 1),
                    camisa
            );

            Lote lote2 = new Lote(
                    2,
                    200,
                    LocalDate.of(2026, 2, 1),
                    camisa
            );

            System.out.println("DATOS PRENDA");
            System.out.println(camisa);

            System.out.println("\nLOTES");

            for (Lote l : camisa.obtenerLotes()) {
                System.out.println(l);
            }

            System.out.println("\n¿Lotes iguales?");
            System.out.println(lote1.equals(lote2));

            List<Lote> lista =
                    new ArrayList<>(camisa.obtenerLotes());

            Collections.sort(lista);

            System.out.println("\nOrdenados por fecha:");

            lista.forEach(System.out::println);

            lista.sort(new LoteComparatorCosto());

            System.out.println("\nOrdenados por costo:");

            lista.forEach(System.out::println);

        }

        catch (GeneroInvalidoException e) {

            System.out.println("ERROR: " + e.getMessage());
        }

        catch (TemporadaInvalidaException e) {

            System.out.println("ERROR: " + e.getMessage());
        }

        catch (CostoProduccionException e) {

            System.out.println("ERROR: " + e.getMessage());
        }

        catch (NumeroPiezasException e) {

            System.out.println("ERROR: " + e.getMessage());
        }
    }
}
