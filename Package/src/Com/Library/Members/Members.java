package Com.Library.Members;

public class Members {
    String name;

    public Members(String name) {
        this.name = name;
    }

    public void register() {
        System.out.println("Member Registered: " + name);
    }
}
