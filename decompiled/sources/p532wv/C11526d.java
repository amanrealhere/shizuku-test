package p532wv;

import java.util.ArrayList;
import kotlin.jvm.internal.AbstractC6405j;
import p202hx.InterfaceC5504o;
import p294lw.InterfaceC6969c;
import p432rv.InterfaceC9190d;
import p432rv.InterfaceC9196f;
import p564xv.AbstractC12126s;

/* JADX INFO: renamed from: wv.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C11526d implements InterfaceC5504o {

    /* JADX INFO: renamed from: a */
    public static final C11526d f44559a = new C11526d();

    /* JADX INFO: renamed from: b */
    public static final C11526d f44560b = new C11526d();

    @Override // p202hx.InterfaceC5504o
    /* JADX INFO: renamed from: a */
    public void mo13028a(InterfaceC9190d descriptor) {
        AbstractC6405j.m14278f(descriptor, "descriptor");
        throw new IllegalStateException("Cannot infer visibility for " + descriptor);
    }

    /* JADX INFO: renamed from: b */
    public C11528f m20734b(InterfaceC6969c javaElement) {
        AbstractC6405j.m14278f(javaElement, "javaElement");
        return new C11528f((AbstractC12126s) javaElement);
    }

    @Override // p202hx.InterfaceC5504o
    /* JADX INFO: renamed from: c */
    public void mo13030c(InterfaceC9196f interfaceC9196f, ArrayList arrayList) {
        throw new IllegalStateException("Incomplete hierarchy for class " + interfaceC9196f.getName() + ", unresolved classes " + arrayList);
    }
}
