package onki1nam1;

public class MTList implements IList {

	@Override
	public boolean equals(Object obj) {
		if(obj == null || !(obj instanceof MTList))
			return false;
		else {
			return true;
		}
	}

	

	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return "";
	}



	@Override
	public int howManyCoursesByCredits() {
		// TODO Auto-generated method stub
		return 0;
	}



	@Override
	public IList getCoursesByLecturerDegree(String degree) {
		// TODO Auto-generated method stub
		return new MTList();
	}



	@Override
	public double minTuitionFee() {
		// TODO Auto-generated method stub
		return 0;
	}



	@Override
	public IList sortByTuitionAsc() {
		// TODO Auto-generated method stub
		return new MTList();
	}



	@Override
	public IList insertByTuitionAsc(Course e) {
		// TODO Auto-generated method stub
		return new ConsList(e, new MTList());
	}



	@Override
	public double minHelper(double minCurrent) {
		return minCurrent;
	}

	
	

}
