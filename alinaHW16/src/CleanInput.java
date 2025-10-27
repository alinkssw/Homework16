public class CleanInput {
    public String fixString(String str) {
        if (str.isBlank()) {
            System.out.println("Вы забыли что-то написать");
            return null;
        }
        else
            return str.trim();
    }
}
