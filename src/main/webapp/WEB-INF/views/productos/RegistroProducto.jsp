<%@page contentType="text/html"  pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html lang="es">
<head>
<meta charset="UTF-8">
<title>Registro</title>

<!-- Bootstrap -->
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
<link rel="stylesheet" href="${pageContent.request.contentPath}/assets/css/login.css">
</head>

<body>

<!-- Navbar -->
<%@ include file="../../layout/navbar.jsp"%>

<!-- Contenedor principal -->
<div class="container py-5">

  <div class="row justify-content-center">

    <div class="col-12 col-sm-10 col-md-8 col-lg-6 col-xl-5">

      <div class="card shadow">

        <div class="card-header text-center fw-bold">Registro de Producto</div>

        <div class="card-body p-4">

          <form method="POST" id="ProductoRegistro" name="accion" action="${pageContent.request.contentPath}/Producto/Registro" novalidate>
            <!-- sku -->
            <div class="mb-3">
              <label for="sku" class="form-label">SKU</label>
              <input type="text" class="form-control" id="sku" name="sku" value="${param.sku}" required>
              <div class="invalid-feedback">Ingresa SKU.</div>
              
              <c:if test="${erroresR != null && erroresR.containsKey('SKU')}">
                  out.println("<small id='alertError' class='alert alert-danger py-1 px-2 mt-1 mb-0'>"+${erroresR.get('SKU')}+"</small>");
              </c:if>
            </div>

            <!-- nombre producto -->
            <div class="mb-3">
              <label for="name" class="form-label">Nombre</label>
              <input type="text" class="form-control" id="name" name="name" value="${param.name}" required>
              <div class="invalid-feedback">Ingresa nombre de producto.</div>
              <c:if test="${erroresR != null && erroresR.containsKey('name')}">
            	  out.println("<small id='alertError' class='alert alert-danger py-1 px-2 mt-1 mb-0'>"+${erroresR.get('name')}+"</small>");
             </c:if>	
            </div>

            <!-- Descripción -->
            <div class="mb-3">
              <label for="descripcion" class="form-label">Descripción del producto</label>
              <input type="text" class="form-control" id="descripciom" name="descripcion" value="${param.descripcion}" required>
              <div class="invalid-feedback">Ingrese descripción del producto</div>
              <c:if test="${erroresR != null && erroresR.containsKey('descripcion')"}>
            	  out.println("<small id='alertError' class='alert alert-danger py-1 px-2 mt-1 mb-0'>"+${erroresR.get('descripcion')}+"</small>");
              </c:if>
              </div>

            <!-- precio -->
            <div class="mb-3">
              <label for="precio" class="form-label">Precio</label>
              <input type="number" class="form-control" id="precio" name="precio" value="${param.precio}" required>
              <div class="invalid-feedback">Ingresa Precio por producto</div>
             <c:if test="${erroresR != null && erroresR.containsKey('precio')}">
            	 out.println("<small class='alert alert-danger py-1 px-2 mt-2 mb-0'>"+${erroresR.get('precio')}+"</small>");
             </c:if>
            </div>

            <!-- stock -->
            <div id="" class="mb-3">
              <label for="stock" class="form-label">Existencia</label>
              <input type="number" class="form-control" id="stock" name="stock" value="${param.stock}" min="1" max="500" required>
              <div class="invalid-feedback">Ingresa una cantidad de existencia.</div>
              <c:if test="${erroresR != null && erroresR.containsKey('stock')}">
            	  out.println("<small class='alert alert-danger py-1 px-2 mt-2 mb-0'>"+${erroresR.get('stock')}+"</small>");
              </c:if>
            </div>

            <!-- categoría -->
          <div class="mb-3">
              <label for="categoria" class="form-label">Categoría</label>
              <select name="categoria" class="form-select" id="categoria" required>
              <c:forEach var="c" items="${listCate}">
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
              <button type="submit" class="btn btn-primary">Guardar Producto</button>
            </div>

          </form>

        </div>

      </div>

    </div>

  </div>

</div>
 <script src="${pageContent.request.contentPath}/assets/js/producto/validacionBootstrapFormRegistro.js"></script> 

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>