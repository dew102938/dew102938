let cartList = [];

function addToCart(menuId) {
    // 메뉴 이름 가져오기
    const name = document.getElementById(menuId + '-name').innerText;

    // 아이스, 핫 옵션 가져오기
    let tempValue = "";

    const selectedTemp = document.querySelector('input[name="' + menuId + '-temp"]:checked');

    if (selectedTemp) {
        tempValue = selectedTemp.value;
    }

    // 수량 가져오기
    const count = document.getElementById(menuId + '-count').value;

    const orderItem = {
        menuName: name,
        option: tempValue,
        quantity: count,
    };

    cartList.push(orderItem);
    if (tempValue === "") {
        alert(`${name} ${count}개 추가`);
    } else {
        alert(`${name} (${tempValue}) ${count}개 추가`);
    }
}

function showReceipt() {
    const modalBody = document.getElementById('receipt-body');
    modalBody.innerHTML = '';

    if (cartList.length === 0) {
        modalBody.innerHTML = '<p class="text-center">내역이 없습니다.</p>';
        return;
    }

    let listHtml = "<ul class='list-group'>";

    cartList.forEach(function (item) {
        listHtml += `
            <li class="list-group-item d-flex justify-content-between align-items-center">
                <div>
                    <span class="fw-bold">${item.menuName}</span>
                    ${item.option ? `<span class="badge bg-warning text-dark ms-2">${item.option}</span>` : ""}
                </div>
                <span>${item.quantity}개</span>
            </li>
        `;
    });
    listHtml += "</ul>";

    modalBody.innerHTML = listHtml;
}

// 결제 함수
function checkout() {

    if (cartList.length === 0) {
        alert("메뉴를 담아주세요");
        return;
    }

    const addrInput = document.getElementById('address-input');

    if (!addrInput || addrInput.value.trim() === "") {
        alert("배달 받으실 주소를 입력해주세요");
        addrInput.focus();
        return;
    }
    alert("결제가 완료되었습니다");
    location.reload();
}