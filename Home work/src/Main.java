import java.util.HashMap;
import java.util.HashSet;
//Зaдача  2  от Data structures
public class Main {
    public static void main(String[] args) {
        System.out.println("Execute hashSet");
        hashSet();
    }

    public static void hashSet() {
        HashSet<String> guestList = new HashSet<String>();
        guestList.add("A.Butler");
        guestList.add("R.Donovan");
        guestList.add("B.Forks");
        guestList.add("K.Keller");
        guestList.add("R.Challenger");
        guestList.add("S.Adams");
        guestList.add("P.Redford");
        guestList.add("O.Scatter");
        guestList.add("N.Cole");
        guestList.add("D.Donovan");

        System.out.println("Is A.Butler added to guestlist hashSet:" + guestList.add("A.Butler"));
        System.out.println("Do we have K.Keller in the guestlist hashSet:" + guestList.contains("K.Keller"));
        System.out.println("Have you remove have N.Cole in the guestlist hashSet:" + guestList.remove("N.Cole"));
        System.out.println("Guest List:");
        for (String guest : guestList) {
            System.out.println(guest);
        }
    }
}