public class PriceVisitor implements KnittedVisitor{
    @Override
    public void visit(Scarf scarf) {
        int price = scarf.getLength() * 50;
        System.out.println("Scarf price:" + price + "tg");
    }
    @Override
    public void visit(Hat hat) {
        int price = hat.getSize() * 100;
        System.out.println("Hat price:" + price + "tg");
    }
    @Override
    public void visit(Sweater sweater) {
        int price = sweater.getDifficulty()* 2000;
        System.out.println("Sweater price:" + price + "tg");
    }


}
