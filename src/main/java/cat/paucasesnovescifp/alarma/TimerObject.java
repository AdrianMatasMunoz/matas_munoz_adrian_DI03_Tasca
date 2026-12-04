package cat.paucasesnovescifp.alarma;

import javax.swing.JComponent;

public class TimerObject extends JComponent {
    private boolean uses12HourFormat = false;
    private boolean alarmEnabled = false;
    private int alarmHour = 0, alarmMinute = 0;
    private String alarmMessage = "L'alarma ha sonat.";
    
    public TimerObject() {
        super();
    }
    
    public boolean is12HourFormat() {
        return uses12HourFormat;
    }
    
    // Separats per més aclariment al codi
    public void set12HourFormat() {
        uses12HourFormat = true;
    }
    
    public void set24HourFormat() {
        uses12HourFormat = false;
    }
    
    public boolean isAlarmEnabled() {
        return alarmEnabled;
    }
    
    public void enableAlarm() {
        alarmEnabled = true;
    }
    
    public void disableAlarm() {
        alarmEnabled = false;
    }
    
    public int getAlarmHour() {
        return alarmHour;
    }
    
    public void setAlarmHour(int value) throws IllegalArgumentException {
        if(value < 0 || value >= 24) {
            throw new IllegalArgumentException("No es pot establir l'hora \""+value+"\" a l'alarma.\nHa de ser un valor entre 0 (inclusiu) i 24 (exclusiu).");
        }
        alarmHour = value;
    }
    
    public int getAlarmMinute() {
        return alarmMinute;
    }
    
    public void setAlarmMinute(int value) throws IllegalArgumentException {
        if(value < 0 || value >= 60) {
            throw new IllegalArgumentException("No es pot establir el minut \""+value+"\" a l'alarma.\nHa de ser un valor entre 0 (inclusiu) i 60 (exclusiu).");
        }
        alarmMinute = value;
    }
    
    public String getAlarmMessage() {
        return alarmMessage;
    }
    
    public void setAlarmMessage(String value) {
        alarmMessage = value;
    }
}
