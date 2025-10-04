package lacomermexico.models.setdata;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.cucumber.datatable.DataTable;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class laComerMexicoLoombokData {
    private String correo;
    private String clave;

    private String departamento;

    private String clase;
    private String articulo;

    public String getDepartamento() {
        return departamento;
    }

    public String getClase() {
        return clase;
    }

    public String getArticulo() {
        return articulo;
    }

    public String getCorreo() {
        return correo;
    }
    public String getClave() {
        return clave;
    }

    public static List<laComerMexicoLoombokData> setData(DataTable dataTable) {
        List<laComerMexicoLoombokData> dates = new ArrayList<>();
        List<Map<String, String>> mapInfo = dataTable.asMaps();
        for (Map<String, String> map : mapInfo) {
            dates.add(new ObjectMapper().convertValue(map, laComerMexicoLoombokData.class));
        }
        return dates;
    }
}
