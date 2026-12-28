package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.d */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1789d implements InterfaceC1858i8 {
    /* JADX INFO: renamed from: m */
    public abstract AbstractC1789d mo3870m(AbstractC1801e abstractC1801e);

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: r */
    public InterfaceC1858i8 mo3871r(InterfaceC1870j8 interfaceC1870j8) {
        if (mo3881a().getClass().isInstance(interfaceC1870j8)) {
            return mo3870m((AbstractC1801e) interfaceC1870j8);
        }
        throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
    }
}
