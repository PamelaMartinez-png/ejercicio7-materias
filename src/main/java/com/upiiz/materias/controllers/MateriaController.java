package com.upiiz.materias.controllers;
import com.upiiz.materias.dto.MateriaDTO;
import com.upiiz.materias.models.Materia;
import com.upiiz.materias.services.MateriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
@RequestMapping("/materias")
public class MateriaController {

    @Autowired
    private MateriaService materiaService;

    //listar materias
    @GetMapping
    public String listarMaterias(Model model){
    model.addAttribute("materias",materiaService.getListadoMaterias());
    return "listado";
    }

    //mostrar nueva
    @GetMapping("/nueva")
    public String mostrarFormulario(Model model){
      model.addAttribute("materia",new MateriaDTO());
      return "formulario-crear";
    }

    //mostrar actualizar
    @GetMapping("/actualizar/{id}")
    public String mostrarFormularioActualizar(@PathVariable Long id,Model model){
       Optional<Materia> materia = materiaService.getMateriaPorId(id);
       if(materia.isPresent()){
         model.addAttribute("materia",materia.get());
         return "formulario-actualizar";
        }
       return "listado";
    }
    @PostMapping("/actualizar")
    public String ActualizarMateria(@ModelAttribute Materia materia){
        MateriaDTO materiaDTO=new MateriaDTO(materia.getNombre(),materia.getCreditos());
        materiaService .modificarMateria(materia.getId(),materiaDTO);
        return "redirect:/materias";
    }



    //guardar materia por el metodo post
    @PostMapping
    public String guardarMateria(@ModelAttribute MateriaDTO materiaDTO){
        materiaService.crearMateria(materiaDTO);
        return "redirect:/materias";
    }

    //eliminar
    /*@GetMapping("/eliminar/{id}")
    public String eliminarMateria(@PathVariable Long id){
        materiaService.eliminarMateria(id);
        return "redirect:/materias";
    }*/

    //Mostrar la pantalla de confirmación (GET)
    @GetMapping("/eliminar/confirmar/{id}")
    public String mostrarConfirmacionEliminar(@PathVariable Long id, Model model) {
        Optional<Materia> materia = materiaService.getMateriaPorId(id);
        if (materia.isPresent()) {
            model.addAttribute("materia", materia.get());
            return "formulario-eliminar";
        }
        return "redirect:/materias";
    }

    //eliminación real (POST)
    @PostMapping("/eliminar/{id}")
    public String eliminarMateria(@PathVariable Long id) {
        materiaService.eliminarMateria(id);
        return "redirect:/materias";
    }

}
