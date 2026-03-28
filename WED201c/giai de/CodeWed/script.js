const headings = document.getElementsByClassName('heading');
console.log(headings);

const head = document.getElementById('h1');

const body = document.querySelector('body');
// body.append("toi ten dat ");

document.body.append('toibi ngu'); // có thể dùng cách này thay thế cho cách bên trên
const newDiv =document.createElement('div');
newDiv.innerHTML="<b> Hello world</b>"
body.append(newDiv);
// sự khác biệt của textcontent với innerHTML
const newDiv2 =document.createElement('div');
newDiv2.textContent="<b> Hello world</b>"
body.append(newDiv2);

// cách an toàn hơn

const newDiv3 = document.createElement('div');
const bold = document.createElement('b');
bold.innerText='con cac';
newDiv3.append(bold);
body.append(newDiv3);

