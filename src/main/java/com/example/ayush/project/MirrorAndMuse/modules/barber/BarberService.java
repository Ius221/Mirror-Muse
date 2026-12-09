package com.example.ayush.project.MirrorAndMuse.modules.barber;

import com.example.ayush.project.MirrorAndMuse.modules.barber.dto.BarberRequest;
import com.example.ayush.project.MirrorAndMuse.modules.user.dto.UserBarberResponse;

public interface BarberService {
    void createBarberUser(BarberRequest barberRequest);

    UserBarberResponse getBarberUser(String userId);

    UserBarberResponse updateSingleBarberUser(String userId, BarberRequest barberRequest);

    void deleteBarberUser(String userId);
}
