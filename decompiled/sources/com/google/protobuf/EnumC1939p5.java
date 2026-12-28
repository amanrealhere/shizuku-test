package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.p5 */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC1939p5 {
    SCALAR(false),
    VECTOR(true),
    PACKED_VECTOR(true),
    MAP(false);

    private final boolean isList;

    EnumC1939p5(boolean z9) {
        this.isList = z9;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m4456a() {
        return this.isList;
    }
}
