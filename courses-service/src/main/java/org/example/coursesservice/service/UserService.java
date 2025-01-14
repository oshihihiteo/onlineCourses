package org.example.coursesservice.service;

import lombok.RequiredArgsConstructor;
import org.example.coursesservice.DTO.TeacherDTO;
import org.example.coursesservice.DTO.UserProfileDTO;
import org.example.coursesservice.DTO.UserDataDTO;
import org.example.coursesservice.entity.Address;
import org.example.coursesservice.entity.Role;
import org.example.coursesservice.entity.PassportData;
import org.example.coursesservice.entity.User;
import org.example.coursesservice.repository.AddressRepository;
import org.example.coursesservice.repository.PassportDataRepository;
import org.example.coursesservice.repository.RoleRepository;
import org.example.coursesservice.repository.UserRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserService implements UserDetailsService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final AddressRepository addressRepository;
    private final PassportDataRepository passportDataRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    @Override
    public UserDetails loadUserByUsername(String login) throws UsernameNotFoundException {
        User user = userRepository.findByLogin(login)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        return new org.springframework.security.core.userdetails.User(
                user.getLogin(),
                user.getPassword(),
                List.of(new SimpleGrantedAuthority("ROLE_" + user.getRole().getName()))
        );
    }

    public User registerUser(UserDataDTO dto) {
        if (userRepository.findByLogin(dto.getLogin()).isPresent()) {
            throw new RuntimeException("Login already exists");
        }
        if (userRepository.findByEmail(dto.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }
        Role role = roleRepository.findByName("STUDENT")
                .orElseThrow(() -> new RuntimeException("Role STUDENT not found"));

        Address address = new Address();
        address.setRegion(dto.getRegion());
        address.setCity(dto.getCity());
        address.setStreet(dto.getStreet());
        address.setHouseNumber(dto.getHouseNumber());
        address.setLittera(dto.getLittera());
        address = addressRepository.save(address);

        PassportData passportData = new PassportData();
        passportData.setPassportSeries(dto.getPassportSeries());
        passportData.setPassportNumber(dto.getPassportNumber());
        passportData.setIssuedBy(dto.getIssuedBy());
        passportData.setIssuedDate(dto.getIssuedDate());
        passportData = passportDataRepository.save(passportData);

        User user = new User();
        user.setName(dto.getName());
        user.setPatronymic(dto.getPatronymic());
        user.setSurname(dto.getSurname());
        user.setLogin(dto.getLogin());
        user.setEmail(dto.getEmail());
        user.setPassword(passwordEncoder.encode(dto.getPassword())); // Хэшируем пароль
        user.setPhoto(null);
        user.setPhoneNumber(dto.getPhoneNumber());
        user.setRole(role); // Привязываем роль STUDENT
        user.setAddress(address); // Привязываем адрес
        user.setPassportData(passportData); // Привязываем паспортные данные

        return userRepository.save(user);
    }

    public Optional<User> findByLogin(String login) {
        return userRepository.findByLogin(login);
    }

    public UserProfileDTO getUserProfile(User user) {
        Address address = user.getAddress();
        PassportData passportData = user.getPassportData();

        return new UserProfileDTO(
                user.getName(),
                user.getPatronymic(),
                user.getSurname(),
                user.getLogin(),
                user.getEmail(),
                user.getPhoto(),
                user.getPhoneNumber(),
                passportData.getPassportSeries(),
                passportData.getPassportNumber(),
                passportData.getIssuedBy(),
                passportData.getIssuedDate(),
                address.getRegion(),
                address.getCity(),
                address.getStreet(),
                address.getHouseNumber(),
                address.getLittera()
        );
    }

    public List<TeacherDTO> findAllTeachers(){
        List<Object[]> results = this.userRepository.findAllTeachers();
        return results.stream().map(row -> new TeacherDTO(
                ((Number) row[0]).longValue(),  // course_id
                (String) row[1] + " " + row[2] + " " + row[3]
        )).collect(Collectors.toList());
    }

    public void editUser(String login, UserDataDTO dto){
        User user = userRepository.findByLogin(login)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

            Address address = addressRepository.findById(user.getAddress().getId()).get();
                address.setRegion(dto.getRegion());
                address.setCity(dto.getCity());
                address.setStreet(dto.getStreet());
                address.setHouseNumber(dto.getHouseNumber());
                address.setLittera(dto.getLittera());
                this.addressRepository.save(address);

        Optional<PassportData> passportData = this.passportDataRepository.findById(user.getPassportData().getId()).
                map(passportData1 -> {
                    passportData1.setPassportNumber(dto.getPassportNumber());
                    passportData1.setPassportSeries(dto.getPassportSeries());
                    passportData1.setIssuedBy(dto.getIssuedBy());
                    passportData1.setIssuedDate(dto.getIssuedDate());
                passportDataRepository.save(passportData1);
                return passportData1;});

        user.setName(dto.getName());
        user.setPatronymic(dto.getPatronymic());
        user.setSurname(dto.getSurname());
        user.setLogin(dto.getLogin());
        user.setEmail(dto.getEmail());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setPhoneNumber(dto.getPhoneNumber());

        this.userRepository.save(user);
    }

    public UserDataDTO findAllUserData(User user){
        Address address = user.getAddress();
        PassportData passportData = user.getPassportData();

        return new UserDataDTO(
                user.getName(),
                user.getPatronymic(),
                user.getSurname(),
                user.getLogin(),
                user.getEmail(),
                user.getPassword(),
                user.getPhoneNumber(),
                passportData.getPassportSeries(),
                passportData.getPassportNumber(),
                passportData.getIssuedBy(),
                passportData.getIssuedDate(),
                address.getRegion(),
                address.getCity(),
                address.getStreet(),
                address.getHouseNumber(),
                address.getLittera()
        );
    }

    public void deleteUser(String login){

        User user = userRepository.findByLogin(login)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        Address address = user.getAddress();
        PassportData passportData = user.getPassportData();

        this.userRepository.deleteById(user.getId());
        this.addressRepository.deleteById(address.getId());
        this.passportDataRepository.deleteById(passportData.getId());
    }

    public void updatePhoto(String login, String filePath){
        User user = userRepository.findByLogin(login)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        user.setPhoto(filePath);
        userRepository.save(user);
    }

    public String getPhoto(String login){
        User user = userRepository.findByLogin(login)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
      return user.getPhoto();
    }
}

