public class Sweater implements KnittedItem {
    private int difficulty;
    public Sweater(int difficulty){
        this.difficulty=difficulty;
    }
    public int getDifficulty(){
        return difficulty;
    }
    @Override
    public void accept(KnittedVisitor visitor){
        visitor.visit(this);
    }
}
