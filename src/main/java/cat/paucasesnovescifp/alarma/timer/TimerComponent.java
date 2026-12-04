package cat.paucasesnovescifp.alarma.timer;

import java.io.Serializable;
import javax.swing.JLabel;
import java.awt.Graphics;
import static java.lang.Thread.sleep;
import java.time.LocalTime;
import javax.swing.event.AncestorEvent;
import javax.swing.event.AncestorListener;
import static javax.swing.JOptionPane.showMessageDialog;

public class TimerComponent extends JLabel implements Serializable {
    private boolean use12HourFormat;
    private boolean alarmEnabled;
    private int alarmaMinuts;
    private int alarmaHores;
    private String alarmaMissatge;
    
    private int curMinuts;
    private int curHores;
    private final Thread updateThread;
    private boolean shouldStopThread;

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
    public boolean getAlarmEnabled() {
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
    public boolean getUse12HourFormat() {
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
        use12HourFormat = false;
        alarmEnabled = false;
        alarmaMinuts = 0;
        alarmaHores = 0;
        alarmaMissatge = "Missatge d'alarma.";
        shouldStopThread = false;
        super();
        setText(fancifyInt(alarmaHores)+":"+fancifyInt(alarmaMinuts));
        
        updateThread = new Thread(() -> {
            try {
                while (!shouldStopThread) {
                    LocalTime curTime = LocalTime.now();
                    if (curTime.getHour() > curHores || curTime.getMinute() > curMinuts) {
                        curHores = curTime.getHour();
                        curMinuts = curTime.getMinute();
                        this.setText(getTimeString(use12HourFormat, curHores, curMinuts));
                        
                        if(alarmEnabled && curHores == alarmaHores && curMinuts == alarmaMinuts) {
                            showMessageDialog(null, "["+getTimeString(use12HourFormat, alarmaHores, alarmaMinuts)+"] "+alarmaMissatge);
                        }
                    }
                    sleep(1000);
                }
            } catch (InterruptedException ex) {
                ex.printStackTrace();
            }
        });
        updateThread.start();
        
        this.addAncestorListener(new AncestorListener() {
            @Override
            public void ancestorMoved(AncestorEvent event) {}
            @Override
            public void ancestorAdded(AncestorEvent event) {}
            
            @Override
            public void ancestorRemoved(AncestorEvent event) {
                shouldStopThread = true;
            }
        });
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
    }
    
    public static String fancifyInt(int x) {
        String strX = String.valueOf(x);
        if(strX.length() < 2) {
            strX = "0"+strX;
        }
        return strX;
    }
    
    public static String getTimeString(boolean use12HourFormat, int hores, int minuts) {
        if(use12HourFormat) {
            return String.valueOf(hores%12)+":"+fancifyInt(minuts)+((hores%12==hores) ? "am" : "pm");
        }
        return String.valueOf(hores)+":"+fancifyInt(minuts);
    }
    
    public void updateTimerText() {
        this.setText(getTimeString(use12HourFormat, curHores, curMinuts));
    }
}
