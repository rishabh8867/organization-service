package com.example.organizers.service;

import com.example.organizers.dto.OrganizerCreateRequest;
import com.example.organizers.entity.Organization;
import com.example.organizers.exception.ConflictException;
import com.example.organizers.repository.OrganizationRepository;
import org.junit.jupiter.api.*;
import org.mockito.*;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class OrganizerServiceImplTest {

    @Mock
    OrganizationRepository repo;

    @InjectMocks
    OrganizerServiceImpl service;

    private AutoCloseable closeable;

    @BeforeEach
    void setup() {
        closeable = MockitoAnnotations.openMocks(this);
    }

    @AfterEach
    void tearDown() throws Exception {
        closeable.close();
    }

    @Test
    void create_success() {
        OrganizerCreateRequest req = new OrganizerCreateRequest();
        req.setName("Acme");
        req.setEmail("a@acme.com");
        req.setPhone("9876543210");
        req.setBusinessType("Events");

        when(repo.existsByEmailAndDeletedFalse(req.getEmail())).thenReturn(false);
        when(repo.existsByPhoneAndDeletedFalse(req.getPhone())).thenReturn(false);

        Organization saved = new Organization();
        saved.setId(1L);
        saved.setName(req.getName());
        saved.setEmail(req.getEmail());
        saved.setPhone(req.getPhone());

        when(repo.save(any(Organization.class))).thenAnswer(invocation -> {
            Organization arg = invocation.getArgument(0);
            if (arg.getId() == null) {
                arg.setId(1L);
            }
            return arg;
        });

        var resp = service.create(req);
        assertNotNull(resp);
        assertEquals("Acme", resp.getName());
        assertEquals("ORG00001", resp.getOrganizerCode());
    }

    @Test
    void create_conflict_email() {
        OrganizerCreateRequest req = new OrganizerCreateRequest();
        req.setName("Acme");
        req.setEmail("a@acme.com");
        req.setPhone("9876543210");

        when(repo.existsByEmailAndDeletedFalse(req.getEmail())).thenReturn(true);

        assertThrows(ConflictException.class, () -> service.create(req));
    }

    @Test
    void search_returnsPage() {
        Organization o = new Organization();
        o.setId(1L);
        o.setOrganizerCode("ORG00001");
        o.setName("Acme");
        o.setEmail("a@acme.com");
        o.setPhone("9876543210");

        when(repo.search(eq("acme"), any(PageRequest.class)))
                .thenReturn(new PageImpl<>(List.of(o)));

        var page = service.search("acme", PageRequest.of(0, 10));
        assertEquals(1, page.getTotalElements());
    }
}
