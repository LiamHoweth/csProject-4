import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.util.List;

import javax.swing.JPanel;

@SuppressWarnings("serial")
class RouteMap extends JPanel {
    // Longitude and latitude at the edges of the included map image.
    private static final double WEST = -119;
    private static final double EAST = -95;
    private static final double NORTH = 40.5;
    private static final double SOUTH = 28.5;

    private final BufferedImage basemap;
    private final BufferedImage raccoon;
    private List<TripPoint> route = List.of();
    private int currentPoint;

    RouteMap(BufferedImage basemap, BufferedImage raccoon) {
        this.basemap = basemap;
        this.raccoon = raccoon;
        setPreferredSize(new Dimension(1080, 540));
        getAccessibleContext().setAccessibleName("Trip route map");
    }

    void startRoute(List<TripPoint> route) {
        this.route = route;
        showThrough(0);
    }

    void showThrough(int pointIndex) {
        currentPoint = pointIndex;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        Graphics2D g = (Graphics2D) graphics.create();
        try {
            int width = Math.min(getWidth(), 2 * getHeight());
            int height = width / 2;
            g.translate((getWidth() - width) / 2, (getHeight() - height) / 2);
            g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
            g.drawImage(basemap, 0, 0, width, height, null);
            if (route.isEmpty()) {
                return;
            }

            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g.setStroke(new BasicStroke(4, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            g.setColor(new Color(24, 76, 190));
            int x = mapX(route.get(0), width);
            int y = mapY(route.get(0), height);
            for (int index = 1; index <= currentPoint; index++) {
                TripPoint point = route.get(index);
                int nextX = mapX(point, width);
                int nextY = mapY(point, height);
                g.drawLine(x, y, nextX, nextY);
                x = nextX;
                y = nextY;
            }
            g.drawImage(raccoon, x - raccoon.getWidth() / 2, y - raccoon.getHeight() / 2, null);
        } finally {
            g.dispose();
        }
    }

    private int mapX(TripPoint point, int width) {
        return (int) Math.round((point.getLon() - WEST) / (EAST - WEST) * width);
    }

    private int mapY(TripPoint point, int height) {
        return (int) Math.round((NORTH - point.getLat()) / (NORTH - SOUTH) * height);
    }
}
