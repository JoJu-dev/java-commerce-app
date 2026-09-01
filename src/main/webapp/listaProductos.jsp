<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="code.figueroa.services.product.*"%>

<%@ taglib prefix="c" uri="jakarta.tags.core" %>


<!DOCTYPE html>
<html lang="es">

<head>
<meta charset="UTF-8">
<title>Tienda Online</title>

<!-- Bootstrap -->
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.2.3/dist/css/bootstrap.min.css"
	rel="stylesheet">

<!-- Bootstrap Icons -->
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.5/font/bootstrap-icons.css">

<link rel="stylesheet" href="assets/css/listaCarrito/listaProductos.css">


</head>

<body>

<div class="container py-5">

	<!-- ENCABEZADO -->
	<div class="d-flex justify-content-between align-items-center mb-4">

		<h2 class="fw-bold">
			🛍 Productos Disponibles
		</h2>

		<!-- BOTON CARRITO -->
		<div class="justify-content-between align-items-center mb-4">
		 <a href="<%=request.getContextPath() %>/logout" class="btn btn-primary my-2 my-sm-0">Logout</a>
		<a href="${carrito.getCarrito().size() !=0 ? pageContext.request.contextPath.concat('/Carrito/Listar') : ''}" class="btn btn-dark  position-relative"><i class="bi bi-cart-fill"></i> Ver Carrito
		  <span class="position-absolute top-0 start-100 translate-middle badge rounded-pill bg-danger">
            ${CantidadCarrito}
        </span>
		 </a>
		</div>
	</div>

	<!-- FILTROS Y BUSQUEDA -->
	<div class="card border-0 shadow-sm mb-4 filter-card">

		<div class="card-body">

			<form method="GET">

				<div class="row g-3 align-items-center">

					<!-- BUSCADOR -->
					<div class="col-md-5">

						<div class="input-group">

							<span class="input-group-text bg-white border-end-0">

								<i class="bi bi-search"></i>

							</span>

							<input type="text" class="form-control border-start-0" name="buscar" placeholder="Buscar productos...">

						</div>

					</div>

					<!-- CATEGORIAS -->
					<div class="col-md-3">

						<select class="form-select" name="categoria">

							<option value=""> Todas las categorías </option>

							<option value="1">Electrónica</option>

							<option value="2">Ropa</option>

							<option value="3">Hogar</option>

						</select>

					</div>

					<!-- ORDEN -->
					<div class="col-md-2">

						<select	class="form-select" name="orden">

							<option value="">Ordenar</option>

							<option value="precioAsc">Precio ↑</option>

							<option value="precioDesc">Precio ↓</option>

							<option value="nombre">A-Z</option>

						</select>

					</div>

					<!-- BOTON -->
					<div class="col-md-2 d-grid">

						<button	type="submit" class="btn btn-dark">
							<i class="bi bi-funnel"></i>Filtrar
						</button>

					</div>

				</div>

			</form>

		</div>

	</div>

	<!-- GRID PRODUCTOS -->
	<div class="row g-4">
        <c:forEach var="p" items="${listaProductos}">

		<!-- COLUMNA -->
		<div class="col-md-6 col-lg-4 col-xl-3">

			<!-- CARD -->
			<div class="card product-card">

				<!-- IMAGEN -->
				<img src="https://via.placeholder.com/300x220" class="product-image" alt="producto">

				<!-- CONTENIDO -->
				<div class="card-body d-flex flex-column">

					<!-- CATEGORIA -->
					<span class="badge bg-secondary category-badge mb-2">

						${p.getCategoria().getNombre()}

					</span>

					<!-- NOMBRE -->
					<h5 class="title-product">

						${p.getNombre()}

					</h5>

					<!-- DESCRIPCION -->
					<p class="text-muted small flex-grow-1">

						${p.getDescripcion()} 
					
					</p>
					<!-- SKU Y STOCK-->
					<p><strong>SKU: </strong>${p.getSku()} <strong>Stock:</strong> ${p.getStock()}</p>
						
					<!-- PRECIO -->
					<div class="price mb-3">

						Q ${p.getPrecio()}

					</div>

					<!-- BOTONES -->
					<div class="d-grid gap-2">

						<!-- AGREGAR CARRITO -->
						<form
							action="${pageContext.request.contextPath}/Carrito/Agregar"
							method="POST">

							<input
								type="hidden"
								name="id"
								value="${p.getId()}">

							<button
								type="submit"
								class="btn btn-success btn-cart w-100">

								<i class="bi bi-cart-plus"></i>

								Agregar al carrito

							</button>

						</form>

						<!-- VER DETALLE -->
						<button
							class="btn btn-outline-dark">

							<i class="bi bi-eye"></i>

							Ver Detalle

						</button>

					</div>

				</div>

			</div>

		</div>
		</c:forEach>

	</div>

</div>

<!-- Bootstrap JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.2.3/dist/js/bootstrap.bundle.min.js"></script>

</body>

</html>