package p201hw;

import aq.C0726b0;
import java.util.Iterator;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import p083d4.C3903p0;
import p106dy.C4075x;
import p158fw.AbstractC4897c;
import p271kx.C6450j;
import p271kx.C6452l;
import p294lw.InterfaceC6968b;
import p358ov.AbstractC8046p;
import p484uq.C10397c;
import p489uw.C10470c;
import p489uw.C10473f;
import p534wx.AbstractC11564l;
import p534wx.C11557e;
import p534wx.C11558f;
import p534wx.C11569q;
import p534wx.InterfaceC11562j;
import p545x9.AbstractC11699d9;
import p564xv.C12111e;
import sv.InterfaceC9536b;
import sv.InterfaceC9542h;

/* JADX INFO: renamed from: hw.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C5482c implements InterfaceC9542h {

    /* JADX INFO: renamed from: a */
    public final C0726b0 f25256a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC6968b f25257b;

    /* JADX INFO: renamed from: c */
    public final boolean f25258c;

    /* JADX INFO: renamed from: d */
    public final C6450j f25259d;

    public C5482c(C0726b0 c11, InterfaceC6968b annotationOwner, boolean z9) {
        AbstractC6405j.m14278f(c11, "c");
        AbstractC6405j.m14278f(annotationOwner, "annotationOwner");
        this.f25256a = c11;
        this.f25257b = annotationOwner;
        this.f25258c = z9;
        this.f25259d = ((C6452l) ((C5480a) c11.f3519b).f25230a).m14339c(new C4075x(5, this));
    }

    @Override // sv.InterfaceC9542h
    public final boolean isEmpty() {
        return this.f25257b.getAnnotations().isEmpty();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        InterfaceC6968b interfaceC6968b = this.f25257b;
        C11569q c11569qM20817j = AbstractC11564l.m20817j(AbstractC7332o.m15765x(interfaceC6968b.getAnnotations()), this.f25259d);
        C10473f c10473f = AbstractC4897c.f23336a;
        return new C11557e(new C11558f(AbstractC11564l.m20813f(AbstractC7329l.m15687d(new InterfaceC11562j[]{c11569qM20817j, new C3903p0(5, AbstractC4897c.m12359a(AbstractC8046p.f34074m, interfaceC6968b, this.f25256a))})), false, new C10397c(10)));
    }

    @Override // sv.InterfaceC9542h
    /* JADX INFO: renamed from: n */
    public final /* bridge */ boolean mo13018n(C10470c c10470c) {
        return AbstractC11699d9.m20980b(this, c10470c);
    }

    @Override // sv.InterfaceC9542h
    /* JADX INFO: renamed from: u */
    public final InterfaceC9536b mo13019u(C10470c fqName) {
        InterfaceC9536b interfaceC9536b;
        AbstractC6405j.m14278f(fqName, "fqName");
        InterfaceC6968b interfaceC6968b = this.f25257b;
        C12111e c12111eMo15116a = interfaceC6968b.mo15116a(fqName);
        if (c12111eMo15116a != null && (interfaceC9536b = (InterfaceC9536b) this.f25259d.invoke(c12111eMo15116a)) != null) {
            return interfaceC9536b;
        }
        C10473f c10473f = AbstractC4897c.f23336a;
        return AbstractC4897c.m12359a(fqName, interfaceC6968b, this.f25256a);
    }
}
