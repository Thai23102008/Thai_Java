package E_5_10;
/**
 * This is a class Information about the Rectangle
 *@author NguyenVanThai
 *ID:2611130213
 */
public class Rectangle extends ASingleShape {
	/**
	 * properties
	 */
	private int width;
	private int height;
	/**
	 * constructor
	 * @param location
	 * @param width
	 * @param height
	 */
	public Rectangle(CartPt location, int width, int height) {
		super(location);
		this.width = width;
		this.height = height;
	}
	/**
	 * Get the width of this rectangle
	 * @return width--(int)
	 */
	public int getWidth() {
		return this.width;
	}
	/**
	 * Get the height of this rectangle
	 * @return height--(int)
	 */
	public int getHeight() {
		return this.height;
	}
	@Override
	public double area() {
		return this.width * this.height;
	}
	@Override
	public boolean contains(CartPt point) {
		int thisX = this.location.getX();
		int thisY = this.location.getY();
		return ShapeUtils.between(point.getX(), thisX, thisX + this.width)
				&& ShapeUtils.between(point.getY(), thisY, thisY + this.height);
	}
	@Override
	public double perimeter() {
		return this.width * 2 + this.height * 2;
	}
	@Override
	public Rectangle boundingBox() {
		return new Rectangle(this.location, this.width, this.height);   // chính nó
	}
	@Override
	public boolean equals(Object obj) {
		if (null == obj || !(obj instanceof Rectangle))
			return false;
		else {
			Rectangle that = (Rectangle) obj;
			return this.location.equals(that.location)
					&& this.width == that.width
					&& this.height == that.height;
		}
	}
}