public class Main {
    public static void main(String[] args) {
        boolean[][] schedule = new boolean[8][60];
        // make minutes 10-14 avaliable in period 2
        for(int i = 10; i < 15; i++) schedule[1][i] = true;
        // make minutes 30-44 avaliable in period 2
        for(int i = 30; i < 45; i++) schedule[1][i] = true;
        // make minutes 50-59 avaliable in period 2
        for(int i = 50; i < 60; i++) schedule[1][i] = true;
        AppointmentBook a = new AppointmentBook(schedule);
        System.out.println(a.findFreeBlock(2, 15));
        schedule = new boolean[8][60];
        for(int i = 25; i < 30; i++) schedule[1][i] = true;
        for(int i = 0; i < 15; i++) schedule[2][i] = true;
        for(int i = 41; i < 60; i++) schedule[2][i] = true;
        for(int i = 5; i < 30; i++) schedule[3][i] = true;
        for(int i = 44; i < 60; i++) schedule[3][i] = true;
        AppointmentBook b = new AppointmentBook(schedule);
    }
}
