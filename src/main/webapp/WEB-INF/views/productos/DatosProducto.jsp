<%@page import="code.figueroa.models.producto.Producto"%>
<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="code.figueroa.services.product.*"%>
<%

ProductServices prodServ = new ProductServicesImpl();
List<Producto> prod = prodServ.listar();
%>
<%@ include file="../../layout/navbar.jsp"%>
<%@ include file="modal/modal-stock.jsp" %>

<!DOCTYPE html>
<html lang="es">
<head>
<meta charset="UTF-8">
<title>Ejemplo Tabla CRUD</title>
<!-- Bootstrap CSS -->
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.2.3/dist/css/bootstrap.min.css"
	rel="stylesheet">
</head>
<body>
	<div class="container mt-5">
		<h2 class="mb-4">Panel Administrativo de Productos</h2>
		<a href="<%=request.getContextPath()%>/Producto/Registro" name="accion" value="registrar"
			class="btn btn-success mb-3">Crear Nuevo</a>


		<!-- BotÃ³n Crear -->

		<main class="col-md-9 col-lg-10 p-4" id="contenido-principal">
			<!-- Tabla -->
			<div class="container py-4">

				<div class="card shadow">

					<div class="card-header fw-bold">Lista de Productos</div>

					<div class="card-body">

						<div class="table-responsive">

							<table class="table table-hover align-middle">

								<thead class="table-dark">
									<tr>
									   <th>sku</th>
										<th>Nombre</th>
										<th>Desripción</th>
										<th>Precio</th>
										<th>Stock</th>
										<th>Categoría</th>
										<th>Activo</th>
										<th class="text-center">Acciones</th>
									</tr>
								</thead>
								<tbody>
									<% for (Producto p : prod) { %>
								 
									<tr>
									    <td><%= p.getSku() %></td>
										<td><%= p.getNombre()%></td>
										<td><%= p.getDescripcion() %></td>
										<td><span class="badge bg-secondary"> <%= p.getPrecio()%></span></td>
										<td><%= p.getStock() %></td>
										<td><%= p.getCategoria().getNombre() %></td>
										<td><%= p.getActivo() %></td>
										<td class="text-center">
											<div class="d-flex justify-content-center gap-2">
												<form action="<%=request.getContextPath()%>/Producto/Actualizar" method="GET" class="m-0">
													<input type="hidden" name="id"
														value="<%= p.getId() %>">
													<button type="submit" class="btn btn-primary btn-sm"
														name="accion" value="editar">Editar</button>
												</form>
												<form action="<%=request.getContextPath() %>/Producto/Eliminar" method="POST" class="m-0">
													<input type="hidden" name="id"
														value="<%=p.getId()%>">
													<button type="submit" class="btn btn-danger btn-sm"
														name="accion" value="eliminar">Eliminar</button>
												</form>
												
												 <button type="button" class="btn btn-success btn-sm btn-stock" data-sku=<%= p.getSku() %> data-bs-toggle="modal"  
												 data-bs-target="#modalStock">+Stock</button>
											</div>
										</td>
									</tr>
									<% } %>
								</tbody>
							</table>
						</div>
					</div>
				</div>
			</div>
		</main>
	</div>

	<!-- Bootstrap JS (opcional para componentes) -->
	<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.2.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>