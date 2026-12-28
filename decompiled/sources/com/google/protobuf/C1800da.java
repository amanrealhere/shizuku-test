package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.da */
/* JADX INFO: loaded from: classes.dex */
public final class C1800da extends AbstractC2027w9 {
    @Override // com.google.protobuf.AbstractC2027w9
    /* JADX INFO: renamed from: a */
    public final C1788ca mo3993a(Object obj) {
        AbstractC1940p6 abstractC1940p6 = (AbstractC1940p6) obj;
        C1788ca c1788ca = abstractC1940p6.unknownFields;
        if (c1788ca != C1788ca.f7482f) {
            return c1788ca;
        }
        C1788ca c1788caM3973c = C1788ca.m3973c();
        abstractC1940p6.unknownFields = c1788caM3973c;
        return c1788caM3973c;
    }

    @Override // com.google.protobuf.AbstractC2027w9
    /* JADX INFO: renamed from: c */
    public final void mo3994c(Object obj, Object obj2) {
        ((AbstractC1940p6) obj).unknownFields = (C1788ca) obj2;
    }
}
