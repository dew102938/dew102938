import java.util.ArrayList;
import java.util.List;

public class Movie {
	String title;
	int screeningTime;
	int seatsAvailable;
	final int price;
	List<String> reviews;
	
	public Movie(String title, int screeningTime) {
		this.price = 10000;
		this.seatsAvailable = 30;
		this.title = title;
		this.screeningTime = screeningTime;
		this.reviews = new ArrayList<>();
		
	}
	
	public boolean canReserveMovie(int num) {
		if(this.seatsAvailable >= num) {
			this.seatsAvailable -= num;
			return true;
		}
		else
			return false;	
	}
	
	public void addReview(String review) {
        reviews.add(review);
    }

    public List<String> getReviews() {
        return reviews;
    }



}
