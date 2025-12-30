package java_essentials.Composition;

public class Engine {

    String type;

    Engine(String type) {
        this.type = type;
    }

    void start() {
        System.out.println("Cold Start Audio...... Vroooooommmm");
    }
}
