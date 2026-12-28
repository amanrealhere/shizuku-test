package org.tensorflow.lite;

/* JADX INFO: renamed from: org.tensorflow.lite.a */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC7962a {
    FLOAT32(1),
    INT32(2),
    UINT8(3),
    INT64(4),
    STRING(5),
    BOOL(6),
    INT16(7),
    INT8(9);

    private final int value;

    EnumC7962a(int i11) {
        this.value = i11;
    }

    /* JADX INFO: renamed from: a */
    public final int m17031a() {
        switch (this) {
            case FLOAT32:
            case INT32:
                return 4;
            case UINT8:
            case INT8:
                return 1;
            case INT64:
                return 8;
            case STRING:
            case BOOL:
                return -1;
            case INT16:
                return 2;
            default:
                throw new IllegalArgumentException("DataType error: DataType " + this + " is not supported yet");
        }
    }
}
