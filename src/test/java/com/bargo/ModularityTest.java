package com.bargo;

import org.junit.jupiter.api.Test;
import org.springframework.modulith.core.ApplicationModules;

class ModularityTest {

    @Test
    void verifiesApplicationModules() {
        ApplicationModules.of(Bargo.class).verify();
    }
}
