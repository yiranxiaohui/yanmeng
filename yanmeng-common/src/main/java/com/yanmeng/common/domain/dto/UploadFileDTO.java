package com.yanmeng.common.domain.dto;

import lombok.Data;
import lombok.ToString;
import org.springframework.web.multipart.MultipartFile;

@Data
@ToString
public class UploadFileDTO {
    private MultipartFile file;
}
