package io.github.natibogale.ticketrush.event;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.context.annotation.Import;
import io.github.natibogale.ticketrush.TestcontainersConfiguration;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Import(TestcontainersConfiguration.class)
public class EventRepositoryTest {

        @Autowired
        private EventRepository eventRepository;

    @Test
    void seededEventExistsWithAllTicketsAvailable() {
        var event = eventRepository.findById(1L);

        assertThat(event).isPresent();
        assertThat(event.get().getName()).isEqualTo("Addis Jazz Night");
        assertThat(event.get().getTicketsLeft()).isEqualTo(100);
    }

}
