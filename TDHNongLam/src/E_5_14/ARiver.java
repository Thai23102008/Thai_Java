package E_5_14;
/**
 * This is an abstract class Information about a river segment in a river system
 *@author NguyenVanThai
 *ID:2611130213
 */
public abstract class ARiver {
	/**
	 * properties
	 */
	protected Location location;
	protected double length;
	/**
	 * constructor
	 * @param location
	 * @param length
	 */
	public ARiver(Location location, double length) {
		this.location = location;
		this.length = length;
	}
	/**
	 * Count the number of sources feeding this river
	 * @return count--(int)
	 */
	public abstract int sources();
	/**
	 * Check whether the given location is part of this river
	 * @param loc
	 * @return isPart--(boolean)
	 */
	public abstract boolean onRiver(Location loc);
	/**
	 * Compute the total length in miles of this river and its tributaries
	 * @return totalLength--(double)
	 */
	public abstract double length();
	/**
	 * Check whether the given location is within the given radius of any source or confluence in this river
	 * @param loc
	 * @param radius
	 * @return isWithin--(boolean)
	 */
	public abstract boolean withinRadius(Location loc, double radius);
	/**
	 * Compute the length of the longest river segment in this river
	 * @return maxLength--(double)
	 */
	public abstract double maxLength();
	/**
	 * Count the number of confluences in this river
	 * @return count--(int)
	 */
	public abstract int confluences();
	/**
	 * Produce a list of all locations (sources and confluences) in this river
	 * @return locations--(ILoLocation)
	 */
	public abstract ILoLocation locations();
}