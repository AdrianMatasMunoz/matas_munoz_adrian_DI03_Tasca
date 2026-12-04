package cat.paucasesnovescifp.alarma.timer;

import java.io.Serializable;
import javax.swing.JLabel;

public class TimerComponent extends JLabel implements Serializable {
    private boolean use12HourFormat;
    private boolean alarmEnabled;
    private int alarmaMinuts;
    private int alarmaHores;
    private String alarmaMissatge;

    /**
     * Get the value of alarmaMissatge
     *
     * @return the value of alarmaMissatge
     */
    public String getAlarmaMissatge() {
        return alarmaMissatge;
    }

    /**
     * Set the value of alarmaMissatge
     *
     * @param alarmaMissatge new value of alarmaMissatge
     */
    public void setAlarmaMissatge(String alarmaMissatge) {
        this.alarmaMissatge = alarmaMissatge;
    }


    /**
     * Get the value of alarmaHores
     *
     * @return the value of alarmaHores
     */
    public int getAlarmaHores() {
        return alarmaHores;
    }

    /**
     * Set the value of alarmaHores
     *
     * @param alarmaHores new value of alarmaHores
     */
    public void setAlarmaHores(int alarmaHores) {
        if(alarmaHores < 0 || alarmaHores >= 24) {
            throw new IllegalArgumentException("Les hores de l'alarma ha de ser un valor entre 0 (inclusiu) i 24 (exclusiu).");
        }
        this.alarmaHores = alarmaHores;
    }


    /**
     * Get the value of alarmaMinuts
     *
     * @return the value of alarmaMinuts
     */
    public int getAlarmaMinuts() {
        return alarmaMinuts;
    }

    /**
     * Set the value of alarmaMinuts
     *
     * @param alarmaMinuts new value of alarmaMinuts
     */
    public void setAlarmaMinuts(int alarmaMinuts) {
        if(alarmaHores < 0 || alarmaHores >= 60) {
            throw new IllegalArgumentException("Els minuts de l'alarma ha de ser un valor entre 0 (inclusiu) i 60 (exclusiu).");
        }
        this.alarmaMinuts = alarmaMinuts;
    }


    /**
     * Get the value of alarmEnabled
     *
     * @return the value of alarmEnabled
     */
    public boolean isAlarmEnabled() {
        return alarmEnabled;
    }

    /**
     * Set the value of alarmEnabled
     *
     * @param alarmEnabled new value of alarmEnabled
     */
    public void setAlarmEnabled(boolean alarmEnabled) {
        this.alarmEnabled = alarmEnabled;
    }


    /**
     * Get the value of use12HourFormat
     *
     * @return the value of use12HourFormat
     */
    public boolean isUse12HourFormat() {
        return use12HourFormat;
    }

    /**
     * Set the value of use12HourFormat
     *
     * @param use12HourFormat new value of use12HourFormat
     */
    public void setUse12HourFormat(boolean use12HourFormat) {
        this.use12HourFormat = use12HourFormat;
    }

    public TimerComponent() {
        this.use12HourFormat = false;
        this.alarmEnabled = false;
        this.alarmaMinuts = 0;
        this.alarmaHores = 0;
        this.alarmaMissatge = "Missatge d'alarma.";
        super();
        setText(fancifyInt(alarmaHores)+":"+fancifyInt(alarmaMinuts));
    }
    
    private String fancifyInt(int x) {
        String strX = String.valueOf(x);
        if(strX.length() < 2) {
            strX = "0"+strX;
        }
        return strX;
    }
}
