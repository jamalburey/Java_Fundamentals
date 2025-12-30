package java_essentials.Car;

public class StaticKeywordDemo {
    public static void main(String[] args) {
        Friend friend1 = new Friend("Spongebob");
        Friend friend3 = new Friend("Jamal Burey");

        System.out.println(friend1.name);
        System.out.println(Friend.numberOfFriends);

        System.out.println(friend3.name);
        Friend.showFriend();
    }
}
