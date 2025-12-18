document.querySelector("button[type='submit']").addEventListener("click", function (event) {

    // 버튼 누르면 새로고침 되는 것 막기
    event.preventDefault();

    let userId = document.getElementById("userId").value;
    let userReview = document.getElementById("userReview").value;
    let starScore = document.getElementById("starSelect").value;

    if (userId == "" || userReview == "") {
        alert("아이디와 리뷰를 입력해주세요");
        return;
    }

    let stars = "★".repeat(starScore);

    //새로운 리뷰 HTML 모양 만들기
    let newHtml = `
                <div class="review">
                    <span class="text-warning me-2">${stars}</span>
                    <span>${userReview}</span>
                    <span class="fw-bold ms-auto">${userId}</span>
                </div>
            `;

    // 리뷰 목록 맨 아래에 추가
    document.getElementById("reviewList").insertAdjacentHTML('beforeend', newHtml);

    // 입력창 깨끗하게 비우기
    document.getElementById("userId").value = "";
    document.getElementById("userReview").value = "";
    document.getElementById("starSelect").value = 1;
});