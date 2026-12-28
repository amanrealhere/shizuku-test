package com.google.protobuf;

import androidx.datastore.preferences.protobuf.C0367i1;
import java.util.Iterator;

/* JADX INFO: renamed from: com.google.protobuf.l9 */
/* JADX INFO: loaded from: classes.dex */
public final class C1895l9 extends C0367i1 {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C1871j9 f7803c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1895l9(C1871j9 c1871j9) {
        super(1, c1871j9);
        this.f7803c = c1871j9;
    }

    @Override // androidx.datastore.preferences.protobuf.C0367i1, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new C1883k9(this.f7803c);
    }
}
