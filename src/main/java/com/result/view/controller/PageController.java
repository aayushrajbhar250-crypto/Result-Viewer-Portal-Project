package com.result.view.controller;

import com.result.view.dto.RequestResultForm;
import com.result.view.entity.Mark;
import com.result.view.entity.Student;
import com.result.view.repository.StudentRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicReference;

@Controller
public class PageController {

    private StudentRepository studentRepository;

    public PageController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @RequestMapping("/")
    public String index(){
        return "index";
    }

    @GetMapping("/view-result")
    public String viewResultForm(Model model){
        RequestResultForm requestResultForm = new RequestResultForm ();
        model.addAttribute ("requestResultForm",requestResultForm);
        return "view_result_form";
    }
    @PostMapping("/view-result-action")
    public String viewResult(@Valid
                             @ModelAttribute RequestResultForm requestResultForm, BindingResult bindingResult,
                             Model model){
        if (bindingResult.hasErrors ()){
            return "view_result_form";
        }
        Optional<Student> optionalStudent = studentRepository.findByRollNumberAndDateOfBirth ( requestResultForm.getRollNumber (), requestResultForm.getDateOfBirth () );
        if (optionalStudent.isEmpty ()){
            return "redirect:/view-result?message= Student not found";
        }
        Student student = optionalStudent.get ();
        List<Mark> marks = student.getMarks ();
        model.addAttribute ( "student",student );
        model.addAttribute ( "marks",marks );

        return "view_result";
    }


    @GetMapping("/help")
    public String help(){
        return "help";
    }

}
