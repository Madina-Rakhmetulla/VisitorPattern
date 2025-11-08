public class Main {
    public static void main(String[] args) {
        KnittedItem scaf=new Scarf(150);
        KnittedItem hat=new Hat(50);
        KnittedItem sweater=new Sweater(4);
        KnittedVisitor descriptionVisitor=new DescriptionVisitor();
        KnittedVisitor priceVisitor=new PriceVisitor();
        scaf.accept(descriptionVisitor);
        hat.accept(descriptionVisitor);
        sweater.accept(descriptionVisitor);
        scaf.accept(priceVisitor);
        hat.accept(priceVisitor);
        sweater.accept(priceVisitor);
    }
}