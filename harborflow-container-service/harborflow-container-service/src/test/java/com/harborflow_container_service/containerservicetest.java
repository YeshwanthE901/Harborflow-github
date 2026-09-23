package com.harborflow_container_service;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.harborflow_container_service.entity.container;
import com.harborflow_container_service.repository.containerrepository;
import com.harborflow_container_service.service.containerservice;

public class containerservicetest {

    @Test
    void getContainerByIdTest() {

        containerrepository repository =
                mock(containerrepository.class);

        containerservice service =
                new containerservice(repository);

        container c = new container(
                1L,
                "CONT1001",
                "DRY",
                "40FT",
                "AVAILABLE",
                1L
        );

        when(repository.findById(1L))
                .thenReturn(Optional.of(c));

        Optional<container> result =
                service.getById(1L);

        assertTrue(result.isPresent());

        assertEquals(
                "CONT1001",
                result.get().getContainerNumber()
        );

        verify(repository).findById(1L);
    }
}