package sait.mms.problemdomain;

public class Movie 
{
	//attributes
	private int duration;
	private String title;
	private int year;
	//constructor (non default)
	
	//Movie()
	//{
		
	//}
	public Movie(int duration, String title, int year) {
		this.duration = duration;
		this.title = title;
		this.year = year;
	}

	//getters methods for the attributes since they're private

	public int getDuration() {
		return duration;
	}

	public String getTitle() {
		return title;
	}

	public int getYear() {
		return year;
	}

	
	
	
	//format method to write data back to data file
	//Overridden toString method
	@Override
	public String toString() {
		return "Movie [duration=" + duration + ", title=" + title + ", year=" + year + "]";
	}

}
