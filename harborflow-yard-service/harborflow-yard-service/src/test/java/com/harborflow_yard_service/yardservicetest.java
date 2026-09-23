package com.harborflow_yard_service;

import com.harborflow_yard_service.entity.yard;
import com.harborflow_yard_service.repository.yardrepository;
import com.harborflow_yard_service.service.yardservice;

import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;

public class yardservicetest {

    @Test
    void placeContainerTest() {

        yardrepository repository =
                mock(yardrepository.class);

        yardservice service =
                new yardservice(repository);

        yard y = new yard(
                1L,
                "Main Yard",
                "Zone A",
                100,
                50
        );

        when(repository.findById(1L))
                .thenReturn(Optional.of(y));

        when(repository.save(y))
                .thenReturn(y);

        yard result =
                service.placeContainer(1L);

        assertNotNull(result);

        assertEquals(
                49,
                result.getAvailableSlots()
        );

        verify(repository).findById(1L);
        verify(repository).save(y);
    }
}