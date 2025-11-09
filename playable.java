public interface playable {
    void play();
    void pause();
    void stop();
    void rewind();
    void fastForward();
    void setVolume(int level);
    public class musicPlayer implements playable{

       public void play() {
           System.out.println("Playing music");
       }

       public void pause() {
           System.out.println("Pausing music");
       }

       public void stop() {
           System.out.println("Stopping music");
       }

       public void rewind() {
           System.out.println("Rewinding music");
       }

       public void fastForward() {
           System.out.println("Fast forwarding music");
       }

       public void setVolume(int level) {
           System.out.println("Setting volume to " + level);
       }

    }
    
} 