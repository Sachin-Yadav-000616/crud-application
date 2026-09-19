package in.TCET.CRUD_Application.Mapper;

import in.TCET.CRUD_Application.DTO.RequestStudentDto;
import in.TCET.CRUD_Application.DTO.ResponseStudentDto;
import in.TCET.CRUD_Application.DTO.UpdateRequestStudentDto;
import in.TCET.CRUD_Application.DTO.UpdateResponseStudentDto;
import in.TCET.CRUD_Application.Entity.Student;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class StudentMapper {

    public Student requestStudentMapper(RequestStudentDto requestStudentDto) {
        Student student = new Student() ;
        student.setRollNo(requestStudentDto.getRollNo());
        student.setName(requestStudentDto.getName());
        student.setEmail(requestStudentDto.getEmail());
        student.setAge(requestStudentDto.getAge());
        student.setStandard(requestStudentDto.getStandard());
        student.setDivision(requestStudentDto.getDivision());
        student.setSubject(requestStudentDto.getSubject());
        student.setDeleted(false);
        student.setCreatedAt(LocalDateTime.now());
        student.setUpdatedAt(LocalDateTime.now());
        return student ;
    }

    public ResponseStudentDto responseStudentMapper(Student student) {
        ResponseStudentDto responseStudentDto = new ResponseStudentDto() ;
        responseStudentDto.setId(student.getId());
        responseStudentDto.setRollNo(student.getRollNo());
        responseStudentDto.setName(student.getName());
        responseStudentDto.setEmail(student.getEmail());
        responseStudentDto.setAge(student.getAge());
        responseStudentDto.setStandard(student.getStandard());
        responseStudentDto.setDivision(student.getDivision());
        responseStudentDto.setSubject(student.getSubject());
        responseStudentDto.setCreatedAt(student.getCreatedAt());
        return responseStudentDto ;
    }

    public Student updateRequestStudentMapper(UpdateRequestStudentDto updateRequestStudentDto , Student student)
    {
        student.setRollNo(updateRequestStudentDto.getRollNo());
        student.setName(updateRequestStudentDto.getName());
        student.setEmail(updateRequestStudentDto.getEmail());
        student.setAge(updateRequestStudentDto.getAge());
        student.setStandard(updateRequestStudentDto.getStandard());
        student.setDivision(updateRequestStudentDto.getDivision());
        student.setSubject(updateRequestStudentDto.getSubject());
        student.setUpdatedAt(LocalDateTime.now());
        return student ;
    }

    public UpdateResponseStudentDto updateResponseStudentMapper(Student student) {
        UpdateResponseStudentDto updateResponseStudentDto = new UpdateResponseStudentDto() ;
        updateResponseStudentDto.setId(student.getId());
        updateResponseStudentDto.setRollNo(student.getRollNo());
        updateResponseStudentDto.setName(student.getName());
        updateResponseStudentDto.setEmail(student.getEmail());
        updateResponseStudentDto.setAge(student.getAge());
        updateResponseStudentDto.setStandard(student.getStandard());
        updateResponseStudentDto.setDivision(student.getDivision());
        updateResponseStudentDto.setSubject(student.getSubject());
        updateResponseStudentDto.setUpdatedAt(student.getUpdatedAt());
        return updateResponseStudentDto ;
    }
}
