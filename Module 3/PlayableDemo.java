// Interface: a contract that says WHAT must be done, not HOW
interface Playable {

    void play();    // implicitly public and abstract
    void pause();
}

class MusicPlayer implements Playable {

    // Implementing methods must be declared public
    @Override
    public void play() {
        System.out.println("Music is playing...");
    }

    @Override
    public void pause() {
        System.out.println("Music is paused.");
    }
}

class VideoPlayer implements Playable {

    @Override
    public void play() {
        System.out.println("Video is playing...");
    }

    @Override
    public void pause() {
        System.out.println("Video is paused.");
    }
}

public class PlayableDemo {

    public static void main(String[] args) {

        // Interface references, class objects
        Playable music = new MusicPlayer();
        Playable video = new VideoPlayer();

        System.out.println("=== Music Player ===");
        music.play();
        music.pause();

        System.out.println("\n=== Video Player ===");
        video.play();
        video.pause();
    }
}