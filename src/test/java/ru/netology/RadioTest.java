package ru.netology;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class RadioTest {

    @Test
    public void testNext_From0To1() {
        Radio radio = new Radio();
        radio.next();
        assertEquals(1, radio.getCurrentStation());
    }

    @Test
    public void testNext_From9To0() {
        Radio radio = new Radio();
        radio.setCurrentStation(9);
        radio.next();
        assertEquals(0, radio.getCurrentStation());
    }

    @Test
    public void testPrev_From1To0() {
        Radio radio = new Radio();
        radio.setCurrentStation(1);
        radio.prev();
        assertEquals(0, radio.getCurrentStation());
    }

    @Test
    public void testPrev_From0To9() {
        Radio radio = new Radio();
        radio.prev();
        assertEquals(9, radio.getCurrentStation());
    }

    @Test
    public void testSetCurrentStation_Valid() {
        Radio radio = new Radio();
        radio.setCurrentStation(5);
        assertEquals(5, radio.getCurrentStation());
    }

    @Test
    public void testSetCurrentStation_OutOfRangeLow() {
        Radio radio = new Radio();
        radio.setCurrentStation(-1);
        assertEquals(0, radio.getCurrentStation()); // остаётся по умолчанию
    }

    @Test
    public void testSetCurrentStation_OutOfRangeHigh() {
        Radio radio = new Radio();
        radio.setCurrentStation(10);
        assertEquals(0, radio.getCurrentStation()); // остаётся по умолчанию
    }

    @Test
    public void testIncreaseVolume_BelowMax() {
        Radio radio = new Radio();
        radio.increaseVolume();
        assertEquals(1, radio.getCurrentVolume());
    }

    @Test
    public void testIncreaseVolume_AtMax() {
        Radio radio = new Radio();
        radio.setCurrentVolume(100);
        radio.increaseVolume();
        assertEquals(100, radio.getCurrentVolume());
    }

    @Test
    public void testDecreaseVolume_AboveMin() {
        Radio radio = new Radio();
        radio.setCurrentVolume(1);
        radio.decreaseVolume();
        assertEquals(0, radio.getCurrentVolume());
    }

    @Test
    public void testDecreaseVolume_AtMin() {
        Radio radio = new Radio();
        radio.decreaseVolume();
        assertEquals(0, radio.getCurrentVolume());
    }

    @Test
    public void testInitialValues() {
        Radio radio = new Radio();
        assertEquals(0, radio.getCurrentStation());
        assertEquals(0, radio.getCurrentVolume());
    }

    @Test
    public void testSetCurrentVolume_WithinRange() {
        Radio radio = new Radio();

        radio.setCurrentVolume(0);
        assertEquals(0, radio.getCurrentVolume());

        radio.setCurrentVolume(50);
        assertEquals(50, radio.getCurrentVolume());

        radio.setCurrentVolume(100);
        assertEquals(100, radio.getCurrentVolume());
    }

    @Test
    public void testSetCurrentVolume_BelowMin() {
        Radio radio = new Radio();
        radio.setCurrentVolume(50);

        radio.setCurrentVolume(-1);
        assertEquals(50, radio.getCurrentVolume());

        // Ещё один тест с другим значением ниже 0
        radio.setCurrentVolume(-50);
        assertEquals(50, radio.getCurrentVolume());
    }

    @Test
    public void testSetCurrentVolume_AboveMax() {
        Radio radio = new Radio();
        radio.setCurrentVolume(50);

        radio.setCurrentVolume(101);
        assertEquals(50, radio.getCurrentVolume());

        radio.setCurrentVolume(200);
        assertEquals(50, radio.getCurrentVolume());
    }
    @Test
    public void testConstructorWithStationCount() {
        Radio radio = new Radio(5);
        assertEquals(5, radio.stationCount);
    }

    @Test
    public void testDefaultConstructor() {
        Radio radio = new Radio();
        assertEquals(10, radio.stationCount);
    }

    @Test
    public void testNextWithCustomStationCount() {
        Radio radio = new Radio(5); // 5 станций (номера 0–4)
        radio.setCurrentStation(4); // последняя станция
        radio.next();
        assertEquals(0, radio.getCurrentStation()); // должна перейти на 0
    }

    @Test
    public void testPrevWithCustomStationCount() {
        Radio radio = new Radio(5); // 5 станций (номера 0–4)
        radio.setCurrentStation(0); // первая станция
        radio.prev();
        assertEquals(4, radio.getCurrentStation()); // должна перейти на 4
    }

    @Test
    public void testSetCurrentStationWithinBounds() {
        Radio radio = new Radio(5);
        radio.setCurrentStation(3);
        assertEquals(3, radio.getCurrentStation());
    }

    @Test
    public void testSetCurrentStationOutOfBoundsHigh() {
        Radio radio = new Radio(5);
        radio.setCurrentStation(10); // вне диапазона
        assertEquals(0, radio.getCurrentStation()); // не должно измениться
    }

    @Test
    public void testSetCurrentStationOutOfBoundsLow() {
        Radio radio = new Radio(5);
        radio.setCurrentStation(-1); // вне диапазона
        assertEquals(0, radio.getCurrentStation()); // не должно измениться
    }


}


