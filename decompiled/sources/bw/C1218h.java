package bw;

import a50.AbstractC0117d;
import kotlin.jvm.internal.AbstractC6405j;
import rw.C9240b;

/* JADX INFO: renamed from: bw.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C1218h {

    /* JADX INFO: renamed from: a */
    public final int f5114a;

    /* JADX INFO: renamed from: b */
    public final int f5115b;

    /* JADX INFO: renamed from: c */
    public final int f5116c;

    public C1218h(int i11, int i12, int i13) {
        this.f5114a = i11;
        this.f5115b = i12;
        this.f5116c = i13;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1218h(AbstractC0117d field, int i11) {
        this(field.f303a, field.f304b, i11);
        AbstractC6405j.m14278f(field, "field");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1218h(C9240b field) {
        this(field, 1);
        AbstractC6405j.m14278f(field, "field");
    }
}
