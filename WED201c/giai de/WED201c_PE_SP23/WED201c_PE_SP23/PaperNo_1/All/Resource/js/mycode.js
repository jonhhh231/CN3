function tourselect(){
    let option = document.querySelector('#favoritetour');
    console.log(option.value);
    // get ra cai feetour thong qua id
    let feetour = document.querySelector('#feetour');
    feetour.innerText=option.value+'$/Person';
}


function totalamount(){
    // ngan trang khong quay lai defaut
      event.preventDefault(); 
    // lay ra fee
    let fee = document.querySelector('#favoritetour').value;
    // lay ra so luong nguoi
    let totalpeople = document.querySelector('#totalpeople').value;
    // tinh tong don hang
    let totalamount = fee*totalpeople;
    // chinh sua lai trong html
    let amount = document.querySelector('#total-amount');
    amount.innerHTML='Total Amount: ' + totalamount + '$';
}