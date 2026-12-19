package E_5_14;
/**
 * This is a class Information about the mouth of a river system
 *@author NguyenVanThai
 *ID:2611130213
 */
public class Mouth {
	/**
	 * properties
	 */
	private Location location;
	private ARiver river;
	/**
	 * constructor
	 * @param location
	 * @param river
	 */
	public Mouth(Location location, ARiver river) {
		this.location = location;
		this.river = river;
	}
	/**
	 * Check whether the given object is a mouth with the same location and river
	 * @param obj
	 * @return result--(boolean)
	 */
	@Override
	public boolean equals(Object obj) {
		if (obj == null || !(obj instanceof Mouth))
			return false;
		else {
			Mouth that = (Mouth) obj;
			return this.location.equals(that.location) &&
					this.river.equals(that.river);
		}
	}
	/**
	 * Count the number of sources feeding this river system
	 * @return count--(int)
	 */
	public int sources() {
		return this.river.sources();
	}
	/**
	 * Check whether the given location is part of this river system (mouth, confluence, or source)
	 * @param loc
	 * @return isPart--(boolean)
	 */
	public boolean onRiver(Location loc) {
		return this.location.equals(loc) || this.river.onRiver(loc);
	}
	/**
	 * Compute the total length in miles of this river system
	 * @return totalLength--(double)
	 */
	public double length() {
		return this.river.length();
	}
	/**
	 * Check whether the given location is within the radius of some source or confluence on this river system
	 * @param loc
	 * @param radius
	 * @return isWithin--(boolean)
	 */
	public boolean withinRadius(Location loc, double radius) {
		return this.river.withinRadius(loc, radius);   // chỉ xét nguồn và hợp dòng
	}
	/**
	 * Compute the length of the longest river segment in this river system
	 * @return maxLength--(double)
	 */
	public double maxLength() {
		return this.river.maxLength();
	}
	/**
	 * Count the number of confluences in this river system
	 * @return count--(int)
	 */
	public int confluences() {
		return this.river.confluences();
	}
	/**
	 * Produce a list of all locations on this river system (mouth, confluences, and sources)
	 * @return locations--(ILoLocation)
	 */
	public ILoLocation locations() {
		return new ConsLocation(this.location, this.river.locations());
	}
}