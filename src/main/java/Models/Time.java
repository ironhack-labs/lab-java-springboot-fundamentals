package Models;

public class Time {

    private String time;
    private String date;
    private String dayOfWeek;

    public Time(String time, String dayOfWeek, String date) {
        this.time = time;
        this.dayOfWeek = dayOfWeek;
        this.date = date;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getDayOfWeek() {
        return dayOfWeek;
    }

    public void setDayOfWeek(String dayOfWeek) {
        this.dayOfWeek = dayOfWeek;
    }

    @Override
    public String toString() {
        return "Time" + time +" " + date + " " + dayOfWeek;
    }
}




