package oop_java.inheritence.abstraction.example1.example3;

public abstract class Pet {

    protected String voice;
    private int pawsCount;

    public Pet(String voice) {
        this.voice = voice;
    }

    public String giveVoice() {
        return voice;
    }

    public int getPawsCount(){
        return pawsCount;
    }

    public void setPawsCount(int pawsCount) {
        this.pawsCount = pawsCount;
    }

    public void sleep() {

        System.out.println("Сплю");
    }

    public void play() {

        System.out.println("Играю");
    }
}
