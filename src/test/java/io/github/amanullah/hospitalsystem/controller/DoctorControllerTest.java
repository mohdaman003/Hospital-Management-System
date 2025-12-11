//import io.github.amanullah.hospitalsystem.controller.DoctorController;
//import io.github.amanullah.hospitalsystem.entity.Doctor;
//import io.github.amanullah.hospitalsystem.service.PatientService
//
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.MockitoAnnotations;
//
//import java.util.Collections;
//import java.util.List;
//
//import static org.assertj.core.api.Assertions.assertThat;
//import static org.mockito.Mockito.when;
//
//class DoctorControllerTest {
//
//    @Mock
//    private DoctorService doctorService;
//
//    @InjectMocks
//    private DoctorController doctorController;
//
//    @BeforeEach
//    void setUp() {
//        MockitoAnnotations.openMocks(this);
//    }
//
//    @Test
//    void testGetAllDoctors() {
//        Doctor doc = new Doctor();
//        doc.setId(1L);
//        doc.setName("Aman");
//
//        when(doctorService.getAllDoctors()).thenReturn(Collections.singletonList(doc));
//
//        List<Doctor> result = doctorController.getAllDoctors();
//
//        assertThat(result).hasSize(1);
//        assertThat(result.get(0).getName()).isEqualTo("Aman");
//    }
//}
