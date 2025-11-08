public class Hat implements KnittedItem {
    private int size;
    public Hat(int size){
        this.size=size;
    }
    public int getSize(){
        return size;
    }
    @Override
    public void accept(KnittedVisitor visitor){
        visitor.visit(this);
    }
}
