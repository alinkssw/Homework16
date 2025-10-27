public class TextEditor {

    private boolean isCapsLock = false;

    public void capsLock() {
        if (isCapsLock == false){
            isCapsLock=true;
        }
        else{
            isCapsLock = false;
        }
    }

    public void print(String str) {
        if (isCapsLock = false){
            System.out.println(str);
        }
        else {
            System.out.println(str.toUpperCase());
        }
        // а здесь нужно распечатать строку или в верхнем регистре, или без изменений, учитывая флаг
    }
}
