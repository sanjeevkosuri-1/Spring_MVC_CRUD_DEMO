package org.example.repository;

import org.example.entity.student;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
@Repository
public class studentRepo {
    private Map<Long, student> studentDb;
    public studentRepo(){
        studentDb=new HashMap<>();
    }
    public student saveStu(student studentReq){
        studentDb.put(studentReq.getId(),studentReq);
        return studentReq;
    }
    public  student getStu(Long Id){
        student studentRes=studentDb.get(Id);
        return studentRes;
    }
    public List<student> getAllStu(){
        List<student> stuList =new ArrayList<>();
        for(student stu: studentDb.values()){
            stuList.add(stu);
        }
        return stuList;
    }
    public String delStu(Long Id){
        if(studentDb.containsKey(Id)){
            studentDb.remove((Id));
            return "Student is succesFully Deleted";
        }
        return "No Data Found";
    }

}

