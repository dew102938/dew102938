import java.util.List;
import java.util.ArrayList;

public class Receipt {
	List<Product> productItems;
	List<Movie> movieTickets;
	int totalPrice;
	
	public Receipt() {
		productItems = new ArrayList<>();
        movieTickets = new ArrayList<>();
        totalPrice = 0;
	}
	
	public void addProduct(Product product, int quantity) {
		for (int i = 0; i < quantity; i++) {
			productItems.add(product);
		}
        totalPrice += product.price * quantity;
	}
	
	public void addMovieTicket(Movie movie, int quantity) {
		for (int i = 0; i < quantity; i++) {
			movieTickets.add(movie);
		}
        totalPrice += movie.price * quantity;
	}
	
	public void printReceipt() {
		System.out.println("---- 영수증 ----");
        
        if (productItems.isEmpty() && movieTickets.isEmpty()) {
            System.out.println("구매 또는 예매 내역이 없습니다.");
        }

        if (!productItems.isEmpty()) {
            System.out.println("구매한 제품 목록:");
            for (Product product : productItems) {
                System.out.println("- " + product.productName + ": " + product.price + "원");
            }
        }

        if (!movieTickets.isEmpty()) {
            System.out.println("예매한 영화 목록:");
            for (Movie movie : movieTickets) {
                System.out.println("- " + movie.title + " / 시간: " + movie.screeningTime + "시 / " + movie.price + "원");
            }
        }

        System.out.println("----------------");
        System.out.println("총 금액: " + totalPrice + "원");
        System.out.println("----------------");

		
	}

}
