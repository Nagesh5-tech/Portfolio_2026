package com.nagesh.portfolio.service;

import com.nagesh.portfolio.dto.ContactMessageRequest;
import com.nagesh.portfolio.dto.ContactMessageResponse;

import java.util.List;

/**
 * Business service for storing and managing portfolio contact messages.
 */
public interface ContactService {

    ContactMessageResponse submitMessage(ContactMessageRequest request);

    List<ContactMessageResponse> getAllMessages();

    ContactMessageResponse markAsRead(Long id);
}
