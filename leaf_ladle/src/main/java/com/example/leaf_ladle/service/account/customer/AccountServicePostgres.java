package com.example.leaf_ladle.service.account.customer;


import com.example.leaf_ladle.dto.account.customer.CreateCustomerAccountByGoogleResponseDto;
import com.example.leaf_ladle.dto.account.customer.student.CreateStudentAccountRequestDto;
import com.example.leaf_ladle.dto.account.customer.student.CreateStudentAccountResponseDto;
import com.example.leaf_ladle.entity.account.Role;
import com.example.leaf_ladle.entity.account.customer.CustomerAccount;
import com.example.leaf_ladle.entity.account.customer.CustomerLocation;
import com.example.leaf_ladle.entity.account.customer.StudentLocation;
import com.example.leaf_ladle.repository.account.customer.CustomerAccountRepositoryPostgres;
import com.example.leaf_ladle.service.account.customer.customer_location.CustomerLocationService;
import com.example.leaf_ladle.service.account.customer.student_location.StudentLocationService;
import com.example.leaf_ladle.service.account.customer.role.RoleService;
import com.example.leaf_ladle.service.utils.token.JwtService;
import org.springframework.context.annotation.Primary;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.stereotype.Service;

import javax.management.relation.RoleNotFoundException;
import java.util.Set;

@Service
@Primary
public class AccountServicePostgres implements AccountService{
    private final CustomerAccountRepositoryPostgres accountRepository;
    private final RoleService roleService;
    private final StudentLocationService studentLocationService;
    private final CustomerLocationService customerLocationService;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    public AccountServicePostgres(CustomerAccountRepositoryPostgres accountRepository, RoleService roleService, StudentLocationService studentLocationService, CustomerLocationService customerLocationService, PasswordEncoder passwordEncoder, JwtService jwtService, AuthenticationManager authenticationManager) {
        this.accountRepository = accountRepository;
        this.roleService = roleService;
        this.studentLocationService = studentLocationService;
        this.customerLocationService = customerLocationService;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.authenticationManager = authenticationManager;
    }

    @Override
    public CreateStudentAccountResponseDto createStudentAccount(CreateStudentAccountRequestDto accountRequest) throws RoleNotFoundException {
        CustomerAccount account = createStudentRequestDtoToStudentAccount(accountRequest);
        // student location
        StudentLocation studentLocation = createStudentRequestDtoToStudentLocation(accountRequest);
        // customer location
        CustomerLocation customerLocation = createStudentRequestDtoToCustomerLocation(accountRequest);

        studentLocation.setAccount(account); // we need to find the account to tell user if that account is signup by google
        customerLocation.setAccount(account);

        CustomerAccount accountResponse =  accountRepository.save(account); // if exception is there then the exception handler will catch that and will tackle the exception
        StudentLocation studentLocationResponse = studentLocationService.saveLocation(studentLocation);
        CustomerLocation customerLocationResponse = customerLocationService.saveLocation(customerLocation);

        return studentAccountToCreateStudentResponseDto(accountResponse,studentLocationResponse, customerLocationResponse); //change the user response
    }

    @Override
    public CreateCustomerAccountByGoogleResponseDto createCustomerAccountByGoogle(String provider, OidcUser oidcUser) throws RoleNotFoundException {
        Role roleUser = roleService.getRoleByName("USER");
        Role roleCustomer = roleService.getRoleByName("CUSTOMER");
        String providerSubject = oidcUser.getSubject();
        CustomerAccount customerAccount = CustomerAccount.builder()
                .userName(oidcUser.getName())
                .email(oidcUser.getEmail())
                .provider(provider)
                .providerSubject(providerSubject)
                .build();

        customerAccount.getRoles().addAll(Set.of(roleUser,roleCustomer));
        // customer location should be ask later on
        CustomerAccount accountResponse = accountRepository.save(customerAccount);

      return customerAccountToCreateCustomerAccountResponseDto(accountResponse);
    }

    private CreateCustomerAccountByGoogleResponseDto customerAccountToCreateCustomerAccountResponseDto(CustomerAccount account){
        return CreateCustomerAccountByGoogleResponseDto.builder()
                .createdAt(account.getCreatedAt())
                .userName(account.getUserName())
                .build();
    }

    private CustomerAccount createStudentRequestDtoToStudentAccount(CreateStudentAccountRequestDto accountRequest) throws RoleNotFoundException {
        CustomerAccount account = CustomerAccount.builder()
                .email(accountRequest.getEmail())
                .userName(accountRequest.getUserName())
                .password(passwordEncoder(accountRequest.getPassword()))
                .build();

        Role roleUser = roleService.getRoleByName("USER");
        Role roleCustomer = roleService.getRoleByName("CUSTOMER");
        Role roleStudent = roleService.getRoleByName("STUDENT");
        account.getRoles().addAll(Set.of(roleUser,roleCustomer,roleStudent));

        account.setProvider("LOCAL");

        return account;

    }

    private CreateStudentAccountResponseDto studentAccountToCreateStudentResponseDto(CustomerAccount account, StudentLocation studentLocation, CustomerLocation customerLocation){

        Authentication unauthenticatedRequest =
                UsernamePasswordAuthenticationToken.unauthenticated(
                        account.getEmail(),
                        account.getPassword()
                );
        Authentication authentication =
                authenticationManager.authenticate(
                        unauthenticatedRequest
                );


        String token = generateToken(authentication);
        return CreateStudentAccountResponseDto.builder()
                .createdAt(account.getCreatedAt())
                .userName(account.getUserName())
                .studentLocation(
                        CreateStudentAccountResponseDto.StudentLocation.builder()
                                .collegeName(studentLocation.getCollegeName())
                                .blockName(studentLocation.getBlockName())
                                .floorNumber(studentLocation.getFloorNumber())
                                .roomNumber(studentLocation.getRoomNumber())
                                .hostel(studentLocation.getHostel())
                                .build()
                )
                .location(
                        CreateStudentAccountResponseDto.Location.builder()
                                .country(customerLocation.getCountry())
                                .region(customerLocation.getRegion())
                                .locality(customerLocation.getLocality())
                                .streetAddress(customerLocation.getStreetAddress())
                                .postalCode(customerLocation.getPostalCode())
                                .build()
                )
                .token(token)
                .build();
    }

    private StudentLocation createStudentRequestDtoToStudentLocation(CreateStudentAccountRequestDto accountRequest){
        return accountRequest.getStudentLocation();
    }

    private CustomerLocation createStudentRequestDtoToCustomerLocation(CreateStudentAccountRequestDto accountRequest){
        return accountRequest.getLocation();
    }

    private String generateToken(Authentication authentication){
        return jwtService.generateToken(authentication);
    }

    private String passwordEncoder(String password){
        return passwordEncoder.encode(password);
    }
}
