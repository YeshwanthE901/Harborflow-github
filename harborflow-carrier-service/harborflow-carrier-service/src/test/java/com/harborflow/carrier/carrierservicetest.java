package com.harborflow.carrier;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.harborflow.carrier.entity.carrier;
import com.harborflow.carrier.repository.carrierrepository;
import com.harborflow.carrier.service.carrierservice;

public class carrierservicetest {

    @Test
    void getCarrierByIdTest() {

        carrierrepository repository =
                mock(carrierrepository.class);

        carrierservice service =
                new carrierservice(repository);

        carrier c = new carrier();

        c.setId(1L);
        c.setName("Ocean Carrier");
        c.setCode("OC001");

        when(repository.findById(1L))
                .thenReturn(Optional.of(c));

        Optional<carrier> result =
                service.getById(1L);

        assertTrue(result.isPresent());

        assertEquals(
                "Ocean Carrier",
                result.get().getName()
        );

        assertEquals(
                "OC001",
                result.get().getCode()
        );

        verify(repository).findById(1L);
    }
}