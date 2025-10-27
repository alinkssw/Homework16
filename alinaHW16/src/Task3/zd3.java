package Task3;

public class zd3 {
    public static void main(String[] args) {
        FindRepeats check = new FindRepeats();
        int count = check.numberOfRepeats("раз, раз, раз,", "раз");
        System.out.println(count);
    }
}
