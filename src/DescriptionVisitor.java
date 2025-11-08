public class DescriptionVisitor implements KnittedVisitor{
    @Override
    public void visit (Scarf scarf){
        System.out.println("A scarf with length: " + scarf.getLength() + "cm");
    }
    @Override
    public void visit (Hat hat){
        System.out.println("A knitted hat of size: " + hat.getSize() );
    }
    @Override
    public void visit (Sweater sweater){
        System.out.println("A sweater with difficulty level: " + sweater.getDifficulty() + " out of 5." );
    }

}
