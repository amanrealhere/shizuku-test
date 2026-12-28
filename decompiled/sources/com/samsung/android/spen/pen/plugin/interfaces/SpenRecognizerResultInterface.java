package com.samsung.android.spen.pen.plugin.interfaces;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0004J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/spen/pen/plugin/interfaces/SpenRecognizerResultInterface;", "", "getResultType", "Lcom/samsung/android/spen/pen/plugin/interfaces/SpenRecognizerResultInterface$ResultType;", "ResultType", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public interface SpenRecognizerResultInterface {

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m14256d2 = {"Lcom/samsung/android/spen/pen/plugin/interfaces/SpenRecognizerResultInterface$ResultType;", "", "<init>", "(Ljava/lang/String;I)V", "DOCUMENT", "SHAPE", "UNKNOWN", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public enum ResultType {
        DOCUMENT,
        SHAPE,
        UNKNOWN;

        private static final /* synthetic */ EnumEntries $ENTRIES = AbstractC11664aa.m20951a(values());

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }
    }

    ResultType getResultType();
}
