public class Scarf implements KnittedItem {
    private int length;
    public Scarf(int length){
        this.length=length;
    }
    public int getLength(){
        return length;
    }
    @Override
    public void accept(KnittedVisitor visitor){
        visitor.visit(this);
    }
}
