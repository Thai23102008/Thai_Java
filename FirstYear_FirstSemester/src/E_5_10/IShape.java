package E_5_10;
/**
 * This is an interface Information about the shapes (single and composite)
 *@author NguyenVanThai
 *ID:2611130213
 */
public interface IShape {
	/**
	 * Compute the distance of this shape to the origin
	 * @return distance--(double)
	 */
	public double distanceToO();
	/**
	 * Check whether the given point is inside this shape
	 * @param point
	 * @return isInside--(boolean)
	 */
	public boolean contains(CartPt point);
	/**
	 * Compute the bounding box (smallest rectangle that surrounds) of this shape
	 * @return box--(Rectangle)
	 */
	public Rectangle boundingBox();
}