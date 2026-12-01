public class Main {
    public static void main(String[] args) {
        boolean[][] schedule = new boolean[8][60];
        // make minutes 10-14 avaliable
        for(int i = 10; i < 15; i++) schedule[1][i] = true;
        // make minutes 30-44 avaliable
        for(int i = 30; i < 45; i++) schedule[1][i] = true;
        // make minutes 50-59 avaliable
        for(int i = 50; i < 60; i++) schedule[1][i] = true;
        AppointmentBook a = new AppointmentBook(schedule);
        System.out.println(a.findFreeBlock(2, 15)); // test case
    }
}
