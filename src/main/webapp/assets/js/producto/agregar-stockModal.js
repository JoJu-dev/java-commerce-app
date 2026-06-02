

const modalStock =
    document.getElementById('modalStock');

modalStock.addEventListener(
    'show.bs.modal',
    function (event) {

        const boton = event.relatedTarget;

        const sku =
            boton.getAttribute('data-sku');

        document.getElementById(
            'skuModal'
        ).value = sku;

    }
);

