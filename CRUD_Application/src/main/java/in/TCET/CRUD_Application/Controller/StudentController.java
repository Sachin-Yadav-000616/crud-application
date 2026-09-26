package in.TCET.CRUD_Application.Controller;

import in.TCET.CRUD_Application.DTO.RequestStudentDto;
import in.TCET.CRUD_Application.DTO.ResponseStudentDto;
import in.TCET.CRUD_Application.DTO.UpdateRequestStudentDto;
import in.TCET.CRUD_Application.DTO.UpdateResponseStudentDto;
import in.TCET.CRUD_Application.Service.StudentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/student")
public class StudentController {

    private final StudentService studentService ;

    StudentController (StudentService studentService) {
        this.studentService = studentService ;
    }

    @PostMapping
    public ResponseEntity<ResponseStudentDto> createStudent(@Valid @RequestBody RequestStudentDto requestStudent)
    {
        ResponseStudentDto responseStudentDto = studentService.createStudent(requestStudent) ;
        return ResponseEntity.status(HttpStatus.CREATED).body(responseStudentDto) ;
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseStudentDto> readStudent(@PathVariable Long id) {
        ResponseStudentDto responseStudentDto = studentService.readStudent(id);
        return ResponseEntity.ok().body(responseStudentDto);
    }

    @GetMapping
    public ResponseEntity<List<ResponseStudentDto>> readStudents() {
        List<ResponseStudentDto> responseStudentDtoList = studentService.readStudents();
        return ResponseEntity.ok(responseStudentDtoList) ;
    }

    @PutMapping
    public ResponseEntity<UpdateResponseStudentDto> updateStudent(@Valid @RequestBody UpdateRequestStudentDto updateRequestStudentDto) {
        UpdateResponseStudentDto updateResponseStudentDto = studentService.updateStudent(updateRequestStudentDto) ;
        return ResponseEntity.status(HttpStatus.OK).body(updateResponseStudentDto) ;
    }

    @DeleteMapping("/soft-delete/{id}")
    public ResponseEntity<String> softDelete(@PathVariable Long id){
        studentService.softDelete(id) ;
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build() ;
    }


}
