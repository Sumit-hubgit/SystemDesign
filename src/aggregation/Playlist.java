package aggregation;

import java.util.ArrayList;
import java.util.List;

public class Playlist {
    private String playlistId;
    private String name;
    private List<Song>songs;

    public Playlist(String name, String playlistId) {
        this.name = name;
        this.playlistId = playlistId;
        this.songs = new ArrayList<>();
    }
    public void addSong(Song song){
        songs.add(song);
    }
    public List<Song> listofSongs(Playlist playlist){
        return playlist.songs;
    }
    public void displayPlaylist(Playlist playlist){
        List<Song>songs = listofSongs(playlist);
        for (int i = 0; i <songs.size() ; i++) {
            System.out.println(songs.get(i).getTitle());
        }
    }
    public void removeSong(Song song){
        songs.remove(song);
    }
}
