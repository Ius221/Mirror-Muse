package com.example.ayush.project.MirrorAndMuse.modules.barber;

import com.example.ayush.project.MirrorAndMuse.common.exceptions.ApiException;
import com.example.ayush.project.MirrorAndMuse.common.exceptions.ResourceNotFoundException;
import com.example.ayush.project.MirrorAndMuse.modules.barber.dto.BarberRequest;
import com.example.ayush.project.MirrorAndMuse.modules.barber.dto.BarberResponse;
import com.example.ayush.project.MirrorAndMuse.modules.user.User;
import com.example.ayush.project.MirrorAndMuse.modules.user.UserRepository;
import com.example.ayush.project.MirrorAndMuse.modules.user.dto.UserBarberResponse;
import com.example.ayush.project.MirrorAndMuse.modules.user.enums.Roles;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class BarberServiceImpl implements BarberService {

    private final UserRepository userRepository;
    private final ModelMapper modelMapper;

    @Override
    public void createBarberUser(BarberRequest barberRequest) {
        User presentUser = userRepository.findByEmail(barberRequest.getEmail())
                .orElse(null);
        if (presentUser != null)
            throw new ApiException("User already present with the given email");

        Barber barber = modelMapper.map(barberRequest, Barber.class);
        User user = modelMapper.map(barberRequest, User.class);

        user.setBarber(barber);
        barber.setUser(user);
        user.setRoles(Roles.BARBER);

        userRepository.save(user);
    }

    @Override
    public UserBarberResponse getBarberUser(String userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", "userId"));

        if (user.getRoles() != Roles.BARBER || user.getBarber() == null)
            throw new ApiException("The requested user is not a barber");

        Barber barber = user.getBarber();
        BarberResponse barberResponse = BarberResponse.builder()
                .specialist(barber.getSpecialist())
                .experienceYear(barber.getExperienceYear())
                .build();

        UserBarberResponse response = new UserBarberResponse();
        response.setId(user.getId());
        response.setName(user.getName());
        response.setAge(user.getAge());
        response.setEmail(user.getEmail());
        response.setGender(user.getGender());
        response.setPhoneNumber(user.getPhoneNumber());
        response.setBarberResponse(barberResponse);

        return response;
    }
}
