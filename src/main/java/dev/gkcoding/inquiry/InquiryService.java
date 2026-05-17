package dev.gkcoding.inquiry;

import java.time.Clock;
import java.time.Instant;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import org.springframework.stereotype.Service;

@Service
public class InquiryService {
    private final Clock clock;
    private final List<StoredInquiry> inquiries = new CopyOnWriteArrayList<>();

    public InquiryService() {
        this(Clock.systemUTC());
    }

    InquiryService(Clock clock) {
        this.clock = clock;
    }

    public StoredInquiry create(ProjectInquiry inquiry) {
        var stored = new StoredInquiry(UUID.randomUUID(), Instant.now(clock), inquiry);
        inquiries.add(stored);
        return stored;
    }

    public List<StoredInquiry> all() {
        return List.copyOf(inquiries);
    }
}
