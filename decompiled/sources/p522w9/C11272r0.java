package p522w9;

import java.io.Serializable;
import java.util.HashMap;
import p476uc.InterfaceC10369d;
import vc.InterfaceC10749a;

/* JADX INFO: renamed from: w9.r0 */
/* JADX INFO: loaded from: classes.dex */
public final class C11272r0 implements InterfaceC10749a {

    /* JADX INFO: renamed from: d */
    public static final C11234p0 f44137d = new C11234p0(1);

    /* JADX INFO: renamed from: a */
    public Object f44138a;

    /* JADX INFO: renamed from: b */
    public Serializable f44139b;

    /* JADX INFO: renamed from: c */
    public Object f44140c;

    @Override // vc.InterfaceC10749a
    /* JADX INFO: renamed from: e */
    public /* bridge */ /* synthetic */ InterfaceC10749a mo15555e(Class cls, InterfaceC10369d interfaceC10369d) {
        ((HashMap) this.f44138a).put(cls, interfaceC10369d);
        ((HashMap) this.f44139b).remove(cls);
        return this;
    }
}
