package org.example.Controller;


import org.example.Service.studentService;
import org.example.entity.student;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/student")
public class studentController {


    private studentService studentService;
    public studentController(studentService studentService){
        this.studentService=studentService;
    }
    @PostMapping("save")
    public ResponseEntity<student> saveStu(@RequestBody student studentReq){
        student studentRES=studentService.saveStu(studentReq);
        return ResponseEntity.status(200).body(studentReq);
    }
    @GetMapping("get/{Id}")
    public  ResponseEntity<student> getStu(@PathVariable Long Id){
        student studentRes=studentService.getStu(Id);
        return ResponseEntity.status(200).body(studentRes);
    }
    @GetMapping("All")
    public ResponseEntity<List<student>>  getAllStu(){
        List<student> List=studentService.getAllStu();
        return  ResponseEntity.status(200).body(List);
    }
    @DeleteMapping("/delet/{Id}")
    public ResponseEntity<String> delStu(Long Id){
        String s=studentService.delStu(Id);
        return ResponseEntity.status(200).body(s);
    }


}
