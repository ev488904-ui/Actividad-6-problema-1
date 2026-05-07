import java.time.LocalDate;
import java.util.Objects;

public class Lote implements Comparable<Lote> {

    private int numeroLote;
    private int numeroPiezas;
    private LocalDate fechaFabricacion;
    private Prenda prenda;

    public Lote(int numeroLote,
                int numeroPiezas,
                LocalDate fechaFabricacion,
                Prenda prenda)

            throws NumeroPiezasException {

        validarNumeroPiezas(numeroPiezas);

        this.numeroLote = numeroLote;
        this.numeroPiezas = numeroPiezas;
        this.fechaFabricacion = fechaFabricacion;
        this.prenda = prenda;

        prenda.agregarLote(this);
    }

    private void validarNumeroPiezas(int piezas)
            throws NumeroPiezasException {

        if (piezas < 50 || piezas > 350) {

            throw new NumeroPiezasException(
                    "El número de piezas debe estar entre 50 y 350.");
        }
    }

    public int getNumeroLote() {
        return numeroLote;
    }

    public float calcularCostoLote() {
        return numeroPiezas * prenda.getCostoProduccion();
    }

    public float calcularMontoRecuperacion() {

        float precioLotePorPieza =
                prenda.getCostoProduccion() * 1.05f;

        return numeroPiezas * precioLotePorPieza;
    }

    public LocalDate getFechaFabricacion() {
        return fechaFabricacion;
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) return true;

        if (!(obj instanceof Lote))
            return false;

        Lote otro = (Lote) obj;

        return numeroLote == otro.numeroLote;
    }

    @Override
    public int hashCode() {
        return Objects.hash(numeroLote);
    }

    @Override
    public int compareTo(Lote otro) {
        return this.fechaFabricacion.compareTo(otro.fechaFabricacion);
    }

    @Override
    public String toString() {

        return "Lote #" + numeroLote +
                " | Piezas: " + numeroPiezas +
                " | Fecha: " + fechaFabricacion +
                " | Costo: $" + calcularCostoLote() +
                " | Recuperación: $" + calcularMontoRecuperacion();
    }
}