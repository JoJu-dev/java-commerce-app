<%@page contentType="text/html"  pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="es">
<head>
<meta charset="UTF-8">
<title>Editar</title>

<!-- Bootstrap -->
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
<link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/login.css">
</head>

<body>

<!-- Navbar -->
<%@ include file="../../layout/navbar.jsp"%>

<!-- Contenedor principal -->
<div class="container py-5">

  <div class="row justify-content-center">

    <div class="col-12 col-sm-10 col-md-8 col-lg-6 col-xl-5">

      <div class="card shadow">

        <div class="card-header text-center fw-bold">Editar de Producto</div>

        <div class="card-body p-4">

          <form method="POST" id="ProductoActualizar" name="accion" action="${pageContext.request.contextPath}/Producto/Actualizar" novalidate>
            
            <div class="mb-3">
			<input type="hidden" class="form-control" id="id" name="id" value="${producto.getId()}">
			</div>
       
            <!-- sku -->
            <div class="mb-3">
              <label for="sku" class="form-label">SKU</label>
              <input type="text" class="form-control" id="sku" name="sku" value="${producto.getSku()}" required>
              <div class="invalid-feedback">Ingresa SKU.</div>
              	<c:if test="${erroresR != null && erroresR.containsKey('SKU')}">	
                  out.println("<small id='alertError' class='alert alert-danger py-1 px-2 mt-1 mb-0'>"+${erroresR.get('SKU')}+"</small>");
              	</c:if>
            </div>

            <!-- nombre producto -->
            <div class="mb-3">
              <label for="name" class="form-label">Nombre</label>
              <input type="text" class="form-control" id="name" name="name" value="${producto.getNombre()}" required>
              <div class="invalid-feedback">Ingresa nombre de producto.</div>
             	  <c:if test="${erroresR != null && erroresR.containsKey('name')}">
            	  out.println("<small id='alertError' class='alert alert-danger py-1 px-2 mt-1 mb-0'>"+${erroresR.get('name')}+"</small>");
            	  </c:if> 
            </div>

            <!-- Descripción -->
            <div class="mb-3">
              <label for="descripcion" class="form-label">Descripción del producto</label>
              <input type="text" class="form-control" id="descripcion" name="descripcion"  value="${prodcuto.getDescripcion()}">
            </div>

            <!-- precio -->
            <div class="mb-3">
              <label for="precio" class="form-label">Precio</label>
              <input type="number" class="form-control" id="precio" name="precio" value="${producto.getPrecio()}" required>
              <div class="invalid-feedback">Ingresa Precio por producto</div>
            	 <c:if test="${erroresR != null && erroresR.containsKey('precio')}"> 
            	  out.println("<small id='alertError' class='alert alert-danger py-1 px-2 mt-1 mb-0'>"+${erroresR.get('precio')}+"</small>");
            	  </c:if>  
              </div>

            <!-- stock -->
            <div id="" class="mb-3">
              <label for="stock" class="form-label">Existencia</label>
              <input type="number" class="form-control" id="stock" name="stock" value="${producto.getStock()}" min="1" max="500" required>
              <div class="invalid-feedback">Ingresa una cantidad de existencia.</div>
              <c:if test ="${erroresR != null && erroresR.containsKey('stock')}">
            	  out.println("<small class='alert alert-danger py-1 px-2 mt-2 mb-0'>"+${erroresR.get('stock')}+"</small>");
              </c:if>
            </div>

            <!-- categoría -->
          <div class="mb-3">
              <label for="categoria" class="form-label">Categoría</label>
              <select name="categoria" class="form-select" id="categoria" required>
              <option value="${producto.getCategoria().getId()}">(Seleccionada )${producto.getCategoria().getNombre()}</option>
              <c:forEach var="c" items="${cate}">
                <option value="${c.getId()}">${c.getNombre()}</option>
              </c:forEach>
              </select>
              <div class="invalid-feedback">Selecciona categoría.</div>
              <c:if test="${erroresR != null && erroresR.containsKey('categoria')}">
            	  out.println("<small class='alert alert-danger py-1 px-2 mt-2 mb-0'>"+${erroresR.get('categoria')}+"</small>");
              </c:if>
            </div>
            
            <!-- Botón -->
            <div class="d-grid">
              <button type="submit" class="btn btn-primary">Editar Producto</button>
            </div>

          </form>

        </div>

      </div>

    </div>

  </div>

</div>
 <script src="${pageContext.request.contextPath}/assets/js/producto/validacionBootstrapFormActualizar.js"></script> 
</body>
</html>