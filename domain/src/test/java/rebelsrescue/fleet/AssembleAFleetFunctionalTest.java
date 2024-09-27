package rebelsrescue.fleet;

import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;
import rebelsrescue.fleet.api.AssembleAFleet;

import java.util.List;
import java.util.function.Predicate;

import static java.util.Arrays.asList;
import static org.assertj.core.api.Assertions.assertThat;

class AssembleAFleetFunctionalTest {

    @Test
    void should_assemble_a_fleet_for_1050_passengers() {
        //Given
        var numberOfPassengers = 1050;
        var starships = asList(
                new StarShip("X-Wing", 0),
                new StarShip("Millennium Falcon", 6),
                new StarShip("Rebel transport", 90),
                new StarShip("Mon Calamari Star Cruisers", 1200),
                new StarShip("CR90 corvette", 600),
                new StarShip("EF76 Nebulon-B escort frigate", 800));

        AssembleAFleet assembleAFleet = new FleetAssembler(() -> starships);

        //When
        Fleet fleet = assembleAFleet.forPassengers(numberOfPassengers);

        //Then
        System.out.println(fleet);
        assertThat(fleet.starships())
                .has(enoughCapacityForThePassengers(numberOfPassengers))
                .allMatch(hasPassengersCapacity());

    }

    private Predicate<? super StarShip> hasPassengersCapacity() {
        return starShip -> starShip.capacity() > 0;
    }

    private Condition<? super List<? extends StarShip>> enoughCapacityForThePassengers(int numberOfPassengers) {
        return new Condition<>(
                starShips ->
                        starShips.stream()
                                .map(StarShip::capacity)
                                .reduce(0, Integer::sum) >= numberOfPassengers,
                "capacity check");
    }

}
