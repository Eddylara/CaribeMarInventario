import java.util.ArrayList;
import java.util.HashSet;

public class BaseDeDatosVehiculo {
    private HashSet<Vehiculo> listaVehiculos= new HashSet<>();

    public BaseDeDatosVehiculo() {
        this.listaVehiculos.add(new Vehiculo("PRS731", TipoVehiculo.Automovil, "Gris", 4, "Chevrolet", "Spark GT", 1200.0));
        this.listaVehiculos.add(new Vehiculo("HGF846", TipoVehiculo.Automovil, "Rojo", 4, "Kia", "Picanto", 1250.0));
        this.listaVehiculos.add(new Vehiculo("KTR45F", TipoVehiculo.Motocicleta, "Rojo", 2, "TVS", "SPORT 100", 99.0));
        this.listaVehiculos.add(new Vehiculo("MPL82G", TipoVehiculo.Motocicleta, "Negro", 2, "Bajaj", "Pulsar NS 200", 199.5));
        this.listaVehiculos.add(new Vehiculo("JWK63D", TipoVehiculo.Motocicleta, "Blanco", 2, "Suzuki", "GN 125", 124.0));
        this.listaVehiculos.add(new Vehiculo("KLM482", TipoVehiculo.Automovil, "Blanco", 4, "Renault", "Logan", 1600.0));
        this.listaVehiculos.add(new Vehiculo("RSD19H", TipoVehiculo.Motocicleta, "Azul", 2, "Yamaha", "FZ 2.0", 149.0));
        this.listaVehiculos.add(new Vehiculo("TNB295", TipoVehiculo.Automovil, "Negro", 4, "Mazda", "Mazda 3", 2000.0));
        this.listaVehiculos.add(new Vehiculo("BXT27E", TipoVehiculo.Motocicleta, "Verde", 2, "AKT", "TT 200 Rally", 197.0));
        this.listaVehiculos.add(new Vehiculo("WRC163", TipoVehiculo.Automovil, "Azul", 4, "Toyota", "Corolla", 1800.0));
    }

    public ArrayList<Vehiculo> getListaVehiculos(){

        return new ArrayList<Vehiculo>(this.listaVehiculos);
    }

    public void setListaVehiculos(HashSet<Vehiculo> hs){
        this.listaVehiculos = hs;
    }

    public boolean verificarExistencia(Vehiculo vehiculo){
        return this.listaVehiculos.contains(vehiculo);
    }
    public boolean verificarExistencia(String placa){
        return this.listaVehiculos.contains(new Vehiculo(placa, TipoVehiculo.Automovil,"Azul", 2,"marca","modelo", 2.0));
    }

    // AGREGAR, EDITAR Y ELIMINAR
    public void agregarVehiculo(Vehiculo vh){
        this.listaVehiculos.add(vh);
    }

    public void editarVehiculo(Vehiculo vehiculoEditar, Vehiculo vehiculoNuevo){
        this.listaVehiculos.remove(vehiculoEditar);
        this.listaVehiculos.add(vehiculoNuevo);
    }

    public void eliminarVehiculo(Vehiculo vehiculo){
        this.listaVehiculos.remove(vehiculo);
    }

    // FUNCION PARA GENERAR UN REPORTE DE CSV DE LOS VEHICULOS OSEA SOLO IMPRIMIRLAS

}
