package servicio;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class DAOHistorias {

    public static String getCodigo() {
        return Acceso.getNum("select * from Historia");
    }

    public static String getFecha() {
        Date dat = new Date();
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        return sdf.format(dat);
    }

    public static String getHora() {
        Date dat = new Date();
        SimpleDateFormat sdf = new SimpleDateFormat("hh:mm");
        return sdf.format(dat);
    }

    public static String grabarHistoria(Historia h) {
        String sql = "insert into Historia values ('" + h.getCod() + "','" + h.getNom() + "','" + h.getApe() + "','" + h.getDni() + "','" + h.getDir() + "','" + h.getPro() + "','" + h.getEdad() + "','" + h.getFec() + "','" + h.getHor() + "','" + h.getRes() + "','" + h.getNomRes() + "','" + h.getApeRes() + "','" + h.getDniRes() + "','" + h.getTelRes() + "','" + h.getEnf() + "','" + h.getAle() + "','" + h.getOpe() + "')";
        String msg = Acceso.ejecutar(sql);
        if (msg == null) {
            msg = "Historia Clinica grabada con exito";
        }
        return msg;
    }

    public static List<Historia> ListarHistoria() {
        String sql = "select * from Historia";
        List table = Acceso.listar(sql);
        List lista = new ArrayList();

        for (int i = 0; i < table.size(); i++) {
            Object[] f = (Object[]) table.get(i);
            Historia h = new Historia();
            h.setCod(f[0].toString());
            h.setNom(f[1].toString());
            h.setApe(f[2].toString());
            h.setDni(f[3].toString());
            h.setDir(f[4].toString());
            h.setPro(f[5].toString());
            h.setEdad(f[6].toString());
            h.setFec(f[7].toString());
            h.setHor(f[8].toString());
            h.setRes(f[9].toString());
            h.setNomRes(f[10].toString());
            h.setApeRes(f[11].toString());
            h.setDniRes(f[12].toString());
            h.setTelRes(f[13].toString());
            h.setEnf(f[14].toString());
            h.setAle(f[15].toString());
            h.setOpe(f[16].toString());
            lista.add(h);
        }
        return lista;
    }
    
    public static List<Historia> buscarHistoria(String dni){
        String sql = "select * from Historia where dni like '%"+dni+"%'";
        List datos = Acceso.listar(sql);
        List lis = new ArrayList();
        
        for (int i = 0; i < datos.size(); i++) {
            Object[] f = (Object[])datos.get(i);
            Historia h = new Historia();
            h.setCod(f[0].toString());
            h.setNom(f[1].toString());
            h.setApe(f[2].toString());
            h.setDni(f[3].toString());
            h.setDir(f[4].toString());
            h.setPro(f[5].toString());
            h.setEdad(f[6].toString());
            h.setFec(f[7].toString());
            h.setHor(f[8].toString());
            h.setRes(f[9].toString());
            h.setNomRes(f[10].toString());
            h.setApeRes(f[11].toString());
            h.setDniRes(f[12].toString());
            h.setTelRes(f[13].toString());
            h.setEnf(f[14].toString());
            h.setAle(f[15].toString());
            h.setOpe(f[16].toString());
            lis.add(h);
        }
        return lis;
    }
    
    public static String[] obtenerDni(String nom){
        String sql = "select dni from Historia where nom = '"+nom+"' ";
        Object[] f = Acceso.buscar(sql);
        if(f!=null){
            String [] his = {f[0].toString()};
            return his;
        }
        return null;
    }
    
    public static String[] datosHistoriaAtm(String dni){
        String sql = "select cod,nom,dni,dir,enf,ale,ope from Historia where dni = '"+dni+"' ";
        Object[] f = Acceso.buscar(sql);
        if(f!=null){
            String[] his = {f[0].toString(),f[1].toString(),f[2].toString(),f[3].toString(),f[4].toString(),f[5].toString(),f[6].toString()};
            return his;
        }
        return null;
    }
    
    public static String[] datosHistoriaCita(String dni){
        String sql = "select nom,dir from Historia where dni = ? ";
        try (Connection cn = Acceso.getConexion(); PreparedStatement ps = cn.prepareStatement(sql)){
            ps.setString(1, dni);
            try (ResultSet rs = ps.executeQuery()) {
                if(rs.next()){
                    String[] datos = new String[2];
                    datos[0]=rs.getString("nom");
                    datos[1]=rs.getString("dir");
                    return datos;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return null;
    }
    
    public static String[] datosHistoriaDetHis(String cod){
        String sql = "select nom,dni,dir,pro,edad,enf,ale,ope from Historia where cod = '"+cod+"' ";
        Object[] f = Acceso.buscar(sql);
        if(f!=null){
            String[] his = {f[0].toString(),f[1].toString(),f[2].toString(),f[3].toString(),f[4].toString(),f[5].toString(),f[6].toString(),f[7].toString()};
            return his;
        }
        return null;
    }
}
