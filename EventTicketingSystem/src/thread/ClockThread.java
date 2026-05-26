package thread;

import javax.swing.JLabel;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ClockThread extends Thread {

    JLabel label;

    public ClockThread(JLabel label) {

        this.label = label;
    }

    @Override
    public void run() {

        while(true) {

            try {

                SimpleDateFormat sdf =
                        new SimpleDateFormat(
                                "HH:mm:ss"
                        );

                String time =
                        sdf.format(new Date());

                label.setText(time);

                Thread.sleep(1000);

            } catch (Exception e) {

                System.out.println(e.getMessage());
            }
        }
    }
}