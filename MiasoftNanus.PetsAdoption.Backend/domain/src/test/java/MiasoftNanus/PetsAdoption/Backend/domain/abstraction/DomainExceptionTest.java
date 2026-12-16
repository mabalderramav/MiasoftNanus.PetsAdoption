package MiasoftNanus.PetsAdoption.Backend.domain.abstraction;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class DomainExceptionTest {

    @Test
    void constructor_should_keepMessage_when_messageGiven() {
        String message = "boom";

        DomainException exception = new DomainException(message);

        assertThat(exception).hasMessage("boom");
    }

    @Test
    void domainException_should_beUnchecked() {
        DomainException exception = new DomainException("boom");

        assertThat(exception).isInstanceOf(RuntimeException.class);
    }
}
