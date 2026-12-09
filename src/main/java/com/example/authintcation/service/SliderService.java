package com.example.authintcation.service;

import java.io.IOException;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import com.example.authintcation.config.FileService;
import com.example.authintcation.dto.slider.SliderRequestDto;
import com.example.authintcation.dto.slider.SliderResponseDto;
import com.example.authintcation.entity.Slider;
import com.example.authintcation.repository.SliderRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class SliderService {
    private final SliderRepository sliderRepo;
    private final FileService fileService;

    // create slider

    public SliderResponseDto insertSlider(
            SliderRequestDto dto, MultipartFile file) {

        if (sliderRepo.existsBySliderOrder(dto.getSliderOrder())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Slider order already exists");
        }

        try {

            String imageName = fileService.uploadSliderImage(file);

            Slider slider = new Slider();

            slider.setSliderName(dto.getSliderName());
            slider.setSliderImage(imageName);
            slider.setSliderOrder(dto.getSliderOrder());

            slider.setSliderStatus(
                    dto.getSliderStatus() == null
                            ? Boolean.TRUE
                            : dto.getSliderStatus());

            Slider savedSlider = sliderRepo.save(slider);

            return toResponse(savedSlider);

        } catch (IOException e) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "Image upload failed");
        }
    }

    // find all slider

    public List<SliderResponseDto> findAllSlider() {
        return sliderRepo.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    // get elemeny by id

    public SliderResponseDto getSliderById(Long id) {
        Slider slider = sliderRepo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Slider not found"));
        return toResponse(slider);
    }

    // delete by id

    public SliderResponseDto deleteBySlider(Long id) {
        Slider slider = sliderRepo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Slider not found"));
        SliderResponseDto response = toResponse(slider);
        sliderRepo.delete(slider);
        return response;
    }

    // update slider

    public SliderResponseDto updateBySlider(
            SliderRequestDto dto, MultipartFile file, Long id) {
        Slider slider = sliderRepo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Slider not found"));

        if (!slider.getSliderOrder().equals(dto.getSliderOrder())
                && sliderRepo.existsBySliderOrder(dto.getSliderOrder())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Slider order already exists");
        }

        slider.setSliderName(dto.getSliderName());
        slider.setSliderOrder(dto.getSliderOrder());
        if (file != null && !file.isEmpty()) {
            try {
                slider.setSliderImage(fileService.uploadSliderImage(file));
            } catch (IOException e) {
                throw new ResponseStatusException(
                        HttpStatus.INTERNAL_SERVER_ERROR,
                        "Image upload failed");
            }
        }
        if (dto.getSliderStatus()!=null) {
            slider.setSliderStatus(dto.getSliderStatus());
        }
        Slider updatedSlider = sliderRepo.save(slider);
        return toResponse(updatedSlider);
    }

    // update slder status

    public SliderResponseDto updateStatusBySlider(Long id) {
        Slider slider = sliderRepo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Slider not found"));
        slider.setSliderStatus(!Boolean.TRUE.equals(slider.getSliderStatus()));
        return toResponse(sliderRepo.save(slider));
    }

    private SliderResponseDto toResponse(Slider slider) {
        return new SliderResponseDto(
                slider.getId(),
                slider.getSliderName(),
                slider.getSliderImage(),
                slider.getSliderOrder(),
                slider.getSliderStatus());
    }
}
