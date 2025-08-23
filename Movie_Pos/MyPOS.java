import java.util.Scanner;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;

public class MyPOS implements MachineInterface {
	private Scanner scanner = new Scanner(System.in);
	private int profit;
	final int numberOfProduct = 3;
	final int numberOfMovie = 3;
	public ArrayList<Product> productList = new ArrayList<Product>(10);
	public ArrayList<Movie> movieList = new ArrayList<Movie>(10);
	Admin manager = new Admin();
	MemberManager memberManager = new MemberManager();
	List<Review> allReviews = new ArrayList<>();
	Member currentUser = null;
	
	public MyPOS() {
		System.out.println("------------------");
		System.out.println("[POS Start!]");
		System.out.println("------------------");
		manager.SetAdmin(scanner);
		menuPrint();
	}
	
	private int inputInt(String prompt) {
	    while (true) {
	        System.out.print(prompt);
	        
	        try {
	            int value = scanner.nextInt();
	            scanner.nextLine();
	            return value;
	        } catch (InputMismatchException e) {
	            System.out.println("숫자만 입력 가능합니다.");
	            scanner.nextLine(); 
	        }
	    }
	}
	
	public void setProduct() {
		System.out.println("\n3개의 제품을 입력하셔야 합니다.");
		for (int i = 0; i < numberOfProduct; i++) {
			System.out.println("\n***** " + (i + 1) + "번째 제품 *****");
		    System.out.print("제품 이름: ");
		    String name = scanner.nextLine();
		    int price = inputInt("제품 가격: ");
		    int stock = inputInt("제품 수량: ");
		    System.out.println();

		    productList.add(new Product(name, price, stock));
		    }
	}
	
	public int menuPrint() {
		
		while(true) {
			System.out.println("\n1. 영화");
			System.out.println("2. 관리자");
			System.out.println("3. 종료");
			
			int num = inputInt("-->");
			
			if (num == 1) {
		    	currentUser = loginOrJoin();
		    	if (currentUser == null) {
		    		continue;
		    	}
				
				while(true) {
					System.out.println("\n1. 계산");
					System.out.println("2. 예매");
					System.out.println("3. 리뷰");
					System.out.println("4. 영수증");
					System.out.println("5. 이전 메뉴");
					int num_1 = inputInt("-->");
					if (num_1 == 1) {
						calSum(0, 0);
					}
					else if (num_1 == 2) {
						reserveMovie(0, 0);
					}	
					else if (num_1 == 3) {
						showReview();
					}				
					else if (num_1 == 4) {
						showReceipt();
					}					
					else if (num_1 == 5) {
						break;
					}
				}
			}
			else if (num == 2)
				if (manager.checkAdmin(scanner))
					adminMenu();
				else {
					System.out.println("\n아이디 또는 비밀번호가 틀렸습니다.");
				}
			else if (num == 3) {
				System.out.println("프로그램을 종료합니다.");
				scanner.close();
				System.exit(0);
			}
		}
	}
	
	public int calSum(int selNo, int num) {
		boolean isEmpty = true;
		
	    for (Product p : productList) {
	        if (p != null) {
	            isEmpty = false;
	            break;
	        }
	    }
	    
	    if(isEmpty) {
	    	System.out.println("등록된 제품이 없습니다.");
	    	return 0;
	    }
	    
	    System.out.println("\n구매 할 제품의 번호를 입력하세요.");
		
		for(int i = 0; i < productList.size(); i++) {
			System.out.println(i+1 + "." + productList.get(i).productName + " " +productList.get(i).price + "원 " + productList.get(i).stock + "개");
		}
		selNo = inputInt("-->");
		
		if (selNo < 1 || selNo > productList.size()) {
			System.out.println("잘못된 번호입니다.");
			return 0;
		}
		
		num = inputInt("수량: ");
		
		Product selected = productList.get(selNo-1);
		
		if(!selected.sellProduct(num)) {
			System.out.print("재고가 부족합니다.");
			return 0;
		}
		
		if(selected.stock == 0)
			productList.remove(selNo-1);

		int total = selected.price * num;
		
		System.out.println(selected.productName + "을/를 " + num + "개 선택하셨습니다.");
		System.out.print("총 금액: " + total + "원");
		profit += total;
		currentUser.getReceipt().addProduct(selected, num);
		return total;
	}
	
	public void adminMenu() {
		while(true) {
			System.out.println("\n1. 영화등록");
			System.out.println("2. 제품등록");
			System.out.println("3. 회원 목록");
			System.out.println("4. 매출 확인");
			System.out.println("5. 이전 메뉴");

			int num = inputInt("-->");
				
			if (num == 1)
				setMovie();
			else if (num == 2) {
				setProduct();
			}
			else if (num == 3) {
				showUser();
			}
			else if (num == 4) {
				System.out.println("현재 총 매출액: " + profit + "원");
			}
			else if (num == 5)
				break;	
			}
		}
	
	public void setMovie() {
		System.out.println("\n3개의 영화를 입력하셔야 합니다.");
		for (int i = 0; i < numberOfMovie; i++) {
			System.out.println("\n***** " + (i + 1) + "번째 영화 *****");
		    System.out.print("영화 이름: ");
		    String title = scanner.nextLine();
		    int screeningTime = inputInt("상영 시간: ");
		    System.out.println();

		    movieList.add(new Movie(title, screeningTime));
		    }
		
	}
	
	public void showUser() {
		memberManager.printMembers();
	}
	
    public int reserveMovie(int selNo, int num) {
    	boolean isEmpty = true;	
	    for (Movie p : movieList) {
	        if (p != null) {
	            isEmpty = false;
	            break;
	        }
	    }	    
	    if(isEmpty) {
	    	System.out.println("현재 상영 중인 영화가 없습니다.");
	    	return 0;
	    }
	    
	    System.out.println("\n예매 할 영화의 번호를 입력하세요.");
		
	  		for(int i = 0; i < movieList.size(); i++) {
	  			System.out.println(i+1 + "." + movieList.get(i).title + " /" +
	  		movieList.get(i).price + "원 /" + movieList.get(i).screeningTime + "시 /" + "좌석 수: " + movieList.get(i).seatsAvailable);
	  		}
	  		selNo = inputInt("-->");
	  		
	  		if (selNo < 1 || selNo > movieList.size()) {
	  			System.out.println("잘못된 번호입니다.");
	  			return 0;
	  		}
	  		
	  		num = inputInt("인원: ");
	  		
	  		Movie selected = movieList.get(selNo-1);
	  		
	  		if(!selected.canReserveMovie(num)) {
	  			System.out.print("좌석이 부족합니다.");
	  			return 0;
	  		}
	  		
	  		if(selected.seatsAvailable == 0)
	  			movieList.remove(selNo-1);

	  		int total = selected.price * num;
	  		
	  		System.out.println(selected.title + "의 좌석을 " + num + "개 선택하셨습니다.");
	  		System.out.print("총 금액: " + total + "원");
	  		profit += total;
	  		currentUser.getReceipt().addMovieTicket(selected, num);
	  		return total;
	}
    
    public void showReview() {

    	System.out.println("1. 리뷰 작성");
    	System.out.println("2. 리뷰 보기");
    	int sel = inputInt("-->");
    	
    	if (movieList.isEmpty()) {
            System.out.println("등록된 영화가 없습니다.");
            return;
        }

    	if (sel == 1) {
    		List<Movie> reservedMovies = currentUser.getReceipt().movieTickets;
    		
    		if (reservedMovies.isEmpty()) {
    	        System.out.println("예매한 영화가 없습니다.");
    	        return;
    	    }
    		
    		List<Movie> distinctMovies = new ArrayList<>();
    	    for (Movie m : reservedMovies) {
    	        boolean alreadyExists = false;
    	        for (Movie unique : distinctMovies) {
    	            if (unique.title.equals(m.title)) {
    	                alreadyExists = true;
    	                break;
    	            }
    	        }
    	        if (!alreadyExists) {
    	        	distinctMovies.add(m);
    	        }
    	    }
  
    		System.out.println("리뷰 남길 영화를 선택하세요:");
    		for (int i = 0; i < distinctMovies.size(); i++) {
    			System.out.println((i + 1) + ". " +distinctMovies.get(i).title);
    		}
    		int idx = inputInt("-->");
    		if (idx < 1 || idx > distinctMovies.size()) {
    			System.out.println("잘못된 번호입니다.");
    			return;
    		}
    		
    		Movie selectedMovie = distinctMovies.get(idx - 1);
    		System.out.print("리뷰 입력: ");
    		String content = scanner.nextLine();

            Review review = new Review(currentUser.getId(), selectedMovie.title, content);
            allReviews.add(review);
            System.out.println("리뷰 작성 완료");

    	} else if (sel == 2) {
    		System.out.println("\n ------- 리뷰 -------");
    		
    		if (allReviews.isEmpty()) {
    	        System.out.println("작성된 리뷰가 없습니다.");
    	        return;
    	    }
    		
    		for (Review r : allReviews) {
    		    System.out.println("[" + r.getMovieTitle() + "] " + r.getUserId() + "님의 리뷰: " + r.getContent());
    		}
    	}
    }

    public void showReceipt() {
    	currentUser.getReceipt().printReceipt();
    }
    
    private Member loginOrJoin() {
    	System.out.println("\n1. 로그인");
    	System.out.println("2. 회원가입");
    	int sel = inputInt("-->");

    	if (sel == 1) {
    		System.out.print("ID: ");
    		String id = scanner.nextLine();
    		System.out.print("PW: ");
    		String pw = scanner.nextLine();
    		return memberManager.login(id, pw);

    	} else if (sel == 2) {
    		System.out.print("새 ID: ");
    		String id = scanner.nextLine();
    		System.out.print("새 PW: ");
    		String pw = scanner.nextLine();
    		boolean success = memberManager.signUp(id, pw);
    		if (success) {
    			return memberManager.login(id, pw); 
    			} else {
    				return null;
    			}
    	    }
    	return null;
    }
		
	}
    

