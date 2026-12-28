package p578y9;

import java.util.HashMap;
import p476uc.InterfaceC10369d;
import vc.InterfaceC10749a;

/* JADX INFO: renamed from: y9.h0 */
/* JADX INFO: loaded from: classes.dex */
public final class C12422h0 implements InterfaceC10749a {

    /* JADX INFO: renamed from: d */
    public static final C12386f0 f46712d = new C12386f0(1);

    /* JADX INFO: renamed from: a */
    public Object f46713a;

    /* JADX INFO: renamed from: b */
    public Object f46714b;

    /* JADX INFO: renamed from: c */
    public Object f46715c;

    @Override // vc.InterfaceC10749a
    /* JADX INFO: renamed from: e */
    public /* bridge */ /* synthetic */ InterfaceC10749a mo15555e(Class cls, InterfaceC10369d interfaceC10369d) {
        ((HashMap) this.f46713a).put(cls, interfaceC10369d);
        ((HashMap) this.f46714b).remove(cls);
        return this;
    }
}
