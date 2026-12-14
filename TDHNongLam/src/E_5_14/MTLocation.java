package E_5_14;
/**
 * This is a class Information about the empty list of locations
 *@author NguyenVanThai
 *ID:2611130213
 */
public class MTLocation implements ILoLocation {
	/**
	 * Check whether the given object is an empty list of locations
	 * @param obj
	 * @return result--(boolean)
	 * Example:
	 * ILoLocation mt = new MTLocation();
	 * mt.equals(new MTLocation()) => true
	 */
	@Override
	public boolean equals(Object obj) {
		if (obj == null || !(obj instanceof MTLocation))
			return false;
		else {
			return true;
		}
	}
	/**
	 * Append the given list to this empty list (returns the given list)
	 * @param that
	 * @return combinedList--(ILoLocation)
	 * Example:
	 * ILoLocation mt = new MTLocation();
	 * ILoLocation l1 = new ConsLocation(new Location(1, 1, "s"), mt);
	 * mt.append(l1) => l1
	 */
	@Override
	public ILoLocation append(ILoLocation that) {
		return that;
	}
}