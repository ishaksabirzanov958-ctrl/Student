package servise;

import model.student;
import org.springframework.stereotype.Service;
import repository.studentRepository;

import java.util.List;
import java.util.Optional;

@Service
public class studentServise {
    private studentRepository studentRepository;
    public void setStudentRepository(studentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }
    public student createStudent(student student) {
        return studentRepository.save(student);
    }
    public Optional<student> getStudent(Integer id) {
        return studentRepository.findById(id);
    }
    public List<student> getStudents() {
        return  studentRepository.findAll();
    }

    public void deleteStudent(Long id) {
        studentRepository.deleteById(Math.toIntExact(id));
    }

    public void updateStudent(student student, Long id) {
        studentRepository.save(student);
    }
}
