package com.samsung.android.sdk.routines.p070v3.data.result;

import net.zetetic.database.sqlcipher.SQLiteDatabase;

/* JADX INFO: loaded from: classes2.dex */
public final class CustomCodeBase {
    public static final int CUSTOM_CODE_VALUE_MASK = 16777215;
    public static final int CUSTOM_ERROR_CODE_TYPE = 16;
    public static final int CUSTOM_WARNING_CODE_TYPE = 32;

    public static int buildErrorCode(int codeValue) {
        return !isValidCodeValue(codeValue) ? codeValue : (codeValue & CUSTOM_CODE_VALUE_MASK) | 268435456;
    }

    public static int buildWarningCode(int codeValue) {
        return !isValidCodeValue(codeValue) ? codeValue : (codeValue & CUSTOM_CODE_VALUE_MASK) | SQLiteDatabase.ENABLE_WRITE_AHEAD_LOGGING;
    }

    public static boolean isValidCodeValue(int codeValue) {
        return codeValue <= 8388607 && codeValue >= -8388608;
    }

    public static int parseCodeType(int code) {
        int i11 = code & 805306368;
        if (i11 != 268435456) {
            return i11 != 536870912 ? 0 : 32;
        }
        return 16;
    }

    public static int parseCodeValue(int code) {
        int i11 = code & CUSTOM_CODE_VALUE_MASK;
        return (i11 >> 23) == 1 ? i11 | (-16777216) : i11;
    }
}
