package Pertemuan10;

// Abstract class
abstract class Media {
    abstract void play();
}

class Song extends Media { // Subclass
    @Override
    void play() {
        System.out.println("Play song");
    }

    void setEqualizer(int level) {
        System.out.println("Equalizer level: " + level);
    }
}

class Video extends Media { // Subclass
    @Override
    void play() {
        System.out.println("Play video");
    }

    void setSubtitle(boolean on) {
        System.out.println("Subtitle: " + on);
    }
}

class Podcast extends Media { // Subclass
    @Override
    void play() {
        System.out.println("Play podcast");
    }

    void setSpeed(double s) {
        System.out.println("Playback speed: " + s);
    }
}

public class Main4 {
    public static void main(String[] args) {

        // Upcasting
        Media[] playlist = {
            new Song(),
            new Video(),
            new Podcast(),
            new Song()
        };

        // Polimorfisme runtime
        for (Media media : playlist) {
            media.play();

            // Downcasting aman menggunakan instanceof
            if (media instanceof Song) {
                Song lagu = (Song) media;
                lagu.setEqualizer(5);

            } else if (media instanceof Video) {
                Video video = (Video) media;
                video.setSubtitle(true);

            } else if (media instanceof Podcast) {
                Podcast podcast = (Podcast) media;
                podcast.setSpeed(1.5); 
            }

            System.out.println();
        }
    }
}
