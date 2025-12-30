public class FloatArea
 {
  
    public static float getArea(float radius) {
        float area = (float) (Math.PI * radius * radius);
        return area;
    }

    public static void main(String[] args) {
        float radius = 3.0f;
        float area = getArea(radius);
        System.out.println("The area of the circle with radius " + radius + " is: " + area);
    }
}
