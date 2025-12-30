package java_essentials.Car;

public class Friend {
    String name;
    static int numberOfFriends;

    Friend(String name) {
        this.name = name;
        numberOfFriends++;
    }

    static void showFriend() {
        System.out.println("You have " + numberOfFriends + " total friends.");
    }
}
