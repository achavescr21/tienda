function preview(evt){
  const [file] = evt.target.files || [];
  if(!file) return;
  const img = document.getElementById('prevImg');
  if(img) img.src = URL.createObjectURL(file);
}
