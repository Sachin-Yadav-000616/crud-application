package in.TCET.CRUD_Application.DTO;

import jakarta.validation.constraints.*;

public class UpdateRequestStudentDto {
    @NotNull(message = "Id should not be blank")
    @Positive(message = "Id should be greater then 0")
    private Long id ;

    @NotNull(message = "Roll no should not be null")
    @Positive(message = "Roll no should be greater than 0")
    private Integer rollNo;

    @NotBlank(message = "Name should not be blank")
    @Size(max = 50, message = "Name cannot exceed 50 characters")
    private String name;

    @NotBlank(message = "Email should not be blank")
    @Email(message = "Email should be valid.")
    private String email;

    @NotNull(message = "Age should not be null")
    @Positive(message = "Age should be a positive number")
    @Max(value = 100, message = "Age should be less than 100")
    private Integer age;

    @NotBlank(message = "Standard should not be blank.")
    private String standard;

    @NotNull(message = "Division should not be null")
    @Pattern(regexp = "[A-Za-z]", message = "Division must be a single letter like A, B, or C")
    private String division;

    @NotBlank(message = "Subject should not be blank.")
    private String subject;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getRollNo() {
        return rollNo;
    }

    public void setRollNo(Integer rollNo) {
        this.rollNo = rollNo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getStandard() {
        return standard;
    }

    public void setStandard(String standard) {
        this.standard = standard;
    }

    public String getDivision() {
        return division;
    }

    public void setDivision(String division) {
        this.division = division;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }
}
