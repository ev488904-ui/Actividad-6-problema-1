import java.util.Comparator;

public class LoteComparatorCosto implements Comparator<Lote> {

    @Override
    public int compare(Lote l1, Lote l2) {

        return Float.compare(
                l1.calcularCostoLote(),
                l2.calcularCostoLote());
    }
}