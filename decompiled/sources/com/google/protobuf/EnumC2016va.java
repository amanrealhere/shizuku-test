package com.google.protobuf;

import java.io.Serializable;

/* JADX INFO: renamed from: com.google.protobuf.va */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC2016va {
    INT(0),
    LONG(0L),
    FLOAT(Float.valueOf(0.0f)),
    DOUBLE(Double.valueOf(0.0d)),
    BOOLEAN(Boolean.FALSE),
    STRING(""),
    BYTE_STRING(ByteString.f7388b),
    ENUM(null),
    MESSAGE(null);

    private final Object defaultDefault;

    EnumC2016va(Serializable serializable) {
        this.defaultDefault = serializable;
    }
}
