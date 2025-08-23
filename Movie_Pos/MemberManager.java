import java.util.ArrayList;
import java.util.List;

public class MemberManager {
    private List<Member> memberList;

    public MemberManager() {
        memberList = new ArrayList<>();
    }

    public boolean signUp(String id, String pw) {
        for (Member member : memberList) {
            if (member.getId().equals(id)) {
                System.out.println("이미 존재하는 ID입니다.");
                return false;
            }
        }
        memberList.add(new Member(id, pw));
        System.out.println("회원 가입이 완료되었습니다.");
        return true;
    }

    public Member login(String id, String pw) {
        for (Member member : memberList) {
            if (member.getId().equals(id) && member.checkPassword(pw)) {
                System.out.println("\n로그인 성공");
                return member;
            }
        }
        System.out.println("ID 또는 비밀번호가 올바르지 않습니다.");
        return null;
    }

    public void printMembers() {
        if (memberList.isEmpty()) {
            System.out.println("등록된 회원이 없습니다.");
            return;
        }
        System.out.println("---- 전체 회원 목록 ----");
        for (Member member : memberList) {
            System.out.println("- " + member.getId());
        }
    }

    public void printMemberReviews(String id, List<Movie> movieList) {
        boolean hasReview = false;

        for (Movie movie : movieList) {
            for (String review : movie.getReviews()) {
                if (review.startsWith("[" + id + "]")) {
                    if (!hasReview) {
                        System.out.println("[" + id + "]님의 리뷰 목록:");
                        hasReview = true;
                    }
                    System.out.println("- 영화: " + movie.title + " / 리뷰: " + review);
                }
            }
        }

        if (!hasReview) {
            System.out.println("리뷰가 없습니다.");
        }
    }
}
