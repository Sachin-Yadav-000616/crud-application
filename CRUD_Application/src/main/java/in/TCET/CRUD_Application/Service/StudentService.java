package in.TCET.CRUD_Application.Service;

import in.TCET.CRUD_Application.DTO.RequestStudentDto;
import in.TCET.CRUD_Application.DTO.ResponseStudentDto;
import in.TCET.CRUD_Application.DTO.UpdateRequestStudentDto;
import in.TCET.CRUD_Application.DTO.UpdateResponseStudentDto;
import in.TCET.CRUD_Application.Entity.Student;
import in.TCET.CRUD_Application.ExceptionHandler.DuplicateResourceException;
import in.TCET.CRUD_Application.ExceptionHandler.ResourceNotFoundException;
import in.TCET.CRUD_Application.Mapper.StudentMapper;
import in.TCET.CRUD_Application.Repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository ;
    private final StudentMapper studentMapper ;

    @Autowired
    StudentService (StudentRepository studentRepository , StudentMapper studentMapper) {
        this.studentRepository = studentRepository ;
        this.studentMapper = studentMapper ;
    }


    public ResponseStudentDto createStudent(RequestStudentDto requestStudentDto)
    {

        if (studentRepository.existsByRollNo(requestStudentDto.getRollNo()))
            throw new DuplicateResourceException(
                    "Roll No. " + requestStudentDto.getRollNo() + " Already taken by another student ."
            );

        if (studentRepository.existsByEmail(requestStudentDto.getEmail())){
            throw new DuplicateResourceException(
                    "Email id :- " + requestStudentDto.getEmail() + " already register . Try Different Email"
            );
        }

        Student student = studentMapper.requestStudentMapper(requestStudentDto) ;
        Student saveStudent = studentRepository.save(student) ;
        return studentMapper.responseStudentMapper(saveStudent) ;
    }

    public ResponseStudentDto readStudent(Long id) {
        Student student = studentRepository
                .findByIdAndDeletedIsFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Student with id " + id + " not found"
                )) ;

        return studentMapper.responseStudentMapper(student) ;
    }

    public List<ResponseStudentDto> readStudents() {
        List<Student> studentList = studentRepository.findByDeletedIsFalse();
        List<ResponseStudentDto> responseStudentDtoList = new ArrayList<>() ;
        for (Student student : studentList) {
            responseStudentDtoList.add(studentMapper.responseStudentMapper(student)) ;
        }
        return responseStudentDtoList ;
    }

    public UpdateResponseStudentDto updateStudent(UpdateRequestStudentDto updateRequestStudentDto) {
        Student student = studentRepository
                .findByIdAndDeletedIsFalse(updateRequestStudentDto.getId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Student with id " + updateRequestStudentDto.getId() + " not found ."
                ));

        Student updatedStudent = studentMapper
                .updateRequestStudentMapper(updateRequestStudentDto , student) ;
        Student saveStudent = studentRepository
                .save(updatedStudent);
        return studentMapper.updateResponseStudentMapper(student) ;
    }

    public void softDelete(Long id){
        Student student = studentRepository
                .findByIdAndDeletedIsFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                   "Student With id " + id + " not found ."
                ));

        student.setDeleted(true);
        studentRepository.save(student);
    }

}
