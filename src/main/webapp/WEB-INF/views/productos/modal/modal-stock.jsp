<div class="modal fade" id="modalStock" tabindex="-1">

    <div class="modal-dialog">

        <div class="modal-content">

            <form action="${pageContext.request.contextPath}/Producto/Actualizar/Stock" method="post">

                <div class="modal-header">
                    <h5 class="modal-title">
                        Agregar Stock
                    </h5>

                    <button
                        type="button"
                        class="btn-close"
                        data-bs-dismiss="modal">
                    </button>
                </div>

                <div class="modal-body">

                    <input
                        type="hidden"
                        name="accion"
                        value="agregarStock">

                    <div class="mb-3">

                        <label>SKU</label>

                        <input
                            type="text"
                            id="skuModal"
                            name="sku"
                            class="form-control"
                            readonly>

                    </div>

                    <div class="mb-3">

                        <label>Cantidad</label>

                        <input
                            type="number"
                            name="cantidad"
                            min="1"
                            class="form-control"
                            id="cantidadStock"
                            required>

                    </div>

                </div>

                <div class="modal-footer">

                    <button
                        type="button"
                        class="btn btn-secondary"
                        data-bs-dismiss="modal">
                        Cancelar
                    </button>

                    <button
                        type="submit"
                        class="btn btn-success">
                        Guardar
                    </button>

                </div>

            </form>

        </div>

    </div>
 <script src="${pageContext.request.contextPath}/assets/js/producto/agregar-stockModal.js"></script> 
</div>
