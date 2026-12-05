package com.Security1.practise1;


import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class StudentController {

    private List<Student> studensts = new ArrayList<>(
            List.of(new Student(1,"Gourav",77),
                    (new Student(2,"Monks",69)))
    );


    @GetMapping("/students")
    public List<Student> getStudents(){
return studensts;
    }
@GetMapping("/csrf-token")
    public CsrfToken getCsrfToken(HttpServletRequest req){
return   (CsrfToken) req.getAttribute("_csrf");
    }

    @PostMapping("/students")
    public Student addStudent(@RequestBody Student s){
studensts.add(s);
return s;
    }

}
