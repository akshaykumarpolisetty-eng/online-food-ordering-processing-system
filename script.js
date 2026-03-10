let menu = [
{id:1,name:"Pizza",price:250},
{id:2,name:"Burger",price:150},
{id:3,name:"Biryani",price:300},
{id:4,name:"Pasta",price:200},
{id:5,name:"Fried Rice",price:180}
];

let orders = [];
let history = [];
let cancelStack = [];

function displayMenu(){

let menuDiv = document.getElementById("menu");
menuDiv.innerHTML="";

menu.forEach(item => {

let card=document.createElement("div");

card.innerHTML = `
<h3>${item.name}</h3>
<p>Price: ₹${item.price}</p>
<button onclick="placeOrder(${item.id})">Order</button>
`;

menuDiv.appendChild(card);

});

}

function placeOrder(id){

let item = menu.find(m => m.id === id);

orders.push(item);

updateOrders();

}

function updateOrders(){

let list=document.getElementById("orders");

list.innerHTML="";

orders.forEach(o=>{

let li=document.createElement("li");

li.innerText = o.name + " ₹" + o.price;

list.appendChild(li);

});

}

function processOrder(){

if(orders.length===0) return;

let order = orders.shift();

history.push(order);

updateOrders();
updateHistory();

}

function cancelOrder(){

if(orders.length===0) return;

let order = orders.pop();

cancelStack.push(order);

updateOrders();

}

function undoCancel(){

if(cancelStack.length===0) return;

let order = cancelStack.pop();

orders.push(order);

updateOrders();

}

function updateHistory(){

let list=document.getElementById("history");

list.innerHTML="";

history.forEach(o=>{

let li=document.createElement("li");

li.innerText = o.name + " ₹" + o.price;

list.appendChild(li);

});

}

function sortOrders(){

orders.sort((a,b)=>a.price-b.price);

updateOrders();

}

displayMenu();