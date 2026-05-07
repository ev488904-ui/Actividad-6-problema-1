import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Prenda implements Comparable<Prenda> {

    private String modelo;
    private String tela;
    private float costoProduccion;
    private float limiteCosto;
    private String genero;
    private String temporada;
    private List<Lote> lotes;

    public Prenda(String modelo,
                  String tela,
                  float costoProduccion,
                  float limiteCosto,
                  String genero,
                  String temporada)

            throws GeneroInvalidoException,
            TemporadaInvalidaException,
            CostoProduccionException {

        validarGenero(genero);
        validarTemporada(temporada);
        validarCosto(costoProduccion, limiteCosto);

        this.modelo = modelo;
        this.tela = tela;
        this.costoProduccion = costoProduccion;
        this.limiteCosto = limiteCosto;
        this.genero = genero;
        this.temporada = temporada;
        this.lotes = new ArrayList<>();
    }

    private void validarGenero(String genero)
            throws GeneroInvalidoException {

        if (!genero.equalsIgnoreCase("Masculino") &&
                !genero.equalsIgnoreCase("Femenino") &&
                !genero.equalsIgnoreCase("Mixto")) {

            throw new GeneroInvalidoException(
                    "Genero inválido. Solo Masculino, Femenino o Mixto.");
        }
    }

    private void validarTemporada(String temporada)
            throws TemporadaInvalidaException {

        if (!temporada.equalsIgnoreCase("Primavera") &&
                !temporada.equalsIgnoreCase("Verano") &&
                !temporada.equalsIgnoreCase("Otoño") &&
                !temporada.equalsIgnoreCase("Invierno")) {

            throw new TemporadaInvalidaException(
                    "Temporada inválida.");
        }
    }

    private void validarCosto(float costo, float limite)
            throws CostoProduccionException {

        if (costo > limite) {

            throw new CostoProduccionException(
                    "El costo excede el límite permitido.");
        }
    }

    public void agregarLote(Lote lote) {
        lotes.add(lote);
    }

    public List<Lote> obtenerLotes() {
        return lotes;
    }

    public float calcularPrecioVenta() {
        return costoProduccion * 1.15f;
    }

    public float getCostoProduccion() {
        return costoProduccion;
    }

    public String getModelo() {
        return modelo;
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) return true;

        if (!(obj instanceof Prenda))
            return false;

        Prenda otra = (Prenda) obj;

        return Objects.equals(modelo, otra.modelo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(modelo);
    }

    @Override
    public int compareTo(Prenda otra) {
        return this.modelo.compareTo(otra.modelo);
    }

    @Override
    public String toString() {

        return "Modelo: " + modelo +
                "\nTela: " + tela +
                "\nCosto Producción: $" + costoProduccion +
                "\nPrecio Venta: $" + calcularPrecioVenta() +
                "\nGenero: " + genero +
                "\nTemporada: " + temporada;
    }
}
