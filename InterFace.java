 interface Camera {
    void takePhoto();
}
 interface MusicPlayer {
    void playMusic();
    
}
interface GPS{
    void navigate(String location);
}
class SmartPhone implements Camera,MusicPlayer,GPS{
    @Override
    public void takePhoto(){
        System.out.println("Camera is taking some Photos. ");
    }
    @Override
    public void playMusic(){
        System.out.println("Music has been playing by the MusicPlayer.");
    }
    @Override
    public void navigate(String l){
        System.out.println("Go to that "+l+" Location shown by GPS(Global Positioning System).");
    }
}

public class InterFace {
    public static void main(String[] args) {
        SmartPhone sp = new SmartPhone();
        sp.takePhoto();sp.playMusic();sp.navigate("MaruthiNagar,Korlagunta");
    }
    
}
