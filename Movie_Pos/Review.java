
public class Review {
    String userId;      
    String movieTitle;  
    String content;     

    public Review(String userId, String movieTitle, String content) {
        this.userId = userId;
        this.movieTitle = movieTitle;
        this.content = content;
    }

    public String getUserId() {
        return userId;
    }

    public String getMovieTitle() {
        return movieTitle;
    }

    public String getContent() {
        return content;
    }
    
    
}