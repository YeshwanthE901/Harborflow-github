
package com.harborflow.carrier;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.ArgumentMatchers.any;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.MockitoAnnotations;

import com.harborflow.carrier.entity.carrier;
import com.harborflow.carrier.repository.carrierrepository;
import com.harborflow.carrier.service.carrierservice;

class CarrierserviceTest {

    @Mock
    private carrierrepository repository;

    @InjectMocks
    private carrierservice service;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    // 1. Create Carrier
    @Test
    void createCarrierTest() {

        carrier c = new carrier(
                1L, "Ocean Carrier", "OC001",
                "India", "ocean@gmail.com", "9876543210");

        when(repository.save(c)).thenReturn(c);

        carrier result = service.create(c);

        assertNotNull(result);
        assertEquals("Ocean Carrier", result.getName());
        verify(repository).save(c);
    }

    // 2. Get All Carriers
    @Test
    void getAllCarriersTest() {

        List<carrier> carriers = Arrays.asList(
                new carrier(1L, "Ocean Carrier", "OC001",
                        "India", "ocean@gmail.com", "9876543210"),
                new carrier(2L, "Global Carrier", "GC002",
                        "USA", "global@gmail.com", "9876543211")
        );

        when(repository.findAll()).thenReturn(carriers);

        List<carrier> result = service.getAll();

        assertEquals(2, result.size());
        verify(repository).findAll();
    }

    // 3. Get Carrier By ID
    @Test
    void getCarrierByIdTest() {

        carrier c = new carrier(
                1L, "Ocean Carrier", "OC001",
                "India", "ocean@gmail.com", "9876543210");

        when(repository.findById(1L))
                .thenReturn(Optional.of(c));

        Optional<carrier> result = service.getById(1L);

        assertTrue(result.isPresent());
        assertEquals("Ocean Carrier", result.get().getName());
        assertEquals("OC001", result.get().getCode());

        verify(repository).findById(1L);
    }

    // 4. Get Nonexistent Carrier
    @Test
    void getNonexistentCarrierTest() {

        when(repository.findById(99L))
                .thenReturn(Optional.empty());

        Optional<carrier> result = service.getById(99L);

        assertTrue(result.isEmpty());
        verify(repository).findById(99L);
    }

    // 5. Update Carrier
    @Test
    void updateCarrierTest() {

        carrier existing = new carrier(
                1L, "Old Carrier", "OC001",
                "India", "old@gmail.com", "9876543210");

        carrier updated = new carrier(
                null, "New Carrier", "NC002",
                "USA", "new@gmail.com", "9876543211");

        when(repository.findById(1L))
                .thenReturn(Optional.of(existing));

        when(repository.save(existing))
                .thenReturn(existing);

        carrier result = service.update(1L, updated);

        assertNotNull(result);
        assertEquals("New Carrier", result.getName());
        assertEquals("NC002", result.getCode());
        assertEquals("USA", result.getCountry());
        assertEquals("new@gmail.com", result.getContactEmail());
        assertEquals("9876543211", result.getPhone());

        verify(repository).findById(1L);
        verify(repository).save(existing);
    }

    // 6. Update Nonexistent Carrier
    @Test
    void updateNonexistentCarrierTest() {

        carrier updated = new carrier(
                null, "New Carrier", "NC002",
                "USA", "new@gmail.com", "9876543211");

        when(repository.findById(99L))
                .thenReturn(Optional.empty());

        carrier result = service.update(99L, updated);

        assertNull(result);
        verify(repository, never()).save(any(carrier.class));
    }

    // 7. Delete Carrier
    @Test
    void deleteCarrierTest() {

        when(repository.existsById(1L)).thenReturn(true);

        boolean result = service.delete(1L);

        assertTrue(result);
        verify(repository).deleteById(1L);
    }

    // 8. Delete Nonexistent Carrier
    @Test
    void deleteNonexistentCarrierTest() {

        when(repository.existsById(99L)).thenReturn(false);

        boolean result = service.delete(99L);

        assertFalse(result);
        verify(repository, never()).deleteById(99L);
    }
}
