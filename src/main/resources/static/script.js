const API="/books";
let editId=null;
let page=0;
const size=5;

load();

function load(){
 fetch(API)
 .then(r=>r.json())
 .then(d=>{
  window.all=d;
  show();
 });
}

function show(){
 let start=page*size;
 let data=all.slice(start,start+size);

 let rows="";
 data.forEach(b=>{

 rows+=`
 <tr>
 <td>${b.title}</td>
 <td>${b.author}</td>
 <td>${b.genre}</td>

 <td>
 ${b.available
  ? `<button class="btn btn-info btn-sm"
      onclick="borrowBook(${b.id})">Borrow</button>`
  : `<span class="badge bg-secondary">Borrowed</span>
     <button class="btn btn-success btn-sm ms-1"
      onclick="returnBook(${b.id})">Return</button>`
 }

 <button class="btn btn-warning btn-sm"
  onclick="edit(${b.id})">Edit</button>

 <button class="btn btn-danger btn-sm"
  onclick="del(${b.id})">Delete</button>
 </td>

 </tr>`;
 });

 bookList.innerHTML=rows;
}

function borrowBook(id){
 let name=prompt("Borrower name?");
 if(!name) return;

 fetch("/borrow/"+id+"?name="+name,{
  method:"POST"
 }).then(()=>{
  toast("Book borrowed");
  load();
 });
}

// RETURN BOOK (latest borrow record)
function returnBook(bookId){
 fetch("/borrow/history")
 .then(r=>r.json())
 .then(data=>{
  let record=data.find(x=>
    x.book.id===bookId && !x.returnDate);

  if(!record){
   alert("No active borrow found");
   return;
  }

  fetch("/borrow/return/"+record.id,{
   method:"PUT"
  }).then(()=>{
   toast("Book returned");
   load();
  });
 });
}

function saveBook(){
 let book={
  title:title.value,
  author:author.value,
  genre:genre.value,
  available:true
 };

 if(!book.title||!book.author){
  alert("Fill required fields");
  return;
 }

 let method=editId?"PUT":"POST";
 let url=editId?API+"/"+editId:API;

 fetch(url,{
  method,
  headers:{"Content-Type":"application/json"},
  body:JSON.stringify(book)
 }).then(()=>{
  toast("Saved");
  editId=null;
  clear();
  load();
 });
}

function edit(id){
 fetch(API+"/"+id)
 .then(r=>r.json())
 .then(b=>{
  title.value=b.title;
  author.value=b.author;
  genre.value=b.genre;
  editId=id;
 });
}

function del(id){
 if(confirm("Delete book?")){
  fetch(API+"/"+id,{method:"DELETE"})
  .then(()=>{
   toast("Deleted");
   load();
  });
 }
}

function searchBooks(){
 let k=search.value.toLowerCase();

 if(!k){ load(); return; }

 let filtered=all.filter(b=>
  b.title.toLowerCase().includes(k) ||
  b.author.toLowerCase().includes(k));

 showBooks(filtered);
}

function showBooks(data){
 let rows="";
 data.forEach(b=>{
 rows+=`
 <tr>
 <td>${b.title}</td>
 <td>${b.author}</td>
 <td>${b.genre}</td>
 <td>
 ${b.available
  ? `<button class="btn btn-info btn-sm"
      onclick="borrowBook(${b.id})">Borrow</button>`
  : `<span class="badge bg-secondary">Borrowed</span>`
 }
 </td>
 </tr>`;
 });
 bookList.innerHTML=rows;
}

function prev(){ if(page>0){page--;show();}}
function next(){ if((page+1)*size<all.length){page++;show();}}

function clear(){
 title.value="";
 author.value="";
 genre.value="";
}

function toast(msg="Success"){
 document.querySelector(".toast-body").innerText=msg;
 let t=new bootstrap.Toast(document.getElementById("toast"));
 t.show();
}
