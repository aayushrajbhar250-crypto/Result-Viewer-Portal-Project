package com.result.view.controller;

import com.result.view.dto.StudentForm;
import com.result.view.entity.Mark;
import com.result.view.entity.Student;
import com.result.view.repository.StudentRepository;
import jakarta.validation.Valid;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private StudentRepository studentRepository;
    private ModelMapper modelMapper;

    public AdminController(ModelMapper modelMapper, StudentRepository studentRepository) {
        this.modelMapper = modelMapper;
        this.studentRepository = studentRepository;
    }

    @GetMapping("/add-result")
    public String addResultForm(Model model){

        StudentForm studentForm = new StudentForm();

        List<String> standardOptions = new ArrayList<>();
        standardOptions.add("Class 10");
        standardOptions.add("Class 12");

        model.addAttribute("studentForm", studentForm);
        model.addAttribute("standardOptions", standardOptions);

        return "admin/add_result";
    }

    @PostMapping("/add-result-action")
    public String processAddResultForm(
            @Valid @ModelAttribute StudentForm studentForm,
            BindingResult bindingResult,
            Model model){

        if(bindingResult.hasErrors()){

            List<String> standardOptions = new ArrayList<>();
            standardOptions.add("Class 10");
            standardOptions.add("Class 12");

            model.addAttribute("standardOptions", standardOptions);

            return "admin/add_result";
        }

        // Convert basic fields
        Student student = modelMapper.map(studentForm, Student.class);

        // Convert MarksForm → Mark manually
        List<Mark> markList = new ArrayList<>();

        if(studentForm.getMarks() != null){

            studentForm.getMarks().forEach(mf -> {

                Mark mark = new Mark();

                mark.setSubjectName(mf.getSubjectName());
                mark.setMarks(mf.getMarks());
                mark.setMaxMarks(mf.getMaxMarks());
                mark.setGrade(mf.getGrade());
                mark.setFeedback(mf.getFeedback());

                mark.setStudent(student);

                markList.add(mark);
            });
        }

        student.setMarks(markList);

        // Random ID
        student.setId(UUID.randomUUID().toString());

        // Save
        studentRepository.save(student);

        return "redirect:/admin/add-result?message=Student added successfully";
    }
}
