/**
 * class rec.
 */
public class Rectangle {

  private double width;
  private double height;

  /**
   * build the rec.
   */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
   * Calculate and return the area of the rectangle.
   *
   * @return the area.
   */
  public double area() {
    return width * height;
  }

  /**
   * Scale the rectangle by the given factor.
   *
   * @param factor the scaling multiplier.
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * Check if this rectangle is larger than another rectangle.
   *
   * @return true if this rectangle has a larger area, false otherwise.
   */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}
