package com.codegym.service;

import com.codegym.model.ServiceProvider;
import com.codegym.repository.ServiceProviderRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class ServiceProviderService {
    private final ServiceProviderRepository serviceProviderRepository;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;

    public ServiceProviderService(ServiceProviderRepository serviceProviderRepository, BCryptPasswordEncoder bCryptPasswordEncoder) {
        this.serviceProviderRepository = serviceProviderRepository;
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
    }

    public boolean exitsByUsername(String username) {
        return serviceProviderRepository.findByUsername(username).isPresent();
    }

    public ServiceProvider register(ServiceProvider serviceProvider) {
        // Nếu nickname trống, dùng username làm nickname mặc định
        if (serviceProvider.getNickname() == null || serviceProvider.getNickname().isEmpty()) {
            serviceProvider.setNickname(serviceProvider.getUsername());
        }

        // Mã hóa mật khẩu trước khi lưu
        serviceProvider.setPassword(bCryptPasswordEncoder.encode(serviceProvider.getPassword()));

        // Lưu vào database
        return serviceProviderRepository.save(serviceProvider);
    }
}
