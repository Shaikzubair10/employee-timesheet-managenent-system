package com.zubair.employeetimesheet.service;

import java.util.Optional;
import com.zubair.employeetimesheet.entity.EmployeeRequest;
import com.zubair.employeetimesheet.repository.EmployeeRequestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

//import com.zubair.employeetimesheet.dto.ForgotPasswordRequest;
import com.zubair.employeetimesheet.dto.LoginRequest;
import com.zubair.employeetimesheet.dto.LoginResponse;
import com.zubair.employeetimesheet.dto.ResetPasswordRequest;
import com.zubair.employeetimesheet.dto.SignupRequest;
import com.zubair.employeetimesheet.dto.VerifyOtpRequest;
//import com.zubair.employeetimesheet.entity.Department;
import com.zubair.employeetimesheet.entity.Employee;
import com.zubair.employeetimesheet.entity.Otp;
//import com.zubair.employeetimesheet.entity.Role;
import com.zubair.employeetimesheet.exception.ResourceNotFoundException;
import com.zubair.employeetimesheet.repository.DepartmentRepository;
import com.zubair.employeetimesheet.repository.EmployeeRepository;
import com.zubair.employeetimesheet.repository.OtpRepository;
import com.zubair.employeetimesheet.repository.RoleRepository;
import com.zubair.employeetimesheet.security.JwtUtil;

@Service
public class AuthService {

    @Autowired
    private EmployeeRepository employeeRepository;
    
    @Autowired
    private EmployeeRequestRepository employeeRequestRepository;

    @Autowired
    private OtpRepository otpRepository;

    @Autowired
    private EmailService emailService;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

 // SIGNUP
    public String signup(SignupRequest request) {

        if (employeeRepository.findByEmail(
                request.getEmail()).isPresent()) {

            throw new RuntimeException(
                    "Email Already Registered");
        }

        if (employeeRequestRepository
                .findByEmail(request.getEmail())
                .isPresent()) {

            throw new RuntimeException(
                    "Registration Request Already Submitted");
        }

        EmployeeRequest employeeRequest =
                new EmployeeRequest();

        employeeRequest.setEmployeeName(
                request.getEmployeeName());

        employeeRequest.setEmail(
                request.getEmail());

        employeeRequest.setPassword(
                passwordEncoder.encode(
                        request.getPassword()));

        employeeRequest.setPhoneNumber(
                request.getPhoneNumber());

        employeeRequest.setDesignation(
                request.getDesignation());

        employeeRequest.setDepartmentId(
                request.getDepartmentId());

        employeeRequest.setRoleId(
                request.getRoleId());

        employeeRequest.setStatus("PENDING");

        employeeRequestRepository.save(
                employeeRequest);

        return "Registration Request Submitted Successfully";
    }

    // LOGIN
    public LoginResponse login(
            LoginRequest request) {

        Optional<Employee> optionalEmployee =
                employeeRepository.findByEmail(
                        request.getEmail());

        if (optionalEmployee.isEmpty()) {

            throw new RuntimeException(
                    "Invalid Email");
        }

        Employee employee =
                optionalEmployee.get();

        if ("PENDING".equals(
                employee.getStatus())) {

            throw new RuntimeException(
                    "Account Pending Approval");
        }

        if ("REJECTED".equals(
                employee.getStatus())) {

            throw new RuntimeException(
                    "Account Rejected By Manager");
        }

        boolean matched =
                passwordEncoder.matches(
                        request.getPassword(),
                        employee.getPassword());

        if (!matched) {

            throw new RuntimeException(
                    "Invalid Password");
        }

        String token =
                jwtUtil.generateToken(
                        employee.getEmail(),
                        employee.getRole()
                                .getRoleName());

        return new LoginResponse(
                token,
                employee.getRole()
                        .getRoleName(),
                employee.getEmployeeName(),
                employee.getEmployeeId());
    }

    // SEND OTP
    public String sendOtp(String email) {

        Optional<Employee> employee =
                employeeRepository
                        .findByEmail(email);

        if (employee.isEmpty()) {

            throw new RuntimeException(
                    "Email Not Registered");
        }

        String otp =
                emailService.generateOtp();

        Otp otpEntity =
                otpRepository
                        .findByEmail(email)
                        .orElse(new Otp());

        otpEntity.setEmail(email);
        otpEntity.setOtpCode(otp);

        otpRepository.save(otpEntity);

        emailService.sendOtpEmail(
                email,
                otp);

        return "OTP Sent Successfully";
    }

    // VERIFY OTP
    public String verifyOtp(
            VerifyOtpRequest request) {

        Otp otpEntity =
                otpRepository
                        .findByEmail(
                                request.getEmail())
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "OTP Not Found"));

        if (!otpEntity.getOtpCode()
                .equals(request.getOtp())) {

            throw new RuntimeException(
                    "Invalid OTP");
        }

        otpRepository.delete(otpEntity);

        return "OTP Verified Successfully";
    }

    // RESET PASSWORD
    public String resetPassword(
            ResetPasswordRequest request) {

        Employee employee =
                employeeRepository
                        .findByEmail(
                                request.getEmail())
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Employee Not Found"));

        employee.setPassword(
                passwordEncoder.encode(
                        request.getNewPassword()));

        employeeRepository.save(employee);

        return "Password Reset Successfully";
    }
}