package Collections;
import java.util.*;

public class MusicPlaylist {
String name;
Set<String> playlist=new HashSet<>();
//MusicPlaylist(String name){
//	this.name=name;
//}
public void addSongs(String s) {
	 if (playlist.add(s)) {
         System.out.println(s+ " added to My Favorites playlist.");
     } else {
         System.out.println(s + " is already in the playlist!");
     }
}
public void removeSong(String s) {
	  if (playlist.remove(s)) {
          System.out.println(s + " removed from My Favorites playlist.");
      } else {
          System.out.println(s + " not found in the playlist.");
      }
}
public void checkSong(String s) {
	if(playlist.contains(s)) {
		System.out.println(s+" Already exists");
		playlist.remove(s);
	}
}

public void displayPlaylist() {
	System.out.println("Playlist: My Favorites");
	for(String s:playlist)
	System.out.println("-"+s);
}

}
