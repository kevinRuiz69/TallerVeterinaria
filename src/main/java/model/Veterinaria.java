package model;

import java.util.ArrayList;

public class Veterinaria {
    private String ubicacion;
    private String nombre;
    private String nit;
    private ArrayList<Mascota> listaMascotas;
    public Veterinaria(String ubicacion, String nombre, String nit) {
        this.ubicacion = ubicacion;
        this.nombre = nombre;
        this.nit = nit;
        this.listaMascotas = new ArrayList<>();
    }
    public String getUbicacion() {
        return ubicacion;
    }
    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getNit() {
        return nit;
    }
    public void setNit(String nit) {
        this.nit = nit;
    }
    public ArrayList<Mascota> getListaMascotas() {
        return listaMascotas;
    }
    public void setListaMascotas(ArrayList<Mascota> listaMascotas) {
        this.listaMascotas = listaMascotas;
    }

    public void agregarMascota(Mascota mascota){
        boolean bandera=true;
        for (Mascota masco: listaMascotas){
            if(mascota.getCodigo().equals(masco.getCodigo())){
                bandera=false;
                break;
            }
        }

        if (bandera){
            listaMascotas.add(mascota);
        }
    }
    public Mascota mostrarMascota(String codigo){
        Mascota mascotaSeleccionada=null;
        for (Mascota m:listaMascotas){
            if(codigo.equals(m.getCodigo())){
                mascotaSeleccionada=m;
            }
        }
        return mascotaSeleccionada;
    }

    public void actualizarMascota(String codigo,Mascota mascota){

        for (int i = 0; i < listaMascotas.size(); i++) {
            if(codigo.equals(listaMascotas.get(i).getCodigo())){
                listaMascotas.set(i,mascota);
            }
        }

    }

    public void eliminarMascota(String codigo) {

        for (int i = 0; i < listaMascotas.size(); i++) {
            if (codigo.equals(listaMascotas.get(i).getCodigo())) {
                listaMascotas.remove(i);
            }
        }

    }

    @Override
    public String toString() {
        return "Veterinaria{" +
                "ubicacion='" + ubicacion + '\'' +
                ", nombre='" + nombre + '\'' +
                ", nit='" + nit + '\'' +
                ", listaMascotas=" + listaMascotas +
                '}';
    }
}
