package dev.gkcoding.inquiry;

import jakarta.validation.Valid;
import java.util.List;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class InquiryController {
    private final InquiryService service;

    public InquiryController(InquiryService service) {
        this.service = service;
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("status", "ok", "service", "gk-spring-inquiry-api");
    }

    @PostMapping("/inquiries")
    @ResponseStatus(HttpStatus.CREATED)
    public StoredInquiry create(@Valid @RequestBody ProjectInquiry inquiry) {
        return service.create(inquiry);
    }

    @GetMapping("/inquiries")
    public List<StoredInquiry> all() {
        return service.all();
    }
}
