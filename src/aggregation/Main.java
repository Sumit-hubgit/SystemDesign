package aggregation;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        Song faasle = new Song("Khwaish","5","123","Faasle");
        Song terebin = new Song("Arijit","4","1234","terebin");
        Song beilever = new Song("Imagin Dragons","4","12345","beilever");
        Song unstopabble = new Song("Sia","3","122","unstopabble");


        Playlist sad = new Playlist("Sad","1");
        Playlist motiv = new Playlist("Motivational","2");
        
        sad.addSong(faasle);
        sad.addSong(terebin);
        
        motiv.addSong(beilever);
        motiv.addSong(unstopabble);

        sad.displayPlaylist(sad);
        sad.removeSong(faasle);


        System.out.println("--------");

        sad.displayPlaylist(sad);

    }
}
