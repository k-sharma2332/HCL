import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class MediaPlayer {
    static class SongNode {
        String songName;
        SongNode prev;
        SongNode next;

        SongNode(String songName) {
            this.songName = songName;
        }
    }

    static class Playlist {
        SongNode head;
        SongNode tail;
        SongNode currentSong;

        public void addSong(String songName) {
            SongNode newSong = new SongNode(songName);
            if (head == null) {
                head = tail = newSong;
                currentSong = head;
                return;
            }
            tail.next = newSong;
            newSong.prev = tail;
            tail = newSong;
        }

        public void displayPlaylist() {
            if (head == null) {
                System.out.println("Playlist is empty.");
                return;
            }
            System.out.println("\nPlaylist:");

            SongNode temp = head;
            while (temp != null) {
                if (temp == currentSong) {
                    System.out.println(" " + temp.songName + " (CURRENT)");
                } else {
                    System.out.println(" " + temp.songName);
                }
                temp = temp.next;
            }
            System.out.println();
        }

        public void repeatSong() {
            if (currentSong == null) {
                System.out.println("No song available.");
                return;
            }
            System.out.println("Repeating: " + currentSong.songName);
        }

        public void nextSong() {
            if (currentSong == null) {
                System.out.println("Playlist is empty.");
                return;
            }
            if (currentSong.next == null) {
                System.out.println("You are already at the last song.");
                return;
            }
            currentSong = currentSong.next;
            System.out.println("Now Playing: " + currentSong.songName);
        }

        public void previousSong() {
            if (currentSong == null) {
                System.out.println("Playlist is empty.");
                return;
            }
            if (currentSong.prev == null) {
                System.out.println("You are already at the first song.");
                return;
            }
            currentSong = currentSong.prev;
            System.out.println("Now Playing: " + currentSong.songName);
        }

        public void shufflePlaylist() {
            if (head == null) {
                System.out.println("Playlist is empty.");
                return;
            }

            ArrayList<String> songs = new ArrayList<>();
            SongNode temp = head;
            while (temp != null) {
                songs.add(temp.songName);
                temp = temp.next;
            }

            Collections.shuffle(songs);
            System.out.println("\nShuffle Playlist:");
            for (String song : songs) {
                System.out.println(song);
            }
            System.out.println();
        }

        public void showCurrentSong() {
            if (currentSong == null) {
                System.out.println("No song is available.");
                return;
            }
            System.out.println("Current Song: " + currentSong.songName);
        }
    }

    public static void main(String[] args) {
        Playlist playlist = new Playlist();
        playlist.addSong("Shape of You");
        playlist.addSong("Attention");
        playlist.addSong("Espresso");
        playlist.addSong("Manchild");
        playlist.addSong("Deja Vu");

        Scanner sc = new Scanner(System.in);

        System.out.println("==================");
        System.out.println("TERMINAL MUSIC PLAYER");
        System.out.println("==================");
        System.out.println("\nCommands");
        System.out.println("next");
        System.out.println("prev");
        System.out.println("repeat");
        System.out.println("shuffle");
        System.out.println("display");
        System.out.println("current");
        System.out.println("exit");

        playlist.showCurrentSong();

        while (true) {
            System.out.println("\nEnter Command:");
            String command = sc.nextLine().trim().toLowerCase();

            switch (command) {
                case "next":
                    playlist.nextSong();
                    break;
                case "prev":
                    playlist.previousSong();
                    break;
                case "repeat":
                    playlist.repeatSong();
                    break;
                case "shuffle":
                    playlist.shufflePlaylist();
                    break;
                case "display":
                    playlist.displayPlaylist();
                    break;
                case "current":
                    playlist.showCurrentSong();
                    break;
                case "exit":
                    System.out.println("Exiting Music Player...");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid Command");
            }
        }
    }
}
