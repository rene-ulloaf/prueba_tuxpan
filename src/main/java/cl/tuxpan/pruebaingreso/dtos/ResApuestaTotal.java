package cl.tuxpan.pruebaingreso.dtos;

public class ResApuestaTotal {
    private String usuario;
    private Double total;

    public ResApuestaTotal(String usuario, Double total) {
        this.usuario = usuario;
        this.total = total;
    }

    public String getUsuario() { return usuario; }
    public void setUsuario(String usuario) { this.usuario = usuario; }

    public Double getTotal() { return total; }
    public void setTotal(Double total) { this.total = total; }
}