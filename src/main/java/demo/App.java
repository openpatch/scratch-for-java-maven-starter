package demo;

import org.openpatch.scratch.Sprite;
import org.openpatch.scratch.Stage;
import org.openpatch.scratch.Window;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        System.out.println("Hello World!");

        Window w = new Window();
        Stage s = new Stage();
        Sprite cat = new Sprite();
        cat.addCostume("idle", "java_cat.png");

        w.setStage(s);
        s.add(cat);
    }
}
