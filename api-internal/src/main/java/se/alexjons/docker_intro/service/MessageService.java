package se.alexjons.docker_intro.service;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import se.alexjons.docker_intro.entity.Message;
import se.alexjons.docker_intro.repository.MessageRepository;

@Service
public class MessageService {

    private final MessageRepository messageRepository;

    public MessageService(MessageRepository messageRepository) {
        this.messageRepository = messageRepository;
    }

    @Transactional
    public Message create(String text) {
        return messageRepository.save(new Message(text));
    }

    public Long count() {
        return messageRepository.count();
    }
}
