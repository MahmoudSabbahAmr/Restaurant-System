package com.spring.restaurentt.Model.DTO;


import com.spring.restaurentt.Model.entity.Chef;
import com.spring.restaurentt.Model.entity.ContactInfo;
import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ContactInfoDto {
    private Integer id;
    private String name;
    private String email;
    private String subject;
    private String message;





    public static ContactInfo toEntity(ContactInfoDto dto) {
        return ContactInfo.builder()
                .id(dto.getId())
                .name(dto.getName())
                .email(dto.getEmail())
                .subject(dto.getSubject())
                .message(dto.getMessage())
                .build();


    }

    public static ContactInfoDto toDto(ContactInfo contactInfo) {
        return ContactInfoDto.builder()
                .id(contactInfo.getId())
                .name(contactInfo.getName())
                .email(contactInfo.getEmail())
                .subject(contactInfo.getSubject())
                .message(contactInfo.getMessage())
                .build();


    }
}
