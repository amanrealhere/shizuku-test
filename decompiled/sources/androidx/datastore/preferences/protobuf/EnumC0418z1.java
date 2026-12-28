package androidx.datastore.preferences.protobuf;

import java.io.Serializable;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.z1 */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC0418z1 {
    INT(0),
    LONG(0L),
    FLOAT(Float.valueOf(0.0f)),
    DOUBLE(Double.valueOf(0.0d)),
    BOOLEAN(Boolean.FALSE),
    STRING(""),
    BYTE_STRING(C0356f.f1633c),
    ENUM(null),
    MESSAGE(null);

    private final Object defaultDefault;

    EnumC0418z1(Serializable serializable) {
        this.defaultDefault = serializable;
    }
}
