// Almacenamiento de productos
let productos = [
    {
        nombre: "Producto 1",
        precio: 10.0,
        categoria: "Electrónica",
        disponibilidad: "Disponible",
        envioGratuito: true,
        garantiaExtendida: false,
        enOferta: false,
        descripcion: "Descripción del producto 1"
    },
    {
        nombre: "Producto 2",
        precio: 20.0,
        categoria: "Hogar",
        disponibilidad: "No disponible",
        envioGratuito: false,
        garantiaExtendida: true,
        enOferta: true,
        descripcion: "Descripción del producto 2"
    },
    {
        nombre: "Producto 3",
        precio: 30.0,
        categoria: "Ropa",
        disponibilidad: "Disponible",
        envioGratuito: true,
        garantiaExtendida: true,
        enOferta: false,
        descripcion: "Descripción del producto 3"
    }
];

// Elementos del DOM
const modal = new bootstrap.Modal(document.getElementById('productoModal'));
const productoForm = document.getElementById('productoForm');

// Cargar productos iniciales
window.onload = function() {
    actualizarTabla();
};

// Mostrar formulario para nuevo producto
function mostrarFormulario() {
    limpiarFormulario();
    modal.show();
}

// Guardar producto
function guardarProducto() {
    if (!productoForm.checkValidity()) {
        productoForm.reportValidity();
        return;
    }

    const producto = {
        nombre: document.getElementById('nombreField').value,
        precio: parseFloat(document.getElementById('precioField').value),
        categoria: document.getElementById('categoriaSelect').value,
        disponibilidad: document.querySelector('input[name="disponibilidad"]:checked').value,
        envioGratuito: document.getElementById('envioCheck').checked,
        garantiaExtendida: document.getElementById('garantiaCheck').checked,
        enOferta: document.getElementById('ofertaCheck').checked,
        descripcion: document.getElementById('descripcionArea').value
    };

    productos.push(producto);
    actualizarTabla();
    modal.hide();
    mostrarMensaje('Producto guardado exitosamente', 'success');
}

// Actualizar tabla de productos
function actualizarTabla() {
    const tbody = document.getElementById('productosTableBody');
    tbody.innerHTML = '';

    productos.forEach((producto, index) => {
        const tr = document.createElement('tr');
        tr.innerHTML = `
            <td>${producto.nombre}</td>
            <td>$${producto.precio.toFixed(2)}</td>
            <td>${producto.categoria}</td>
            <td>${producto.disponibilidad}</td>
            <td>${producto.envioGratuito ? 'Sí' : 'No'}</td>
            <td>${producto.garantiaExtendida ? 'Sí' : 'No'}</td>
            <td>${producto.enOferta ? 'Sí' : 'No'}</td>
            <td>
                <button class="btn btn-sm btn-info btn-action" onclick="verDetalles(${index})">
                    Ver
                </button>
                <button class="btn btn-sm btn-danger btn-action" onclick="eliminarProducto(${index})">
                    Eliminar
                </button>
            </td>
        `;
        tbody.appendChild(tr);
    });
}

// Ver detalles del producto
function verDetalles(index) {
    const producto = productos[index];
    const mensaje = `
        Nombre: ${producto.nombre}
        Precio: $${producto.precio.toFixed(2)}
        Categoría: ${producto.categoria}
        Disponibilidad: ${producto.disponibilidad}
        Envío Gratuito: ${producto.envioGratuito ? 'Sí' : 'No'}
        Garantía Extendida: ${producto.garantiaExtendida ? 'Sí' : 'No'}
        En Oferta: ${producto.enOferta ? 'Sí' : 'No'}
        
        Descripción:
        ${producto.descripcion}
    `;
    alert(mensaje);
}

// Eliminar producto
function eliminarProducto(index) {
    if (confirm('¿Está seguro de que desea eliminar este producto?')) {
        productos.splice(index, 1);
        actualizarTabla();
        mostrarMensaje('Producto eliminado exitosamente', 'success');
    }
}

// Limpiar formulario
function limpiarFormulario() {
    productoForm.reset();
}

// Mostrar mensaje
function mostrarMensaje(mensaje, tipo) {
    const alertDiv = document.createElement('div');
    alertDiv.className = `alert alert-${tipo} alert-dismissible fade show`;
    alertDiv.innerHTML = `
        ${mensaje}
        <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
    `;
    document.querySelector('.container').insertBefore(alertDiv, document.querySelector('.table-responsive'));
    
    setTimeout(() => {
        alertDiv.remove();
    }, 3000);
}