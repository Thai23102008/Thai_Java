package onki1nam1;

public class ConsList implements IList {
	private Course first;
	private IList rest;
	/**
	 * @param first
	 * @param rest
	 */
	public ConsList(Course first, IList rest) {
		this.first = first;
		this.rest = rest;
	}
	public boolean equals(Object obj) {
		if(obj == null || !(obj instanceof ConsList))
			return false;
		else {
			ConsList that = (ConsList) obj;
			return this.first.equals(that.first)&&
					this.rest.equals(that.rest);
					}
	}
	
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return this.first + "\n"+ this.rest;
	}
	@Override
	public int howManyCoursesByCredits() {
		if (this.first.rightCredit()) {
			return 1 + this.rest.howManyCoursesByCredits();
		}
		return this.rest.howManyCoursesByCredits();
	}
	@Override
	public IList getCoursesByLecturerDegree(String degree) {
		// TODO Auto-generated method stub
		if(this.first.isDegree(degree)) {
			return new ConsList(this.first, this.rest.getCoursesByLecturerDegree(degree));
		}
		else {
			return this.rest.getCoursesByLecturerDegree(degree);
		}
	}
	@Override
	public double minHelper(double minCurrent) {
		return this.rest.minHelper(Math.min(this.first.getTuition(), minCurrent));
	}
	@Override
	public double minTuitionFee() {
		return this.rest.minHelper(this.first.getTuition());
	}
	@Override
	public IList sortByTuitionAsc() {
		// TODO Auto-generated method stub
		return this.rest.sortByTuitionAsc().insertByTuitionAsc(this.first);
	}
	@Override
	public IList insertByTuitionAsc(Course e) {
		if (!e.islargerTuitionFee(this.first)) {
			return new ConsList(e, this);
		} else {
			return new ConsList(this.first, this.rest.insertByTuitionAsc(e));
		}
	}

}
