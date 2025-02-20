package Animation;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class AnimationPanel extends JPanel {
    private List<Transport> transports;

    public AnimationPanel() {
        transports = new ArrayList<>();
        setOpaque(false);
    }
    public void addTransport(Transport transport) {
        transports.add(transport);

        Timer timer = new Timer(30, e -> {
            boolean animationComplete = transport.move();
            if (animationComplete) {
                ((Timer) e.getSource()).stop();
                transports.remove(transport);
            }
            repaint();
        });
        timer.start();
    }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        for (Transport transport : transports) {
            transport.draw(g2d);
        }
    }


}

