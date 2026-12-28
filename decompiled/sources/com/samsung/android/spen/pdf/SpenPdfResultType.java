package com.samsung.android.spen.pdf;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, m14256d2 = {"Lcom/samsung/android/spen/pdf/SpenPdfResultType;", "", "<init>", "(Ljava/lang/String;I)V", "RESULT_TYPE_SUCCESS", "RESULT_TYPE_ERROR_IO", "RESULT_TYPE_ERROR_PASSWORD", "RESULT_TYPE_ERROR_FORMAT", "RESULT_TYPE_ERROR_MEMORY", "RESULT_TYPE_ERROR_OUT_OF_RANGE", "RESULT_TYPE_ERROR_PROTECTED", "RESULT_TYPE_ERROR_UNSUPPORTED_NOTE_VERSION", "RESULT_TYPE_CANCEL", "RESULT_TYPE_ERROR_UNKNOWN", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public enum SpenPdfResultType {
    RESULT_TYPE_SUCCESS,
    RESULT_TYPE_ERROR_IO,
    RESULT_TYPE_ERROR_PASSWORD,
    RESULT_TYPE_ERROR_FORMAT,
    RESULT_TYPE_ERROR_MEMORY,
    RESULT_TYPE_ERROR_OUT_OF_RANGE,
    RESULT_TYPE_ERROR_PROTECTED,
    RESULT_TYPE_ERROR_UNSUPPORTED_NOTE_VERSION,
    RESULT_TYPE_CANCEL,
    RESULT_TYPE_ERROR_UNKNOWN;

    private static final /* synthetic */ EnumEntries $ENTRIES = AbstractC11664aa.m20951a(values());

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }
}
