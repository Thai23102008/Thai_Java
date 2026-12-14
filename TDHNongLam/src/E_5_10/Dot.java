package E_5_10;
/**
 * This is a class Information about the Dot
 *@author NguyenVanThai
 *ID:2611130213
 */
public class Dot extends ASingleShape {
	/**
	 * constructor
	 * @param location
	 */
	public Dot(CartPt location) {
		super(location);
	}
	@Override
	public double area() {
		return 0;
	}
	@Override
	public boolean contains(CartPt point) {
		return this.location.distanceTo(point) == 0.0;   // khoảng cách bằng 0
	}
	@Override
	public double perimeter() {
		return 1;
	}
	@Override
	public Rectangle boundingBox() {
		return new Rectangle(this.location, 0, 0);
	}
	/**
	 * Check whether this dot is the same as another object
	 * @param obj
	 * @return isEqual--(boolean)
	 * Example:
	 * Dot d = new Dot(new CartPt(5, 5));
	 * d.equals(new Dot(new CartPt(5, 5))) => true
	 * d.equals(new Dot(new CartPt(4, 3))) => false
	 */
	@Override
	public boolean equals(Object obj) {
		if (obj == null || !(obj instanceof Dot))
			return false;
		else {
			Dot that = (Dot) obj;
			return this.location.equals(that.location);
		}
	}
}