package ar.edu.itba.houseitba;

import org.junit.Test;

import ar.edu.itba.houseitba.Utils.Util;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertTrue;

/**
 * Local unit tests for the pure helpers in {@link Util}
 */
public class UtilTest {

    @Test
    public void isFailure_failureValues() {
        assertTrue(Util.isFailure(null));
        assertTrue(Util.isFailure(false));
        assertTrue(Util.isFailure(Boolean.FALSE));
        assertTrue(Util.isFailure("false"));
    }

    @Test
    public void isFailure_successValues() {
        // Actions return true or the previous value (string or number)
        assertFalse(Util.isFailure(true));
        assertFalse(Util.isFailure("FFFFFF"));
        assertFalse(Util.isFailure("default"));
        assertFalse(Util.isFailure(""));
        assertFalse(Util.isFailure(0.0));
        assertFalse(Util.isFailure(25.0));
    }

    @Test
    public void colorToHex_noHashAndSixDigits() {
        assertEquals("000000", Util.colorToHex(0, 0, 0));
        assertEquals("FFFFFF", Util.colorToHex(255, 255, 255));
        assertEquals("BFEEF0", Util.colorToHex(0xBF, 0xEE, 0xF0));
        assertEquals("0A0B0C", Util.colorToHex(10, 11, 12));
    }

    @Test
    public void getResId_deviceTypeStrings() {
        // Every device type name of the API needs a string, otherwise the raw name is shown
        assertEquals(R.string.speaker, Util.getResId("speaker", R.string.class));
        assertEquals(R.string.vacuum, Util.getResId("vacuum", R.string.class));
        assertEquals(R.string.lamp, Util.getResId("lamp", R.string.class));
        assertNotEquals(-1, Util.getResId("blinds", R.string.class));
    }

    @Test
    public void getResId_missingReturnsMinusOne() {
        assertEquals(-1, Util.getResId("not_a_device_type", R.string.class));
        assertEquals(-1, Util.getResId(null, R.string.class));
    }
}
