package aggregation;

public class Song {
    private String songId;
    private String title;
    private String duration;
    private String artist;

    public Song(String artist, String duration, String songId, String title) {
        this.artist = artist;
        this.duration = duration;
        this.songId = songId;
        this.title = title;
    }

    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }

    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public String getSongId() {
        return songId;
    }

    public void setSongId(String songId) {
        this.songId = songId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}
