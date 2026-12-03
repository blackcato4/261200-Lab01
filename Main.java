
public class Main {
    public static void main(String[] args) {

        Turtle Jod = new Turtle();

        Jod.speed(20);
        Jod.show();
        Jod.up();

        // =========================
        // Draw Christmas Tree
        // =========================

        // Tree trunk
        Jod.shape("rectangle");
        Jod.shapeSize(25, 45);
        Jod.fillColor("saddlebrown");
        Jod.outlineColor("black");
        Jod.setPosition(-95, -35);
        Jod.stamp();

        // Bottom tree
        Jod.shape("triangle");
        Jod.setDirection(90);
        Jod.shapeSize(115, 90);
        Jod.fillColor("forestgreen");
        Jod.outlineColor("black");
        Jod.setPosition(-95, 10);
        Jod.stamp();

        // Middle tree
        Jod.shapeSize(90, 75);
        Jod.fillColor("green");
        Jod.setPosition(-95, 55);
        Jod.stamp();

        // Top tree
        Jod.shapeSize(65, 60);
        Jod.fillColor("limegreen");
        Jod.setPosition(-95, 95);
        Jod.stamp();

        // Tree star
        Jod.shape("triangle");
        Jod.shapeSize(25, 25);
        Jod.fillColor("gold");
        Jod.outlineColor("orange");
        Jod.setPosition(-95, 140);
        Jod.stamp();


        // Tree decorations
        Jod.shape("circle");
        Jod.shapeSize(12, 12);

        String[] colors = {
                "red", "gold", "deepskyblue"
        };

        int[][] balls = {
                {-125, 5},
                {-75, 5},
                {-105, 45},
                {-85, 80},
                {-105, 100}
        };

        for (int i = 0; i < balls.length; i++) {
            Jod.fillColor(colors[i % colors.length]);
            Jod.setPosition(balls[i][0], balls[i][1]);
            Jod.stamp();
        }

        // =========================
        // Draw Pickup Truck
        // =========================

        // Truck body
        Jod.shape("rectangle");
        Jod.shapeSize(65, 170);
        Jod.fillColor("red");
        Jod.outlineColor("black");
        Jod.setPosition(-50, -85);
        Jod.stamp();

        // Truck front
        Jod.shapeSize(65, 55);
        Jod.setPosition(50, -85);
        Jod.stamp();

        // Truck cabin
        Jod.shapeSize(100, 100);
        Jod.setPosition( 10, -25);
        Jod.stamp();

        // Window
        Jod.shapeSize(70, 65);
        Jod.fillColor("deepskyblue");
        Jod.setPosition(15, -20);
        Jod.stamp();

        // Window frame
        Jod.shape("rectangle");
        Jod.shapeSize(8, 65);
        Jod.fillColor("black");
        Jod.setPosition(15, -25);
        Jod.stamp();

        // Truck bumper
        Jod.shapeSize(12, 25);
        Jod.fillColor("gray");
        Jod.setPosition(75, -120);
        Jod.stamp();

        // Wheels
        Jod.shape("circle");
        Jod.shapeSize(60, 60);
        Jod.fillColor("black");
        Jod.setPosition(-65, -125);
        Jod.stamp();
        Jod.setPosition(35, -125);
        Jod.stamp();

        // Wheel centers
        Jod.shapeSize(30, 30);
        Jod.fillColor("lightgray");
        Jod.setPosition(-65, -125);
        Jod.stamp();
        Jod.setPosition(35, -125);
        Jod.stamp();

        // Wheel center details
        Jod.shapeSize(12, 12);
        Jod.fillColor("gray");
        Jod.setPosition(-65, -125);
        Jod.stamp();
        Jod.setPosition(35, -125);
        Jod.stamp();

        // Restore turtle cursor
        Jod.shape("turtle");
        Jod.hide();
    }

}
