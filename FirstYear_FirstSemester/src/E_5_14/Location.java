package E_5_14;
/**
 * This is a class Information about a location in a river system
 *@author NguyenVanThai
 *ID:2611130213
 */
public class Location {
	/**
	 * properties
	 */
	private int x;
	private int y;
	private String name;
	/**
	 * constructor
	 * @param x
	 * @param y
	 * @param name
	 */
	public Location(int x, int y, String name) {
		this.x = x;
		this.y = y;
		this.name = name;
	}
	/**
	 * Check whether the given object is a location with the same coordinates and name
	 * @param obj
	 * @return result--(boolean)
	 * Example:
	 * Location l1 = new Location(1, 1, "s");
	 * l1.equals(new Location(1, 1, "s")) => true
	 * l1.equals(new Location(1, 5, "t")) => false
	 */
	@Override
	public boolean equals(Object obj) {
		if (obj == null || !(obj instanceof Location))
			return false;
		else {
			Location that = (Location) obj;
			return this.x == that.x &&
					this.y == that.y &&
					this.name.equals(that.name);
		}
	}
	/**
	 * Compute the Euclidean distance between this location and the given location
	 * @param that
	 * @return distance--(double)
	 * Example:
	 * Location l1 = new Location(1, 1, "s");
	 * Location l2 = new Location(4, 5, "a");
	 * l1.distanceTo(l2) => 5.0
	 */
	public double distanceTo(Location that) {
		return Math.sqrt((this.x - that.x) * (this.x - that.x)
				+ (this.y - that.y) * (this.y - that.y));
	}
	/**
	 * Check whether this location is within the given radius of the target location
	 * @param target
	 * @param radius
	 * @return isWithin--(boolean)
	 * Example:
	 * Location l1 = new Location(1, 1, "s");
	 * l1.isWithin(new Location(4, 5, "p"), 5.0) => true
	 * l1.isWithin(new Location(4, 5, "p"), 4.0) => false
	 */
	public boolean isWithin(Location target, double radius) {
		return this.distanceTo(target) <= radius;
	}
}