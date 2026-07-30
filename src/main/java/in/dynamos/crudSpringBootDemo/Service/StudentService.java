package in.dynamos.crudSpringBootDemo.Service;

import in.dynamos.crudSpringBootDemo.Repository.StudentRepository;
import in.dynamos.crudSpringBootDemo.entity.Student;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;


@Service// service contains component so that spring to create bean and handle of this class service.
public class StudentService {
    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student createStudent(Student studentreq){
        studentreq.setDeleted(false);
        Student studentSave = studentRepository.save(studentreq);
        return studentSave;
    }
    public Student getStudent(Long id){
        Optional<Student> studentresp = studentRepository.findByIdAndDeletedIsFalse(id);
        if(studentresp.isPresent()){
            return studentresp.get();
        }
        return null;
    }
    public List<Student> getAllStudent(){
        List<Student> studentList = studentRepository.findByDeletedFalse();
        return studentList;
    }public Student updateStudent(Long id,Student studentreq){
        Optional<Student> existingStudent = studentRepository.findByIdAndDeletedIsFalse(id);
        if(existingStudent.isEmpty()){
            return null;
        }
        Student studentToSave = existingStudent.get();

        studentToSave.setName(studentreq.getName());
        studentToSave.setAge(studentreq.getAge());
        studentToSave.setAddress(studentreq.getAddress());
        studentToSave.setSubject(studentreq.getSubject());
        studentToSave.setEnRollNo(studentreq.getEnRollNo());
        studentToSave.setMobNo(studentreq.getMobNo());
        studentToSave.setEmail(studentreq.getEmail());

        studentToSave.setDeleted(false);
        return studentRepository.save(studentToSave);
    }
    public Boolean deleteStudent(Long id){
      Boolean deleteRecord = studentRepository.existsById(id);
        if(!deleteRecord){
            return false;
        }
       studentRepository.deleteById(id);
       return true;
    }
    public List<Boolean> deleteAllStudents(){
       List<Student> StudentList = studentRepository.findAll();
       if(StudentList.isEmpty()){
           return Collections.singletonList(false);
       }
       studentRepository.deleteAll();
       return Collections.singletonList(true);
    }public Boolean deleteStudentSoftly(Long id){
      Optional<Student> existingStudent = studentRepository.findByIdAndDeletedIsFalse(id);

      if(existingStudent.isEmpty()){
          return false;
      }
      Student studentToSave = existingStudent.get();
      studentToSave.setDeleted(true);
      studentRepository.save(studentToSave);
      return true;
    }
}
