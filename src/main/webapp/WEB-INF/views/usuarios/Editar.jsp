<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="es">

<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Actualizar Registro de Usuario</title>
<!-- Bootstrap CSS -->
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css"
	rel="stylesheet">
<link rel="stylesheet" href="${pageContent.request.contextPath}/assets/css/login.css">

</head>
<body>
<!-- Navbar -->
<%@ include file="../../layout/navbar.jsp"%>
	<div class="container py-5">

		<div class="row justify-content-center">

			<div class="col-12 col-sm-10 col-md-8 col-lg-6 col-xl-5">

				<div class="card shadow">

					<div class="card-header text-center fw-bold">Actualizar
						Registro de Usuario</div>

					<div class="card-body p-4">


						<form method="POST" id="Actualizar" name="accion"
							action="${pageContext.request.contextPath}/Usuario/Actualizar" novalidate>
							<div class="mb-3">
								<input
									type="hidden" class="form-control" id="id" name="id"
									value="${Usuario.getId()}">
							</div>
							<!-- Nombre -->
							<div class="mb-3">
								<label for="name" class="form-label">Nombre</label> <input
									type="text" class="form-control" id="name" name="name"
									value="${Usuario.getNombre()}" required>
								<div class="invalid-feedback">No puede esta vacio</div>
								<c:if test="${ ErroresUp != null && ErroresUp.containsKey('name')}">
										out.println("<small id='alertError' class='alert alert-danger py-1 px-2 mt-1 mb-0'>"+${ErroresUp.get('name')}+"</small>");
              					</c:if>
							</div>

							<!-- Apellido -->
							<div class="mb-3">
								<label for="lastName" class="form-label">Apellido</label> <input
									type="text" class="form-control" id="lastName" name="lastName"
									value="${Usuario.getApellido()}" required>
								<div class="invalid-feedback"></div>
								 
								<c:if test ="${ErroresUp != null && ErroresUp.containsKey('lastName')}">
									out.println("<small id='alertError' class='alert alert-danger py-1 px-2 mt-1 mb-0'>"+${ErroresUp.get('lastName')}+"</small>");
								 </c:if>
							</div>

							<!-- Fecha de nacimiento -->
							<div class="mb-3">
								<label for="DateOfBirth" class="form-label">Fecha de
									Nacimiento</label> <input type="date" class="form-control"
									id="dateOfBirth" name="dateOfBirth"
									value="${Usuario.getFechaNacimiento()}" required>
								<div class="invalid-feedback">Selecciona tu fecha denacimiento.</div>
								<c:if test="${ErroresUp != null && ErroresUp.containsKey('dateOfBirth')}">
									out.println("<small id='alertError' class='alert alert-danger py-1 px-2 mt-1 mb-0'>"+${ErroresUp.get('dateOfBirth')}+"</small>");
								
								</c:if>
							</div>

							<!-- Nickname -->
							<div class="mb-3">
								<label for="nickName" class="form-label">Nickname</label> <input
									type="text" class="form-control" id="nickName" name="nickName"
									value="${Usuario.getNickName()}" required>
								<div class="invalid-feedback">Ingresa un nickname.</div>
								<c:if test="${ ErroresUp != null && ErroresUp.containsKey('nickName')}">
									out.println("<small id ='alertError' class='alert alert-danger py-1 px-2 mt-1 mb-0'>"+${ErroresUp.get('nickName')}+"</small>");
								</c:if>
							</div>

							<!-- Correo -->
							<div class="mb-3">
								<label for="email" class="form-label">Correo Electrónico</label>
								<input type="email" class="form-control" id="email" name="email"
									value="${Usuario.getCorreo()}" >
								<div class="invalid-feedback">Ingresa un correo válido.</div>
								<c:if test="${ErroresUp != null && ErroresUp.containsKey('email')}">
									out.println("<small id ='alertError' class='alert alert-danger py-1 px-2 mt-1 mb-0'>"+${ErroresUp.get('email')}+"</small>");
								</c:if>
							</div>

							<!-- Contraseña -->
							<div class="mb-3">
								<label for="password" class="form-label">Contraseña</label> <input
									type="password" class="form-control" id="password"
									name="password" required minlength="6"
									value="${ Usuario.getPassword()}">
								<div class="invalid-feedback">La contraseña debe tener al
									menos 6 caracteres.</div>
									<c:if test="${ErroresUp != null && ErroresUp.containsKey('password')}">
									out.println("<small id ='alertError' class='alert alert-danger py-1 px-2 mt-1 mb-0'>"+${ErroresUp.get('password')}+"</small>");
								    </c:if>
							</div>

							<!-- Confirmar Contraseña -->
							<div class="mb-3">
								<label for="confirmPassword" class="form-label">Confirmar
									Contraseña</label> <input type="password" class="form-control"
									id="confirmPassword"  value="${Usuario.getPassword()}" name="confirmPassword" required autocomplete="new-password">
								<div class="invalid-feedback" id="confirmPasswordFeedback">
									Las contraseñas no coinciden.</div>
									<c:if test="${ErroresUp != null && ErroresUp.containsKey('confirmPassword')}">
            	  					out.println("<small class='alert alert-danger py-1 px-2 mt-2 mb-0'>"+${ErroresUp.get('confirmPassword')}+"</small>");
              						</c:if>
							</div>

							<!-- Rol -->
							<div class="mb-3">
								<label for="rol" class="form-label">Rol</label> <select
									name="rol" class="form-select" id="rol" required>
									<option value="${Usuario.getRol().IdRol()}"
										style="color: blue;">${ Usuario.getRol().Nombre()}
										(Rol Actual)
									</option>
									<option value="1">Administrador</option>
									<option value="2">Cliente</option>
									<option value="3">Usuario</option>
								</select>
								<div class="invalid-feedback">Selecciona un rol.</div>
								<c:if test="${ErroresUp!= null && ErroresUp.containsKey('rol')}">
									out.println("<small id ='alertError' class='alert alert-danger py-1 px-2 mt-1 mb-0'>"+${ErroresUp.get('rol')}+"</small>");
								</c:if>
							</div>

							<!-- Botón -->
							<div class="d-grid">
								<button type="submit" class="btn btn-primary">Actualizar</button>
							</div>

						</form>
					</div>
					<div class="card-footer text-center">
						¿Ya tienes cuenta? <a href="login.jsp">Iniciar sesión</a>
					</div>
				</div>
			</div>
		</div>
	</div>
	<!-- Bootstrap JS -->
	<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
      <script src="${pageContext.request.contextPath}/assets/js/validacionBootstrapFormActualizar.js"></script> 
</body>
</html>