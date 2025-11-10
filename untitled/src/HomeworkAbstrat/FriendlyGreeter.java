package HomeworkAbstrat;

public class FriendlyGreeter implements Greeter {
    @Override
    public String greet(String name) {
        return "Hi" + name;
    }
}
