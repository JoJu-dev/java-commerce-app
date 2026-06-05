
const form = document.getElementById('ProductoActualizar');
//Limpiar el formulario Cuando Carga
window.addEventListener("load", function() {
	form.classList.remove("was-validated");
});

form.addEventListener('submit', function(event) {

	if (!form.checkValidity()) {
		event.preventDefault();
		event.stopPropagation();

	}


	form.classList.add('was-validated');
}, false);
