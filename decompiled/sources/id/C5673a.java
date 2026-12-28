package id;

import p172g9.AbstractC5116s;

/* JADX INFO: renamed from: id.a */
/* JADX INFO: loaded from: classes.dex */
public final class C5673a extends Exception {

    /* JADX INFO: renamed from: a */
    public final int f25801a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5673a(String str, int i11) {
        super(str);
        AbstractC5116s.m12594d(str, "Provided message must not be empty.");
        this.f25801a = i11;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5673a(int i11, Exception exc, String str) {
        super(str, exc);
        AbstractC5116s.m12594d(str, "Provided message must not be empty.");
        this.f25801a = i11;
    }
}
