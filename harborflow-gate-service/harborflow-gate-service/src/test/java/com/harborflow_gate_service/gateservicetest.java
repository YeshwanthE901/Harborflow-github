package com.harborflow_gate_service;

import com.harborflow_gate_service.client.containerclient;
import com.harborflow_gate_service.entity.gate;
import com.harborflow_gate_service.repository.gaterepository;
import com.harborflow_gate_service.service.gateservice;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

public class gateservicetest {

    @Test
    void checkInTest() {

        gaterepository repository =
                mock(gaterepository.class);

        containerclient containerClient =
                mock(containerclient.class);

        gateservice service =
                new gateservice(
                        repository,
                        containerClient
                );

        gate g = new gate(
                null,
                "CONT1001",
                "TRUCK1001",
                "Test Driver",
                "9999999999",
                null,
                null
        );

        when(repository.save(g))
                .thenReturn(g);

        gate result =
                service.checkIn(g);

        assertNotNull(result);

        assertEquals(
                "ENTRY",
                result.getGateType()
        );

        assertEquals(
                "CHECKED_IN",
                result.getStatus()
        );

        verify(repository).save(g);

        verify(containerClient).updateContainerStatus(
                "CONT1001",
                "IN_YARD"
        );
    }

    @Test
void checkOutTest() {

    gaterepository repository =
            mock(gaterepository.class);

    containerclient containerClient =
            mock(containerclient.class);

    gateservice service =
            new gateservice(
                    repository,
                    containerClient
            );

    gate g = new gate(
            1L,
            "CONT1001",
            "TRUCK1001",
            "Test Driver",
            "9999999999",
            "ENTRY",
            "CHECKED_IN"
    );

    when(repository.findById(1L))
            .thenReturn(java.util.Optional.of(g));

    when(repository.save(g))
            .thenReturn(g);

    gate result =
            service.checkOut(1L);

    assertNotNull(result);

    assertEquals(
            "EXIT",
            result.getGateType()
    );

    assertEquals(
            "CHECKED_OUT",
            result.getStatus()
    );

    verify(repository).findById(1L);

    verify(repository).save(g);

    verify(containerClient).updateContainerStatus(
            "CONT1001",
            "AVAILABLE"
    );
}
}