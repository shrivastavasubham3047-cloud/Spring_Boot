package in.dynamos.crudSpringBootDemo.Controller;

import in.dynamos.crudSpringBootDemo.Service.StudentService;
import in.dynamos.crudSpringBootDemo.entity.Student;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("api/students")
public class StudentController {
    private StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping("/create")
    public ResponseEntity<Student> createStudent(@RequestBody Student student) { //
        Student createdStudent = studentService.createStudent(student);
        return ResponseEntity.
                status(HttpStatus.CREATED).
                body(createdStudent);
    }@GetMapping("/get")
    public ResponseEntity<Student> getStudent(@RequestParam Long id) {
        Student studentResp = studentService.getStudent(id);
        if (studentResp == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        return ResponseEntity.ok(studentResp);
    }@GetMapping("/getAll")
    public ResponseEntity<List<Student>> getAllStudent(){
        List<Student> studentList = studentService.getAllStudent();
        if(studentList.isEmpty()){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(studentList);
    }@PutMapping("/update")
    public ResponseEntity<Student> updateStudent(@RequestParam Long id,
                                                 @RequestBody Student studentreq) {
        Student studentup = studentService.updateStudent(id, studentreq);
        if (studentup == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        return ResponseEntity.ok(studentup);
    }@DeleteMapping("/delete") // delete one record
    public ResponseEntity<String> deleteStudent(@RequestParam Long id){
        Boolean isStudentreq = studentService.deleteStudent(id);
        if (!isStudentreq){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok("Record deleted");
    }@DeleteMapping("/deleteAll")
    public ResponseEntity<List<Boolean>> deleteAllStudents() {
        List<Boolean> studentList = studentService.deleteAllStudents();
        if (studentList.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(Collections.singletonList(true));
    }@PatchMapping("/delete-soft")
    public ResponseEntity<String> deleteStudentSoftly(@RequestParam Long id){
        Boolean isStudentreq = studentService.deleteStudentSoftly(id);
        if (!isStudentreq){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok("Record deleted");
    }
}
