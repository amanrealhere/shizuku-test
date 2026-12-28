package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.v9 */
/* JADX INFO: loaded from: classes.dex */
public final class C2015v9 extends RuntimeException {
    public C2015v9() {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }

    /* JADX INFO: renamed from: a */
    public final C1760a7 m4713a() {
        return new C1760a7(getMessage());
    }
}
