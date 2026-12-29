package oop_java.abstraction.example3;

public abstract class Pet {

    private String voice;
    private int pawsCount;

    public Pet(String voice, int pawsCount) {
        this.voice = voice;
        this.pawsCount = pawsCount;
    }

    public String giveVoice() {
        return voice;
    }

    public int getPawsCount(){
        return pawsCount;
    }

    public void sleep() {

        System.out.println("Сплю");
    }

    public void play() {

        System.out.println("Играю");
    }
}
