public enum TipoVehiculo {
    Motocicleta("Moto"),
    Automovil("Carro"),
    Camioneta("Camion");

    private final String Abreviatura;

    TipoVehiculo(String abre){
        Abreviatura = abre;
    }
    public String getAbreviatura(){
        return this.Abreviatura;
    }
}
