package MiasoftNanus.PetsAdoption.Backend.domain.abstraction;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class EntityTest {

    private static final class FakeEntity extends Entity {
        private FakeEntity(final long id) {
            super(id);
        }
    }

    private static final class OtherFakeEntity extends Entity {
        private OtherFakeEntity(final long id) {
            super(id);
        }
    }

    @Test
    void getId_should_returnId_when_created() {
        Entity entity = new FakeEntity(7);

        long id = entity.getId();

        assertThat(id).isEqualTo(7);
    }

    @Test
    void equals_should_beTrue_when_sameTypeAndSameId() {
        Entity first = new FakeEntity(1);
        Entity second = new FakeEntity(1);

        boolean equal = first.equals(second);

        assertThat(equal).isTrue();
        assertThat(first).hasSameHashCodeAs(second);
    }

    @Test
    void equals_should_beFalse_when_differentId() {
        Entity first = new FakeEntity(1);
        Entity second = new FakeEntity(2);

        boolean equal = first.equals(second);

        assertThat(equal).isFalse();
    }

    @Test
    void equals_should_beFalse_when_differentTypeSameId() {
        Entity first = new FakeEntity(1);
        Entity second = new OtherFakeEntity(1);

        boolean equal = first.equals(second);

        assertThat(equal).isFalse();
    }

    @Test
    void equals_should_beFalse_when_otherIsNull() {
        Entity entity = new FakeEntity(1);

        boolean equal = false;

        assertThat(equal).isFalse();
    }

    @Test
    void equals_should_beTrue_when_sameInstance() {
        Entity entity = new FakeEntity(1);

        boolean equal = entity.equals(entity);

        assertThat(equal).isTrue();
    }
}
