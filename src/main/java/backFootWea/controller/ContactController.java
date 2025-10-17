package backFootWea.controller;

import backFootWea.entity.ContactMessage;
import backFootWea.repository.ContactMessageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import jakarta.transaction.Transactional;

@RestController
@RequestMapping("/api/contact")
@CrossOrigin(origins = "*")
public class ContactController {

    @Autowired
    private ContactMessageRepository contactMessageRepository;

    // Save contact form data and flush immediately to the database
    @PostMapping
    @Transactional
    public ResponseEntity<String> submitContactForm(@ModelAttribute ContactMessage message) {
        if (message.getName() == null || message.getName().trim().isEmpty()) {
            return ResponseEntity.badRequest().body("Name is required");
        }

        contactMessageRepository.saveAndFlush(message);  // <== Flush forces insert
        return ResponseEntity.ok("Your enquiry has been submitted!");
    }

    // Get all contact messages
    @GetMapping
    public List<ContactMessage> getAllContacts() {
        return contactMessageRepository.findAll();
    }

    // Get a single contact by ID
    @GetMapping("/{id}")
    public ResponseEntity<ContactMessage> getContactById(@PathVariable Long id) {
        return contactMessageRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
