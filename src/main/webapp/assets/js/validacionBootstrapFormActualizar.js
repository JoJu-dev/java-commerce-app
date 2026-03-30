
const form = document.getElementById('Actualizar');



//Limpiar el formulario Cuando Carga
window.addEventListener("load", function() {
	form.classList.remove("was-validated");
});

form.addEventListener('submit', function(event) {
	var password = document.getElementById("password")
	var confirmPassword = document.getElementById("confirmPassword")
	var esValido = form.checkValidity();


	if (password.value != confirmPassword.value) {
		confirmPassword.classList.add("is-invalid")
		esValido = false;
	} else {
		confirmPassword.classList.remove("is-invalid");
		confirmPassword.classList.add("is-valid");
	}




		if (!esValido) {
			event.preventDefault();
			event.stopPropagation();

		}

		form.classList.add('was-validated');
	}, false);


//Limpiar input de validaciones servlet
const inputs = document.querySelectorAll('input');

inputs.forEach(function(input) {
	input.addEventListener('focus', function(){
		document.getElementById('alertError').remove();
	});
});
 