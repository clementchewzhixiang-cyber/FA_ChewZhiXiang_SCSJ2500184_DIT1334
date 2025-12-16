
public class dairy {
    private String time;
    private String note;

    public void dairy(String t, String n) {
        this.time = t;
        this.note = n;
    }

    public void show {
        System.out.println("Reminder at " + time + " -");
        System.out.println("Note: " + note);
        System.out.println();
    }

    public static void main(String[] args) {
        dairy d = new dairy("10AM", "Drink water");
        dairy e = new dairy("12AM", "Lunch");
        d.show();
        e.show();
    }
}
