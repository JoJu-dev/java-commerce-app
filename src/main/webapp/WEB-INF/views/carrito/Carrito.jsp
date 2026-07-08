
<%@page import="java.math.BigDecimal"%>
<%@page import="code.figueroa.models.carrito.ItemCarrito"%>
<%@page import="code.figueroa.services.shoppingcart.ShoppingCartServicesImpl"%>
<%@page import="code.figueroa.services.shoppingcart.ShoppingCartServices"%>
<%@page import="code.figueroa.models.carrito.Carrito"%>
<%@page import="code.figueroa.models.producto.Producto"%>
<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="code.figueroa.services.product.*"%>
<%
Carrito car = (Carrito) session.getAttribute("carro");
ShoppingCartServices cartImpl = new ShoppingCartServicesImpl(car);%>
<!DOCTYPE html>
<html lang="es">
<head>
<meta charset="UTF-8">
<title>Carrito de Compras</title>

<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.2.3/dist/css/bootstrap.min.css">

<link rel="stylesheet" href="assets/css/carrito/carrito.css">
</head>

<body>

<div class="container py-5">

	<h2 class="mb-4 fw-bold">🛒 Mi Carrito</h2>

	<div class="row">

		<!-- LISTA PRODUCTOS -->
		<div class="col-lg-8">

			<div class="card shadow border-0 cart-card">

				<div class="card-header bg-dark text-white fw-bold">
					Productos agregados
				</div>

				<div class="card-body">
					
					<% if (car != null) { %>
					<% Integer total; %>

					<% for (ItemCarrito  item: car.getCarrito()) { 
						
						total = 0;
					%>

					<div class="row align-items-center border-bottom py-3">

						<!-- Imagen -->
						<div class="col-md-2 text-center">
							<img
								src="https://via.placeholder.com/70"
								class="product-img">
						</div>

						<!-- Info -->
						<div class="col-md-4">
							<h5 class="mb-1"><%= item.getProducto().getNombre() %></h5>

							<p class="text-muted mb-1">
								SKU: <%= item.getProducto().getSku() %>
							</p>

							<span class="badge bg-secondary">
								<%= item.getProducto().getCategoria().getNombre() %>
							</span>
						</div>

						<!-- Precio -->
						<div class="col-md-2 text-center">
							<span class="fw-bold text-success">
								Q <%= item.getProducto().getPrecio() %>
							</span>
						</div>

						<!-- Cantidad -->
						<div class="col-md-2 text-center">

							<form action="<%=request.getContextPath()%>/Carrito/ActualizarCantidad"
								method="POST">

								<input type="hidden" name="id"
									value="<%= item.getProducto().getId() %>">

								<label class="form-control"><%= item.getCantidadProducto() %></label>

							</form>

						</div>

						<!-- Subtotal -->
						<div class="col-md-1 text-center">
							<span class="fw-bold">
								Q <%=item.importePorProducto() %>
							</span>
						</div>

						<!-- Eliminar -->
						<div class="col-md-1 text-center">

							<form
								action="<%=request.getContextPath()%>/Carrito/Eliminar"
								method="POST">

								<input type="hidden"
									name="id"
									value="<%= item.getProducto().getId() %>">

								<% if(car != null){ %>
								<button
									type="submit"
									class="btn btn-danger btn-sm">

									X

								</button>
								<%} %>

							</form>

						</div>

					</div>

					<% } %>

				</div>

			</div>

		</div>
  <%} %>
		<!-- RESUMEN -->
		<div class="col-lg-4">

			<div class="total-box">

				<h4 class="fw-bold mb-4">
					Resumen
				</h4>

				<div class="d-flex justify-content-between mb-3">
					<span>Subtotal</span>
					<span>Q <%=(car!=null)? car.importeTotal(): 0 %></span>
				</div>

				<div class="d-flex justify-content-between mb-3">
					<span>Envío</span>
					<span>Q  <%=(car!=null)? car.importeTotal(): 0 %></span>
				</div>

				<hr>

				<div class="d-flex justify-content-between mb-4">
					<h5>Total</h5>
					<h5 class="text-success">
						Q <%=(car!=null) ? car.importeTotal().add(new BigDecimal(25)) : 0 %>
					</h5>
				</div>

			<% if (car != null) {%>
			
				<button class="btn btn-success w-100 btn-lg">
					Finalizar Compra
				</button>
			<%} %>

			</div>

		</div>

	</div>

</div>
<script src="<%= request.getContextPath()%>/assets/js/carrito/carrito.js"></script> 
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.2.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>