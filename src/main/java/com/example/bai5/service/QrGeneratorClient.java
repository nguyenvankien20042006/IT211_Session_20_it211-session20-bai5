package com.example.bai5.service;

import com.example.bai5.model.dto.request.QrRequest;
import com.example.bai5.model.dto.response.QrResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Component
@FeignClient(
        name = "qr-service",
        url = "${qr.service.url}"
)
public interface QrGeneratorClient {
    @PostMapping("/generate")
    QrResponse generateQr(
            @RequestBody QrRequest request
    );
}
