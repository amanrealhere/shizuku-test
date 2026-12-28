package com.samsung.android.sdk.scs.p071ai.language.spac.completions;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class SpacValues {
    private SpacValues() {
    }

    public static Map<String, Object> map(Map<String, ?> map) {
        return map == null ? Collections.EMPTY_MAP : Collections.unmodifiableMap(new LinkedHashMap(map));
    }
}
