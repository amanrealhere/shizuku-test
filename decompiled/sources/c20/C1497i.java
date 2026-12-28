package c20;

import java.security.spec.AlgorithmParameterSpec;
import p410qz.C8783q;
import tz.AbstractC9929b;
import tz.InterfaceC9928a;
import x10.InterfaceC11602a;

/* JADX INFO: renamed from: c20.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C1497i implements AlgorithmParameterSpec {

    /* JADX INFO: renamed from: a */
    public final C8783q f6024a;

    /* JADX INFO: renamed from: b */
    public final C8783q f6025b;

    public C1497i(String str) {
        this(AbstractC9929b.m19187f(str), str.indexOf("12-512") > 0 ? InterfaceC11602a.f44919b : str.indexOf("12-256") > 0 ? InterfaceC11602a.f44918a : InterfaceC9928a.f40647o);
    }

    public C1497i(C8783q c8783q, C8783q c8783q2) {
        this.f6024a = c8783q;
        this.f6025b = c8783q2;
    }
}
