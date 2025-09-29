public class HelloWorld {
    private String string;

    public HelloWorld() {
        string = "Hello World!";
    }

    public HelloWorld(String string) {
        this.string = string;
    }
    public String getString() {
        return string;
    }

    public void setString(String string) {
        this.string = string;
    }

    public String toString() {
        return string;
    }
}
