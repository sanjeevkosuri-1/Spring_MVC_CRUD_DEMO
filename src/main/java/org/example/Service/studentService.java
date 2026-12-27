package org.example.Service;

import org.example.entity.student;
import org.example.repository.studentRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class studentService {

    private studentRepo studentRepo;
    public studentService(studentRepo studentRepo){
        this.studentRepo=studentRepo;
    }
    public student saveStu(student studentReq){
        student studentRes=studentRepo.saveStu(studentReq);
        return studentRes;
    }
    public student getStu(Long Id){
        student studentRes=studentRepo.getStu(Id);
        return studentRes;
    }
    public List<student> getAllStu(){
        List<student> stulist=studentRepo.getAllStu();
        return  stulist;

    }
    public String delStu(Long Id){
        String Res=studentRepo.delStu(Id);
        return Res;

    }
}
