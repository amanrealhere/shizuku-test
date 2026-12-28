package com.samsung.android.sdk.scs.p071ai.language.spac.image.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes2.dex */
final class SpacValues {
    private SpacValues() {
    }

    public static <T> List<T> list(List<? extends T> list) {
        return list == null ? Collections.EMPTY_LIST : Collections.unmodifiableList(new ArrayList(list));
    }

    public static Map<String, Object> map(Map<String, ?> map) {
        return map == null ? Collections.EMPTY_MAP : Collections.unmodifiableMap(new LinkedHashMap(map));
    }

    public static <T> T required(T t5, String str) {
        if (t5 != null) {
            return t5;
        }
        throw new IllegalStateException(AbstractC10177l0.m19441g(str, " is required"));
    }

    public static String requiredText(String str, String str2) {
        if (str == null || str.isEmpty()) {
            throw new IllegalStateException(AbstractC10177l0.m19441g(str2, " is required"));
        }
        return str;
    }
}
