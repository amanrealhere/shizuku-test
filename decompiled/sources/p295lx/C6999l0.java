package p295lx;

import java.util.ArrayDeque;
import kotlin.jvm.internal.AbstractC6405j;
import mx.C7397e;
import mx.C7398f;
import mx.InterfaceC7394b;
import p360ox.InterfaceC8062d;
import p490ux.AbstractC10488k;
import p490ux.C10485h;

/* JADX INFO: renamed from: lx.l0 */
/* JADX INFO: loaded from: classes2.dex */
public class C6999l0 {

    /* JADX INFO: renamed from: a */
    public final boolean f30084a;

    /* JADX INFO: renamed from: b */
    public final boolean f30085b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC7394b f30086c;

    /* JADX INFO: renamed from: d */
    public final C7397e f30087d;

    /* JADX INFO: renamed from: e */
    public final C7398f f30088e;

    /* JADX INFO: renamed from: f */
    public int f30089f;

    /* JADX INFO: renamed from: g */
    public ArrayDeque f30090g;

    /* JADX INFO: renamed from: h */
    public C10485h f30091h;

    public C6999l0(boolean z9, boolean z11, InterfaceC7394b typeSystemContext, C7397e kotlinTypePreparator, C7398f kotlinTypeRefiner) {
        AbstractC6405j.m14278f(typeSystemContext, "typeSystemContext");
        AbstractC6405j.m14278f(kotlinTypePreparator, "kotlinTypePreparator");
        AbstractC6405j.m14278f(kotlinTypeRefiner, "kotlinTypeRefiner");
        this.f30084a = z9;
        this.f30085b = z11;
        this.f30086c = typeSystemContext;
        this.f30087d = kotlinTypePreparator;
        this.f30088e = kotlinTypeRefiner;
    }

    /* JADX INFO: renamed from: a */
    public final void m15204a() {
        ArrayDeque arrayDeque = this.f30090g;
        AbstractC6405j.m14275c(arrayDeque);
        arrayDeque.clear();
        C10485h c10485h = this.f30091h;
        AbstractC6405j.m14275c(c10485h);
        c10485h.clear();
    }

    /* JADX INFO: renamed from: b */
    public boolean m15205b(InterfaceC8062d subType, InterfaceC8062d interfaceC8062d) {
        AbstractC6405j.m14278f(subType, "subType");
        return true;
    }

    /* JADX INFO: renamed from: c */
    public final void m15206c() {
        if (this.f30090g == null) {
            this.f30090g = new ArrayDeque(4);
        }
        if (this.f30091h == null) {
            int i11 = C10485h.f41940c;
            this.f30091h = AbstractC10488k.m19784e();
        }
    }

    /* JADX INFO: renamed from: d */
    public final AbstractC6978b1 m15207d(InterfaceC8062d type) {
        AbstractC6405j.m14278f(type, "type");
        return this.f30087d.m15878a(type);
    }

    /* JADX INFO: renamed from: e */
    public final AbstractC7022x m15208e(InterfaceC8062d type) {
        AbstractC6405j.m14278f(type, "type");
        this.f30088e.getClass();
        return (AbstractC7022x) type;
    }
}
