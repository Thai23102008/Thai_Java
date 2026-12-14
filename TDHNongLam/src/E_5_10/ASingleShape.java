package E_5_10;
/**
 * This is an abstract class Information about the common part of the single shapes
 *@author NguyenVanThai
 *ID:2611130213
 */
public abstract class ASingleShape implements IShape {
	/**
	 * properties
	 */
	protected CartPt location;
	/**
	 * constructor
	 * @param location
	 */
	public ASingleShape(CartPt location) {
		this.location = location;
	}
	/**
	 * Get the x coordinate of this shape's location
	 * @return x--(int)
	 * Example:
	 * Square s = new Square(new CartPt(4, 3), 30);
	 * s.getX() => 4
	 */
	public int getX() {
		return this.location.getX();
	}
	/**
	 * Get the y coordinate of this shape's location
	 * @return y--(int)
	 * Example:
	 * Square s = new Square(new CartPt(4, 3), 30);
	 * s.getY() => 3
	 */
	public int getY() {
		return this.location.getY();
	}
	/**
	 * Compute the distance of this shape to the origin
	 * @return distance--(double)
	 * Example:
	 * Square s = new Square(new CartPt(4, 3), 30);
	 * s.distanceToO() => 5.0
	 */
	@Override
	public double distanceToO() {
		return this.location.distanceToO();
	}
	/**
	 * Compute the area of this shape (each subclass defines it)
	 * @return area--(double)
	 */
	public abstract double area();
	/**
	 * Check whether the given point is inside this shape (each subclass defines it)
	 * @param point
	 * @return isInside--(boolean)
	 */
	@Override
	public abstract boolean contains(CartPt point);
	/**
	 * Compute the perimeter of this shape (each subclass defines it)
	 * @return perimeter--(double)
	 */
	public abstract double perimeter();
	/**
	 * Compute the bounding box of this shape (each subclass defines it)
	 * @return box--(Rectangle)
	 */
	@Override
	public abstract Rectangle boundingBox();
}