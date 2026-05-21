<%@page import="code.figueroa.models.usuario.Usuario"%>
<%@page import="java.util.Optional"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="code.figueroa.services.user.*"%>
<%@page import="java.util.List"%>
<%@page import="java.util.Map"%>



<%
UserServices userImpl = new UserServicesImpl();
Usuario getUser = (Usuario) request.getAttribute("Usuario");
%>
<%Map<String,String> getUserError = (Map<String,String>) request.getAttribute("ErroresUp"); %>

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
<link rel="stylesheet" href="<%=request.getContextPath()%>/assets/css/login.css">

</head>
<body>
<%@ include file="../../layout/navbar.jsp"%>
	<div class="container py-5">

		<div class="row justify-content-center">

			<div class="col-12 col-sm-10 col-md-8 col-lg-6 col-xl-5">

				<div class="card shadow">

					<div class="card-header text-center fw-bold">Actualizar
						Registro de Usuario</div>

					<div class="card-body p-4">


						<form method="POST" id="Actualizar" name="accion"
							action="<%=request.getContextPath() %>/Usuario/Actualizar" novalidate>
							<div class="mb-3">
								<input
									type="hidden" class="form-control" id="id" name="id"
									value="<%=getUser.getId()%>">
							</div>
							<!-- Nombre -->
							<div class="mb-3">
								<label for="name" class="form-label">Nombre</label> <input
									type="text" class="form-control" id="name" name="name"
									value="<%=getUser.getNombre()%>" required>
								<div class="invalid-feedback">No puede esta vacio</div>
								
								<%
              						if(getUserError != null && getUserError.containsKey("name")){
                  						out.println("<small id='alertError' class='alert alert-danger py-1 px-2 mt-1 mb-0'>"+getUserError.get("name")+"</small>");
              						}
            				  %>
							</div>

							<!-- Apellido -->
							<div class="mb-3">
								<label for="lastName" class="form-label">Apellido</label> <input
									type="text" class="form-control" id="lastName" name="lastName"
									value="<%=getUser.getApellido()%>" required>
								<div class="invalid-feedback"></div>
								<% 
								 if(getUserError != null && getUserError.containsKey("lastName")){
									out.println("<small id='alertError' class='alert alert-danger py-1 px-2 mt-1 mb-0'>"+getUserError.get("lastName")+"</small>");
								 }

								%>
							</div>

							<!-- Fecha de nacimiento -->
							<div class="mb-3">
								<label for="DateOfBirth" class="form-label">Fecha de
									Nacimiento</label> <input type="date" class="form-control"
									id="dateOfBirth" name="dateOfBirth"
									value="<%=getUser.getFechaNacimiento()%>" required>
								<div class="invalid-feedback">Selecciona tu fecha denacimiento.</div>
								<% if(getUserError != null && getUserError.containsKey("dateOfBirth")){
							
									out.println("<small id='alertError' class='alert alert-danger py-1 px-2 mt-1 mb-0'>"+getUserError.get("dateOfBirth")+"</small>");
								
								} %>
							</div>

							<!-- Nickname -->
							<div class="mb-3">
								<label for="nickName" class="form-label">Nickname</label> <input
									type="text" class="form-control" id="nickName" name="nickName"
									value="<%=getUser.getNickName()%>" required>
								<div class="invalid-feedback">Ingresa un nickname.</div>
								<% if(getUserError != null && getUserError.containsKey("nickName")) {
									out.println("<small id ='alertError' class='alert alert-danger py-1 px-2 mt-1 mb-0'>"+getUserError.get("nickName")+"</small>");
								}%>
							</div>

							<!-- Correo -->
							<div class="mb-3">
								<label for="email" class="form-label">Correo Electrónico</label>
								<input type="email" class="form-control" id="email" name="email"
									value="<%=getUser.getCorreo()%>" >
								<div class="invalid-feedback">Ingresa un correo válido.</div>
								<% if(getUserError != null && getUserError.containsKey("email")) {
									out.println("<small id ='alertError' class='alert alert-danger py-1 px-2 mt-1 mb-0'>"+getUserError.get("email")+"</small>");
								}%>
							</div>

							<!-- Contraseña -->
							<div class="mb-3">
								<label for="password" class="form-label">Contraseña</label> <input
									type="password" class="form-control" id="password"
									name="password" required minlength="6"
									value="<%=getUser.getPassword()%>">
								<div class="invalid-feedback">La contraseña debe tener al
									menos 6 caracteres.</div>
									<% if(getUserError != null && getUserError.containsKey("password")) {
									out.println("<small id ='alertError' class='alert alert-danger py-1 px-2 mt-1 mb-0'>"+getUserError.get("password")+"</small>");
								}%>
							</div>

							<!-- Confirmar Contraseña -->
							<div class="mb-3">
								<label for="confirmPassword" class="form-label">Confirmar
									Contraseña</label> <input type="password" class="form-control"
									id="confirmPassword"  value="<%=getUser.getPassword()%>" name="confirmPassword" required autocomplete="new-password">
								<div class="invalid-feedback" id="confirmPasswordFeedback">
									Las contraseñas no coinciden.</div>
									<%if(getUserError != null && getUserError.containsKey("confirmPassword")){
            	  					out.println("<small class='alert alert-danger py-1 px-2 mt-2 mb-0'>"+getUserError.get("confirmPassword")+"</small>");
              } %>
							</div>

							<!-- Rol -->
							<div class="mb-3">
								<label for="rol" class="form-label">Rol</label> <select
									name="rol" class="form-select" id="rol" required>
									<option value="<%=getUser.getRol().IdRol()%>"
										style="color: blue;"><%=getUser.getRol().Nombre()%>
										(Rol Actual)
									</option>
									<option value="1">Administrador</option>
									<option value="2">Cliente</option>
									<option value="3">Usuario</option>
								</select>
								<div class="invalid-feedback">Selecciona un rol.</div>
								<% if(getUserError != null && getUserError.containsKey("rol")) {
									out.println("<small id ='alertError' class='alert alert-danger py-1 px-2 mt-1 mb-0'>"+getUserError.get("rol")+"</small>");
								}%>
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
      <script src="<%= request.getContextPath()%>/assets/js/validacionBootstrapFormActualizar.js"></script> 
</body>
</html>