package org.example.coursesservice.service;

import lombok.RequiredArgsConstructor;
import org.example.coursesservice.DTO.UserProfileDTO;
import org.example.coursesservice.DTO.UserRegistrationDTO;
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

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService implements UserServiceInterface, UserDetailsService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final AddressRepository addressRepository;
    private final PassportDataRepository passportDataRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByLogin(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        return new org.springframework.security.core.userdetails.User(
                user.getLogin(),
                user.getPassword(),
                List.of(new SimpleGrantedAuthority("ROLE_" + user.getRoleId().getName()))
        );
    }

    public User registerUser(UserRegistrationDTO dto) {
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
        user.setPhoneNumber(dto.getPhoneNumber());
        user.setRoleId(role); // Привязываем роль STUDENT
        user.setAddressId(address); // Привязываем адрес
        user.setPassportDataId(passportData); // Привязываем паспортные данные

        return userRepository.save(user);
    }

    public Optional<User> findByLogin(String login) {
        return userRepository.findByLogin(login);
    }

    public UserProfileDTO getUserProfile(User user) {
        Address address = user.getAddressId();
        PassportData passportData = user.getPassportDataId();

        return new UserProfileDTO(
                user.getName(),
                user.getPatronymic(),
                user.getSurname(),
                user.getLogin(),
                user.getEmail(),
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

}

