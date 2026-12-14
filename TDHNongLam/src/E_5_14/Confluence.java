package E_5_14;
/**
 * This is a class Information about a confluence where two tributaries meet
 *@author NguyenVanThai
 *ID:2611130213
 */
public class Confluence extends ARiver {
	/**
	 * properties
	 */
	private ARiver left;
	private ARiver right;
	/**
	 * constructor
	 * @param location
	 * @param length
	 * @param left
	 * @param right
	 */
	public Confluence(Location location, double length, ARiver left, ARiver right) {
		super(location, length);
		this.left = left;
		this.right = right;
	}
	/**
	 * Check whether the given object is a confluence with the same location, length and tributaries
	 * @param obj
	 * @return result--(boolean)
	 */
	@Override
	public boolean equals(Object obj) {
		if (obj == null || !(obj instanceof Confluence))
			return false;
		else {
			Confluence that = (Confluence) obj;
			return this.location.equals(that.location) &&
					this.length == that.length &&
					this.left.equals(that.left) &&
					this.right.equals(that.right);
		}
	}
	/**
	 * Count the total number of sources feeding into both tributaries of this confluence
	 * @return count--(int)
	 * Example:
	 * ARiver s = new Source(new Location(1, 1, "s"), 120.0);
	 * ARiver t = new Source(new Location(1, 5, "t"), 50.0);
	 * ARiver b = new Confluence(new Location(3, 3, "b"), 60.0, s, t);
	 * b.sources() => 2
	 */
	@Override
	public int sources() {
		return this.left.sources() + this.right.sources();
	}
	/**
	 * Check whether the given location is this confluence or lies on either tributary
	 * @param loc
	 * @return isPart--(boolean)
	 * Example:
	 * ARiver s = new Source(new Location(1, 1, "s"), 120.0);
	 * ARiver t = new Source(new Location(1, 5, "t"), 50.0);
	 * ARiver b = new Confluence(new Location(3, 3, "b"), 60.0, s, t);
	 * b.onRiver(new Location(1, 1, "s")) => true
	 * b.onRiver(new Location(7, 5, "m")) => false
	 */
	@Override
	public boolean onRiver(Location loc) {
		return this.location.equals(loc) ||
				this.left.onRiver(loc) ||
				this.right.onRiver(loc);
	}
	/**
	 * Compute the total length of this confluence segment and both of its tributaries
	 * @return totalLength--(double)
	 * Example:
	 * ARiver s = new Source(new Location(1, 1, "s"), 120.0);
	 * ARiver t = new Source(new Location(1, 5, "t"), 50.0);
	 * ARiver b = new Confluence(new Location(3, 3, "b"), 60.0, s, t);
	 * b.length() => 230.0
	 */
	@Override
	public double length() {
		return this.length + this.left.length() + this.right.length();
	}
	/**
	 * Check whether the given location is within the radius of this confluence or any point in its tributaries
	 * @param loc
	 * @param radius
	 * @return isWithin--(boolean)
	 */
	@Override
	public boolean withinRadius(Location loc, double radius) {
		return this.location.isWithin(loc, radius) ||
				this.left.withinRadius(loc, radius) ||
				this.right.withinRadius(loc, radius);
	}
	/**
	 * Compute the length of the longest river segment among this segment and both tributaries
	 * @return maxLength--(double)
	 * Example:
	 * ARiver s = new Source(new Location(1, 1, "s"), 120.0);
	 * ARiver t = new Source(new Location(1, 5, "t"), 50.0);
	 * ARiver b = new Confluence(new Location(3, 3, "b"), 60.0, s, t);
	 * b.maxLength() => 120.0
	 */
	@Override
	public double maxLength() {
		return Math.max(this.length, Math.max(this.left.maxLength(), this.right.maxLength()));
	}
	/**
	 * Count the number of confluences in this river (1 for this confluence plus both tributaries)
	 * @return count--(int)
	 * Example:
	 * ARiver s = new Source(new Location(1, 1, "s"), 120.0);
	 * ARiver t = new Source(new Location(1, 5, "t"), 50.0);
	 * ARiver b = new Confluence(new Location(3, 3, "b"), 60.0, s, t);
	 * b.confluences() => 1
	 */
	@Override
	public int confluences() {
		return 1 + this.left.confluences() + this.right.confluences();
	}
	/**
	 * Produce a list of this confluence's location followed by all locations in the left and right tributaries
	 * @return locations--(ILoLocation)
	 */
	@Override
	public ILoLocation locations() {
		return new ConsLocation(this.location,
				this.left.locations().append(this.right.locations()));
	}
}