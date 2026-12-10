import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Objects;

public class TableModelVehiculos extends AbstractTableModel {

    private ArrayList<Vehiculo> lista;
    public TableModelVehiculos(ArrayList<Vehiculo>vehiculos) {
        lista = vehiculos;
    }
// Placa , TipoVeh, Color , Capacidad , Marca, Modelo, Cilindrada
    @Override
    public int getRowCount() {
        return lista.size();
    }

    @Override
    public int getColumnCount() {
        return 7;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Object retorno;

        switch (columnIndex){
            case 0:
                retorno = this.lista.get(rowIndex).getPlaca();
                break;
            case 1:
                retorno = this.lista.get(rowIndex).getTipoVehiculo().toString();
                break;
            case 2:
                retorno = this.lista.get(rowIndex).getColor();
                break;
            case 3:
                retorno = this.lista.get(rowIndex).getCapacidad();
                break;
            case 4:
                retorno = this.lista.get(rowIndex).getMarca();
                break;
            case 5:
                retorno = this.lista.get(rowIndex).getModelo();
                break;
            case 6:
                retorno = this.lista.get(rowIndex).getCilindrada();
                break;
            default:
                retorno = "nada";
        }

        return retorno;
    }

    @Override
    public String getColumnName(int column) {
        return switch (column){
        case 0 -> "Placa";
        case 1 -> "Tipo Vehiculo";
        case 2 -> "Color";
        case 3 -> "Capacidad [kg/prs]s";
        case 4 -> "Marca";
        case 5 -> "Modelo";
        case 6 -> "Cilindrada [cc]";
            default -> "";
        };

    }

    @Override
    public Class<?> getColumnClass(int columnIndex) {
        return switch (columnIndex){
            case 0 -> String.class;
            case 1 -> String.class;
            case 2 -> String.class;
            case 3 -> Double.class;
            case 4 -> String.class;
            case 5 -> String.class;
            case 6 -> Double.class;
            default -> Object.class;
        };    }

    public void actualizarTabla(){
        fireTableDataChanged();
    }

    public ArrayList<Vehiculo> getLista() {
        return lista;
    }

    public void setLista(ArrayList<Vehiculo> lista) {
        this.lista = lista;
    }
}
