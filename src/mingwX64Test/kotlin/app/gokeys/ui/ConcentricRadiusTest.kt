package app.gokeys.ui

import kotlin.test.Test
import kotlin.test.assertEquals

class ConcentricRadiusTest {
    @Test fun insetSubtractsFromOuter() = assertEquals(8, concentricRadius(12, 4))

    @Test fun borderCountsTowardTheGap() = assertEquals(7, concentricRadius(12, 4, border = 1))

    @Test fun neverBelowHalfTheOuter() = assertEquals(6, concentricRadius(12, 10))

    @Test fun twiceTheOuterApartUsesOwnRadius() = assertEquals(20, concentricRadius(12, 24, own = 20))

    @Test fun easesTowardOwnRadiusPastTheFloor() = assertEquals(15, concentricRadius(28, 20, own = 20))

    @Test fun noGapKeepsTheOuter() = assertEquals(12, concentricRadius(12, 0))
}
