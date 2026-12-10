package com.nagesh.portfolio.service.impl;

import com.nagesh.portfolio.dto.ContactMessageRequest;
import com.nagesh.portfolio.dto.ContactMessageResponse;
import com.nagesh.portfolio.entity.ContactMessage;
import com.nagesh.portfolio.exception.ResourceNotFoundException;
import com.nagesh.portfolio.repository.ContactMessageRepository;
import com.nagesh.portfolio.service.ContactService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Default implementation of {@link ContactService}.
 */
@Service
@Transactional(readOnly = true)
public class ContactServiceImpl implements ContactService {

    private final ContactMessageRepository contactMessageRepository;

    public ContactServiceImpl(ContactMessageRepository contactMessageRepository) {
        this.contactMessageRepository = contactMessageRepository;
    }

    @Override
    @Transactional
    public ContactMessageResponse submitMessage(ContactMessageRequest request) {
        ContactMessage entity = new ContactMessage();
        entity.setSenderName(request.senderName().trim());
        entity.setSenderEmail(request.senderEmail().trim());
        entity.setSubject(request.subject() != null && !request.subject().isBlank()
                ? request.subject().trim()
                : "Portfolio Inquiry");
        entity.setMessage(request.message().trim());
        ContactMessage saved = contactMessageRepository.save(entity);
        return toResponse(saved);
    }

    @Override
    public List<ContactMessageResponse> getAllMessages() {
        return contactMessageRepository.findAllByOrderByCreatedAtDesc()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public ContactMessageResponse markAsRead(Long id) {
        ContactMessage entity = contactMessageRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contact message not found with id: " + id));
        entity.setReadStatus(true);
        return toResponse(contactMessageRepository.save(entity));
    }

    private ContactMessageResponse toResponse(ContactMessage entity) {
        return new ContactMessageResponse(
                entity.getId(),
                entity.getSenderName(),
                entity.getSenderEmail(),
                entity.getSubject(),
                entity.getMessage(),
                entity.getCreatedAt(),
                entity.getReadStatus()
        );
    }
}
