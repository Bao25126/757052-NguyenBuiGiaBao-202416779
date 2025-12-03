package hust.soict.dsai.aims.media;

import java.util.ArrayList;

public class CompactDisc extends Disc implements Playable {
    private String artist;
    private ArrayList<Track> tracks = new ArrayList<>();

    public CompactDisc(int id, String title, String category, float cost, String artist, String director) {
        super(id, title, category, cost, 0, director); // length computed from tracks
        this.artist = artist;
    }

    public String getArtist() { return artist; }

    public void addTrack(Track track) {
        if (track == null) return;
        if (tracks.contains(track)) {
            System.out.println("Track already exists: " + track.getTitle());
        } else {
            tracks.add(track);
        }
    }

    public void removeTrack(Track track) {
        if (track == null) return;
        if (!tracks.contains(track)) {
            System.out.println("Track not found: " + (track.getTitle()));
        } else {
            tracks.remove(track);
        }
    }

    @Override
    public int getLength() {
        int sum = 0;
        for (Track t : tracks) sum += t.getLength();
        return sum;
    }

    @Override
    public void play() {
        int len = getLength();
        if (len <= 0) {
            System.out.println("Cannot play CD: " + getTitle() + " (length <= 0)");
            return;
        }
        System.out.println("Playing CD: " + getTitle());
        System.out.println("Artist: " + artist);
        System.out.println("CD length: " + len);
        for (Track t : tracks) {
            t.play();
        }
    }

    @Override
    public String toString() {
        return "CD - " + super.toString() + String.format(" | Artist:%s | Tracks:%d", artist, tracks.size());
    }
}
