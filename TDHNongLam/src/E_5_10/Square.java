package E_5_10;
/**
 * This is a class Information about the Square
 *@author NguyenVanThai
 *ID:2611130213
 */
public class Square extends ASingleShape {
	/**
	 * properties
	 */
	private int size;
	/**
	 * constructor
	 * @param location
	 * @param size
	 */
	public Square(CartPt location, int size) {
		super(location);
		this.size = size;
	}
	@Override
	public double area() {
		return this.size * this.size;
	}
	@Override
	public boolean contains(CartPt point) {
		int x = this.location.getX();
		int y = this.location.getY();
		return ShapeUtils.between(point.getX(), x, x + this.size)
				&& ShapeUtils.between(point.getY(), y, y + this.size);
	}
	@Override
	public double perimeter() {
		return this.size * 4;
	}
	@Override
	public Rectangle boundingBox() {
		return new Rectangle(this.location, this.size, this.size);   // chính nó
	}
	/**
	 * Check whether this square is the same as another object
	 * @param obj
	 * @return isEqual--(boolean)
	 * Example:
	 * Square s = new Square(new CartPt(4, 3), 30);
	 * s.equals(new Square(new CartPt(4, 3), 30)) => true
	 * s.equals(new Square(new CartPt(4, 3), 20)) => false
	 */
	@Override
	public boolean equals(Object obj) {
		if (obj == null || !(obj instanceof Square))
			return false;
		else {
			Square that = (Square) obj;
			return this.location.equals(that.location) &&
					this.size == that.size;
		}
	}
}