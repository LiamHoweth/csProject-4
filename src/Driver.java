import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import javax.imageio.ImageIO;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.Timer;

public class Driver {
    private Timer animation;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                createWindow().setVisible(true);
            } catch (IOException | NumberFormatException error) {
                JOptionPane.showMessageDialog(null, error.getMessage(),
                        "Could not open Project 4", JOptionPane.ERROR_MESSAGE);
                System.exit(1);
            }
        });
    }

    static JFrame createWindow() throws IOException {
        return new Driver().buildWindow();
    }

    private JFrame buildWindow() throws IOException {
        String name = Files.readString(Path.of("student-name.txt")).strip();
        TripPoint.readFile("triplog.csv");
        List<TripPoint> fullTrip = TripPoint.getTrip();
        if (fullTrip.isEmpty()) {
            throw new IOException("triplog.csv does not contain any GPS points.");
        }
        TripPoint.h1StopDetection();
        List<TripPoint> movingTrip = TripPoint.getMovingTrip();
        RouteMap map = new RouteMap(readImage("assets/route-basemap.png"), readImage("raccoon.png"));

        JComboBox<Integer> duration = new JComboBox<>(new Integer[] {15, 30, 60, 90});
        JCheckBox includeStops = new JCheckBox("Include stops");
        JButton play = new JButton("Play / Restart");
        play.addActionListener(event -> {
            List<TripPoint> route = includeStops.isSelected() ? fullTrip : movingTrip;
            int seconds = (Integer) duration.getSelectedItem();
            startPlayback(map, route, seconds);
        });

        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 10));
        JLabel durationLabel = new JLabel("Animation time (seconds)");
        durationLabel.setLabelFor(duration);
        controls.add(durationLabel);
        controls.add(duration);
        controls.add(includeStops);
        controls.add(play);

        JLabel mapCredit = new JLabel("Map services and data available from U.S. Geological Survey, National Geospatial Program.");
        mapCredit.setBorder(BorderFactory.createEmptyBorder(6, 12, 6, 12));

        JFrame window = new JFrame("Project 4 | Trip Map - " + name);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.getRootPane().setDefaultButton(play);
        window.add(controls, BorderLayout.NORTH);
        window.add(map, BorderLayout.CENTER);
        window.add(mapCredit, BorderLayout.SOUTH);
        window.setResizable(false);
        window.pack();
        window.setLocationRelativeTo(null);
        return window;
    }

    private void startPlayback(RouteMap map, List<TripPoint> route, int seconds) {
        if (animation != null) {
            animation.stop();
        }
        map.startRoute(route);
        long startTime = System.nanoTime();

        animation = new Timer(20, event -> {
            double elapsed = (System.nanoTime() - startTime) / 1_000_000_000.0;
            double progress = Math.min(elapsed / seconds, 1);
            map.showThrough((int) (progress * (route.size() - 1)));
            if (progress == 1) {
                ((Timer) event.getSource()).stop();
            }
        });
        animation.start();
    }

    private static BufferedImage readImage(String fileName) throws IOException {
        BufferedImage image = ImageIO.read(Path.of(fileName).toFile());
        if (image == null) {
            throw new IOException("Could not read " + fileName);
        }
        return image;
    }
}
