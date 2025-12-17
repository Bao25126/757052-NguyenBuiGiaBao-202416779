package hust.soict.dsai.aims.media;

import hust.soict.dsai.aims.exception.PlayerException;

public class DigitalVideoDisc extends Media implements Playable {
    private int length;

    public DigitalVideoDisc(String title, String category, int length, float cost) {
        super(title, category, cost);
        this.length = length;
    }

    public int getLength() { return length; }

    @Override
    public void play() throws PlayerException {
        if (length <= 0) {
            throw new PlayerException("ERROR: DVD length is not positive: " + length);
        }
        System.out.println("Playing DVD: " + getTitle());
        System.out.println("DVD length: " + length);
    }
    public DigitalVideoDisc(String title, String category, float cost) {
    super(title, category, cost);
}

}
