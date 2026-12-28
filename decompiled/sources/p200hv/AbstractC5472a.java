package p200hv;

import bv.InterfaceC1205a;
import java.util.Iterator;
import p578y9.AbstractC12602r1;

/* JADX INFO: renamed from: hv.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5472a implements Iterable, InterfaceC1205a {

    /* JADX INFO: renamed from: a */
    public final char f25213a;

    /* JADX INFO: renamed from: b */
    public final char f25214b;

    /* JADX INFO: renamed from: c */
    public final int f25215c = 1;

    public AbstractC5472a(char c11, char c12) {
        this.f25213a = c11;
        this.f25214b = (char) AbstractC12602r1.m22135a(c11, c12, 1);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C5473b(this.f25213a, this.f25214b, this.f25215c);
    }
}
