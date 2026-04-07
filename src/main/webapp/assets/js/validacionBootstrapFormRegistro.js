
const form = document.getElementById('formRegistro');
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


document.getElementById("email").addEventListener("input", function() {
	const div = document.getElementById("email-div");
	var grupoE = div.parentElement;
	var error = grupoE.querySelector("small");
	if (error) {
		error.remove()
	}
});

document.getElementById("password").addEventListener("input", function() {
	const div = document.getElementById("pass-div");
	var grupoE = div.parentElement;
	var error = grupoE.querySelector("small");
	if (error) {
		error.remove()
	}
});



