import javax.swing.JOptionPane;

public class geometryCalculator {
    public static void main(String[] args) {

        //area of a rectangle
        double side1 = Double.parseDouble(JOptionPane.showInputDialog("What is the length of your rectangle? "));
        double side2 = Double.parseDouble(JOptionPane.showInputDialog("What is the width of your rectangle? "));
        String unitRec = JOptionPane.showInputDialog(null, "What units of measurement are you using? ");

        String messageRec = String.format("The area is %.2f %s^2", (side1*side2), unitRec);

        JOptionPane.showMessageDialog(null, messageRec);

        //area of a square

        double sideSquare = Double.parseDouble(JOptionPane.showInputDialog("What is the length of your square? "));
        String unitSquare = JOptionPane.showInputDialog("What units of measurement are you using? ");

        String messageSquare = String.format("The area is %.2f %s^2 ", Math.pow(sideSquare,2),unitSquare);
        JOptionPane.showMessageDialog(null, messageSquare);

        //area of a triangle

        double base = Double.parseDouble(JOptionPane.showInputDialog("What is the base of your triangle? "));
        double height = Double.parseDouble(JOptionPane.showInputDialog("What is the height of your triangle? "));
        String unitsTriangle = JOptionPane.showInputDialog("What units of measurement are you using? ");

        String messageTriangle = String.format("The area is %.2f %s^2", (base*height*0.5), unitsTriangle);
        JOptionPane.showMessageDialog(null, messageTriangle);

        //area of a circle

        double radius = Double.parseDouble(JOptionPane.showInputDialog("What is the radius of your circle? "));
        String unitsCircle = JOptionPane.showInputDialog("What units of measurement are you using? ");

        String messageCircle = String.format("The area is %.2f %s^2", (Math.PI * Math.pow(radius, 2)), unitsCircle);
        JOptionPane.showMessageDialog(null, messageCircle);

        //Volume of a cube
        double sideCube = Double.parseDouble(JOptionPane.showInputDialog("What is the side length of your cube? "));
        String unitsCube = JOptionPane.showInputDialog("What units of measurement are you using? ");

        String messageCube = String.format("The volume is %.2f %s^3", (Math.pow(sideCube, 3)), unitsCube);
        JOptionPane.showMessageDialog(null, messageCube);

        //Volume of a sphere
        double sphereRadius = Double.parseDouble(JOptionPane.showInputDialog("What is the radius of your sphere?"));
        String unitsSphere = JOptionPane.showInputDialog("What units of measurement are you using? ");

        String messageSphere = String.format("The volume of the sphere is %.2f %s^3", (Math.PI * (4.0/3.0) * Math.pow(sphereRadius, 3)), unitsSphere);
        JOptionPane.showMessageDialog(null, messageSphere);
    }
}