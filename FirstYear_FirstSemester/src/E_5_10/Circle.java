package E_5_10;
/**
 * This is a class Information about the Circle
 *@author NguyenVanThai
 *ID:2611130213
 */
public class Circle extends ASingleShape {
	/**
	 * properties
	 */
	private int radius;
	/**
	 * constructor
	 * @param location
	 * @param radius
	 */
	public Circle(CartPt location, int radius) {
		super(location);
		this.radius = radius;
	}
	@Override
	public double area() {
		return Math.PI * Math.pow(this.radius, 2);
	}
	@Override
	public boolean contains(CartPt point) {
		return this.location.distanceTo(point) <= this.radius;
	}
	@Override
	public double perimeter() {
		return 2 * Math.PI * this.radius;
	}
	@Override
	public Rectangle boundingBox() {
		return new Rectangle(this.location.translate(-this.radius, -this.radius),
				this.radius * 2, this.radius * 2);
	}
	/**
	 * Check whether this circle is the same as another object
	 * @param obj
	 * @return isEqual--(boolean)
	 * Example:
	 * Circle c = new Circle(new CartPt(5, 5), 20);
	 * c.equals(new Circle(new CartPt(5, 5), 20)) => true
	 * c.equals(new Circle(new CartPt(5, 5), 10)) => false
	 */
	@Override
	public boolean equals(Object obj) {
		if (obj == null || !(obj instanceof Circle))
			return false;
		else {
			Circle that = (Circle) obj;
			return this.location.equals(that.location) &&
					this.radius == that.radius;
		}
	}
}