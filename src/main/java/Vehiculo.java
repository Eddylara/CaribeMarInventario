import java.util.Objects;

public class Vehiculo {

    private String placa;
    private TipoVehiculo tipoVehiculo;
    private String color;
    private Integer capacidad;
    private String marca;
    private String modelo;
    private Double cilindrada;

    public Vehiculo(String placa, TipoVehiculo tipoVehiculo, String color, Integer capacidad, String marca, String modelo, Double cilindrada) {
        this.placa = placa;
        this.tipoVehiculo = tipoVehiculo;
        this.color = color;
        this.capacidad = capacidad;
        this.marca = marca;
        this.modelo = modelo;
        this.cilindrada = cilindrada;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public TipoVehiculo getTipoVehiculo() {
        return tipoVehiculo;
    }

    public void setTipoVehiculo(TipoVehiculo tipoVehiculo) {
        this.tipoVehiculo = tipoVehiculo;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public Integer getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(Integer capacidad) {
        this.capacidad = capacidad;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public Double getCilindrada() {
        return cilindrada;
    }

    public void setCilindrada(Double cilindrada) {
        this.cilindrada = cilindrada;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(this.placa);
    }

    @Override
    public boolean equals(Object obj) {
        if(this == obj){
            return true;
        }
        if(!(obj instanceof Vehiculo)){
            return false;
        }
        return this.placa.equals(((Vehiculo) obj).placa);
    }
}
