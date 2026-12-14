package E_5_10;
/**
 * This is a class Information about a composite shape formed by overlaying two shapes
 *@author NguyenVanThai
 *ID:2611130213
 */
public class CompositeShape implements IShape {
	/**
	 * properties
	 */
	private IShape top;
	private IShape bottom;
	/**
	 * constructor
	 * @param top
	 * @param bottom
	 */
	public CompositeShape(IShape top, IShape bottom) {
		this.top = top;
		this.bottom = bottom;
	}
	/**
	 * Compute the minimum distance from this composite shape to the origin
	 * @return distance--(double)
	 * Example:
	 * IShape s1 = new Square(new CartPt(4, 3), 40);
	 * IShape c1 = new Circle(new CartPt(0, 0), 20);
	 * IShape u = new CompositeShape(s1, c1);
	 * u.distanceToO() => 0.0
	 */
	@Override
	public double distanceToO() {
		return Math.min(this.top.distanceToO(), this.bottom.distanceToO());
	}
	/**
	 * Check whether the given point falls within either the top or the bottom shape
	 * @param point
	 * @return isInside--(boolean)
	 * Example:
	 * IShape s1 = new Square(new CartPt(4, 3), 40);
	 * IShape c2 = new Circle(new CartPt(12, 5), 20);
	 * IShape u = new CompositeShape(s1, c2);
	 * u.contains(new CartPt(0, 0)) => true
	 * u.contains(new CartPt(100, 100)) => false
	 */
	@Override
	public boolean contains(CartPt point) {
		return this.top.contains(point) || this.bottom.contains(point);
	}
	/**
	 * Compute the smallest bounding box that surrounds both the top and bottom shapes
	 * @return box--(Rectangle)
	 * Example:
	 * IShape s1 = new Square(new CartPt(4, 3), 40);
	 * IShape s2 = new Square(new CartPt(3, 4), 50);
	 * IShape u1 = new CompositeShape(s1, s2);
	 * u1.boundingBox() => new Rectangle(new CartPt(3, 3), 50, 51)
	 */
	@Override
	public Rectangle boundingBox() {
		Rectangle bbTop = this.top.boundingBox();
		Rectangle bbBottom = this.bottom.boundingBox();
		int x1 = Math.min(bbTop.getX(), bbBottom.getX());
		int y1 = Math.min(bbTop.getY(), bbBottom.getY());
		int x2 = Math.max(bbTop.getX() + bbTop.getWidth(),
				bbBottom.getX() + bbBottom.getWidth());
		int y2 = Math.max(bbTop.getY() + bbTop.getHeight(),
				bbBottom.getY() + bbBottom.getHeight());
		return new Rectangle(new CartPt(x1, y1), x2 - x1, y2 - y1);
	}
	/**
	 * Check whether the given object is a composite shape with the same top and bottom shapes
	 * @param obj
	 * @return isEqual--(boolean)
	 * Example:
	 * IShape s1 = new Square(new CartPt(4, 3), 40);
	 * IShape s2 = new Square(new CartPt(3, 4), 50);
	 * IShape u1 = new CompositeShape(s1, s2);
	 * u1.equals(new CompositeShape(s1, s2)) => true
	 * u1.equals(new CompositeShape(s2, s1)) => false
	 */
	@Override
	public boolean equals(Object obj) {
		if (obj == null || !(obj instanceof CompositeShape))
			return false;
		else {
			CompositeShape that = (CompositeShape) obj;
			return this.top.equals(that.top) &&
					this.bottom.equals(that.bottom);
		}
	}
}