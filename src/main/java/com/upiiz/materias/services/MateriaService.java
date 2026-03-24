package com.upiiz.materias.services;
 import com.upiiz.materias.dto.MateriaDTO;
 import com.upiiz.materias.models.Materia;
 import org.springframework.stereotype.Service;

 import java.util.ArrayList;
 import java.util.List;
 import java.util.Optional;

 @Service
public class MateriaService {
    private List<Materia> listadoMaterias=new ArrayList<Materia>();
    private Long contadorId=3L;
//constructor
    public MateriaService(){
        listadoMaterias.add(new Materia(1L,"Matematicas",7.5f));
        listadoMaterias.add(new Materia(2L,"Quimica",7.2f));

    }
//CRUD - create-read-update-delete
    //read-todas las materias
    public List<Materia> getListadoMaterias() {
        return listadoMaterias;
    }
    //read una materia
    public Optional<Materia> getMateriaPorId(Long id){
        return listadoMaterias.stream().filter(m -> m.getId().equals(id)).findFirst();
    }
    //Create una materia
    public Materia crearMateria(MateriaDTO materiaDTO){
        Materia nuevaMateria = new Materia(contadorId,materiaDTO.getNombre(),materiaDTO.getCreditos());
        listadoMaterias.add(nuevaMateria);
        contadorId++;
        return nuevaMateria;
    }
    //u actializar materia
    public Optional<Materia> modificarMateria(Long id, MateriaDTO materiaDTO){
    Optional<Materia> materiaActualizar=getMateriaPorId(id);
    if(materiaActualizar.isPresent()){
        Materia materiaActual=materiaActualizar.get();
        materiaActual.setNombre(materiaDTO.getNombre());
        materiaActual.setCreditos(materiaDTO.getCreditos());
        return Optional.of(materiaActual);

    }
    return Optional.empty();

    }
    //d eliminar
    public boolean eliminarMateria(Long id){
      return listadoMaterias.removeIf(materia -> materia.getId().equals(id));

    }

}
