package lisytado_de_producto;

public class Producto {
    private String nombre;
    private double precio;
    private String categoria;
    private String disponibilidad;
    private boolean envioGratuito;
    private boolean garantiaExtendida;
    private boolean enOferta;
    private String descripcion;

    public Producto(String nombre, double precio, String categoria, String disponibilidad, 
                   boolean envioGratuito, boolean garantiaExtendida, boolean enOferta, 
                   String descripcion) {
        this.nombre = nombre;
        this.precio = precio;
        this.categoria = categoria;
        this.disponibilidad = disponibilidad;
        this.envioGratuito = envioGratuito;
        this.garantiaExtendida = garantiaExtendida;
        this.enOferta = enOferta;
        this.descripcion = descripcion;
    }

    // Getters y setters
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public String getDisponibilidad() { return disponibilidad; }
    public void setDisponibilidad(String disponibilidad) { this.disponibilidad = disponibilidad; }

    public boolean isEnvioGratuito() { return envioGratuito; }
    public void setEnvioGratuito(boolean envioGratuito) { this.envioGratuito = envioGratuito; }

    public boolean isGarantiaExtendida() { return garantiaExtendida; }
    public void setGarantiaExtendida(boolean garantiaExtendida) { this.garantiaExtendida = garantiaExtendida; }

    public boolean isEnOferta() { return enOferta; }
    public void setEnOferta(boolean enOferta) { this.enOferta = enOferta; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
}