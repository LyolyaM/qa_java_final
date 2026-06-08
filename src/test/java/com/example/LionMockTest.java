package com.example;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;



@ExtendWith(MockitoExtension.class)
public class LionMockTest {
    @Mock
    private Feline mockFeline;

    @Test
    void testGetKittensReturnsMockValue() throws Exception {
        when(mockFeline.getKittens()).thenReturn(7);

        Lion lion = new Lion("Самец", mockFeline);
        int kittens = lion.getKittens();

        assertEquals(7, kittens);
        verify(mockFeline, times(1)).getKittens();
    }

    @Test
    void testGetFoodReturnsMockValue() throws Exception {
        List<String> expectedFood = List.of("Антилопа", "Зебра");
        when(mockFeline.getFood("Хищник")).thenReturn(expectedFood);

        Lion lion = new Lion("Самка", mockFeline);
        List<String> food = lion.getFood();

        assertEquals(expectedFood, food);
        verify(mockFeline, times(1)).getFood("Хищник");
    }

    @Test
    void testGetKittensCallsPredatorMethod() throws Exception {
        Lion lion = new Lion("Самец", mockFeline);

        lion.getKittens();

        verify(mockFeline, atLeastOnce()).getKittens();
    }

    @Test
    void testGetFoodCallsPredatorWithCorrectParameter() throws Exception {
        Lion lion = new Lion("Самец", mockFeline);

        lion.getFood();

        verify(mockFeline, times(1)).getFood("Хищник");
    }
}

