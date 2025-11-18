import javax.swing.*;
import java.util.*;
import java.awt.*;

public class window {

    JFrame window = new JFrame();
    static final int WIDTH = 650;
    static final int HEIGHT = 400;
    Random random = new Random();

    window(){

        window.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        window.setTitle("Pop_Up");
        //window.setLocationRelativeTo(null);
        window.setSize(new Dimension(WIDTH,HEIGHT));
        //window.setVisible(false);

    }

    /*
     *A small yet strong program on how to make pop-ups
     * We can make a lot of improvements like JFrame.DO_NOTHING_ON_CLOSE, additional methods or even files using FileWriter or BufferWriter: use whatever makes you happy :)
     * I am happy that now everyone starts coding in java, because public static void main(Strings[] args){} is optional :)
     */

    public void my_window(){

        while(true){
            window.setLocation(random.nextInt(),random.nextInt());
            window.setVisible(true);
        }
    }
}
