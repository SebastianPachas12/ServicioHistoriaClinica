
package servicio;

import java.util.List;
import javax.jws.WebService;
import javax.jws.WebMethod;
import javax.jws.WebParam;

@WebService(serviceName = "ServHistoriasClinicas")
public class ServHistoriasClinicas {

    @WebMethod(operationName = "crearHistoria")
    public Object[] crearHistoria() {
        Object[]fil=new Object[3];
        fil[0]=DAOHistorias.getCodigo();
        fil[1]=DAOHistorias.getFecha();
        fil[2]=DAOHistorias.getHora();
        return fil;
    }

    @WebMethod(operationName = "getFecha")
    public Object[] getFecha() {
        Object[]fil = new Object[1];
        fil[0] = DAOHistorias.getFecha();
        return fil;
    }

    @WebMethod(operationName = "getHora")
    public Object[] getHora() {
        Object[]fil = new Object[1];
        fil[0] = DAOHistorias.getHora();
        return fil;
    }

    @WebMethod(operationName = "grabarHistoria")
    public String grabarHistoria(@WebParam(name = "nom") String nom, 
            @WebParam(name = "ape") String ape, @WebParam(name = "dni") String dni, 
            @WebParam(name = "dir") String dir, @WebParam(name = "pro") String pro, 
            @WebParam(name = "edad") String edad, @WebParam(name = "res") String res, 
            @WebParam(name = "nomRes") String nomRes, @WebParam(name = "apeRes") String apeRes, 
            @WebParam(name = "dniRes") String dniRes, @WebParam(name = "telRes") String telRes, 
            @WebParam(name = "enf") String enf, @WebParam(name = "ale") String ale, 
            @WebParam(name = "ope") String ope) {
        
        Object[] codigoGenerado = crearHistoria();
        String cod = (String) codigoGenerado[0];
        Object[] fechaGenerado = getFecha();
        String fec = (String) fechaGenerado[0];
        Object[] horaGenerado = getHora();
        String hor = (String) horaGenerado[0];
        
        Historia hist = new Historia(cod,nom,ape,dni,dir,pro,edad,fec,hor,res,nomRes,apeRes,dniRes,telRes,enf,ale,ope);
        String msg = DAOHistorias.grabarHistoria(hist);
        return msg;
    }

    @WebMethod(operationName = "ListarHistoria")
    public List<Historia> ListarHistoria() {
        return DAOHistorias.ListarHistoria();
    }

    @WebMethod(operationName = "buscarHistoria")
    public List<Historia> buscarHistoria(@WebParam(name = "dni") String dni) {
        return DAOHistorias.buscarHistoria(dni);
    }

    @WebMethod(operationName = "obtenerDni")
    public String[] obtenerDni(@WebParam(name = "nom") String nom) {
        return DAOHistorias.obtenerDni(nom);
    }

    @WebMethod(operationName = "datosHistoriaAtm")
    public String[] datosHistoriaAtm(@WebParam(name = "dni") String dni) {
        return DAOHistorias.datosHistoriaAtm(dni);
    }

    @WebMethod(operationName = "datosHistoriaCita")
    public String[] datosHistoriaCita(@WebParam(name = "dni") String dni) {
        return DAOHistorias.datosHistoriaCita(dni);
    }
    
    @WebMethod(operationName = "datosHistoriaDetHis")
    public String[] datosHistoriaDetHis(@WebParam(name = "cod") String cod) {
        return DAOHistorias.datosHistoriaDetHis(cod);
    }
}
