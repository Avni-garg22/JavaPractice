package Collections;
import java.util.*;

public class MusicPlaylistDriver {
	public static void main(String[] args) {
		MusicPlaylist m=new MusicPlaylist();
		m.addSongs("Shape of you");
		m.addSongs("Blinding Lights");
		
		m.displayPlaylist();
		m.removeSong("Blinding Lights");
		m.displayPlaylist();
		
}
}