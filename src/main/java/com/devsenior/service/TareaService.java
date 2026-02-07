package com.devsenior.service;

import java.util.ArrayList;
import java.util.List;

import com.devsenior.model.Tarea;

public class TareaService {

    private List<Tarea> tareas;

    public TareaService(){
        tareas = new ArrayList<>();
    }

    public void agregarTarea(int id, String descripcion){
        tareas.add(new Tarea(id, descripcion));
    }

    public List<Tarea> listarTarea(){
        return tareas;
    }

    public void completarTarea(int id){
        for (Tarea tarea : tareas) {
            if (tarea.getId() == id) {
                tarea.setCompletada(true);
                break;
            }            
        }
    }

    public void eliminarTarea(int id){
        tareas.removeIf(t -> t.getId() == id);
    }

}
