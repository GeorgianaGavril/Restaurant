package restaurant.gavril.georgiana.utils;

/**
 * Clasă de tip excepție pentru situația în care funcția statică din PanelFactory
 * primește un parametru care nu se încadrează în variantele din switch ("menu", "cart", "end").
 */
public class UnknownCardLayoutTypeException extends Throwable {
    public UnknownCardLayoutTypeException(String s) {
        System.out.println(s);
    }
}
