package com.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.junit.jupiter.api.Assertions.*;



@ExtendWith(MockitoExtension.class)
public class LionExceptionTest {
    @Mock
    private Feline mockFeline;

    @Test
    void testInvalidSexThrowsException() {
        Exception exception = assertThrows(Exception.class, () -> {
            new Lion("Неизвестно", mockFeline);
        });
        assertEquals("Используйте допустимые значения пола животного - самец или самка", exception.getMessage()) ;
    }

    @Test
    void testEmptySexThrowsException() {

        Exception exception = assertThrows(Exception.class, () -> {
            new Lion("", mockFeline);
        });
        assertEquals("Используйте допустимые значения пола животного - самец или самка", exception.getMessage());
    }

    @Test
    void testNullSexThrowsException() {

        Exception exception = assertThrows(Exception.class, () -> {
            new Lion(null, mockFeline);
        });
        assertEquals("Используйте допустимые значения пола животного - самец или самка", exception.getMessage());
    }
}