package com.sec.spac.shaded.google.protobuf;

import java.io.Serializable;

/* JADX INFO: renamed from: com.sec.spac.shaded.google.protobuf.t2 */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC3505t2 {
    INT(0),
    LONG(0L),
    FLOAT(Float.valueOf(0.0f)),
    DOUBLE(Double.valueOf(0.0d)),
    BOOLEAN(Boolean.FALSE),
    STRING(""),
    BYTE_STRING(AbstractC3458i.f19210b),
    ENUM(null),
    MESSAGE(null);

    private final Object defaultDefault;

    EnumC3505t2(Serializable serializable) {
        this.defaultDefault = serializable;
    }
}
