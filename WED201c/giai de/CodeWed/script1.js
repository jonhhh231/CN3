const para2 = document.getElementById('p2');
// para2.remove();// xóa phầm tử
para2.setAttribute('onclick','alert("hello")'); // chỉnh sửa thuộc tính của phần tử

para2.setAttribute('id','p5'); // sửa id cho phần tử
para2.classList.add('quote'); // thêm class 
para2.classList.toggle('paragraph2',false); // câu lệnh toggle thì khi nào tìm thấy thì xóa và khi nào không tìm thấy thì thêm vào
// thêm true or false thì đảm bảo giá trị dược thêm vào hoặc đảm bảo nó bị xóa đi
para2.style.color='red';// chỉnh sửa style
