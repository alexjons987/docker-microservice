package se.alexjons.docker_intro.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import se.alexjons.docker_intro.entity.Message;

@Repository
public interface MessageRepository extends JpaRepository<Message, Long> {
}
