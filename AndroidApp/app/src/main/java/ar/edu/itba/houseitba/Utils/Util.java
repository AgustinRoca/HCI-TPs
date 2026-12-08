package ar.edu.itba.houseitba.Utils;

import android.content.Context;

import java.lang.reflect.Field;
import java.util.Locale;

import ar.edu.itba.houseitba.R;

public class Util {
    public static int getResId(String resName, Class<?> c) {

        try {
            Field idField = c.getDeclaredField(resName);
            return idField.getInt(idField);
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    /**
     * Returns the translated name of a device type (string resource with the type name),
     * or the raw type name if there is no string resource for it
     */
    public static String getDeviceTypeName(Context context, String typeName) {
        int resId = getResId(typeName, R.string.class);
        if (resId == -1)
            return typeName != null ? typeName : "";
        return context.getString(resId);
    }

    /**
     * The repository delivers the server's result on success and false (or null) on failure.
     * Some actions return the previous value instead of a boolean, so only these values mean failure
     */
    public static boolean isFailure(Object result) {
        return result == null || Boolean.FALSE.equals(result) || "false".equals(result);
    }

    /**
     * Formats a color as the API expects it: 6 hex digits, without '#' (e.g. "BFEEF0")
     */
    public static String colorToHex(int red, int green, int blue) {
        return String.format(Locale.US, "%02X%02X%02X", red, green, blue);
    }
}
