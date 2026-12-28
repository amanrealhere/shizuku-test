package aw;

import cw.C3573j;
import cw.InterfaceC3574k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import p105dw.C4044d;
import p105dw.C4046f;
import p390q9.AbstractC8554e;

/* JADX INFO: renamed from: aw.z0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0863z0 {

    /* JADX INFO: renamed from: a */
    public final int f3883a;

    /* JADX INFO: renamed from: b */
    public AbstractC8554e f3884b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f3885c = new ArrayList(0);

    /* JADX INFO: renamed from: d */
    public C0863z0 f3886d;

    /* JADX INFO: renamed from: e */
    public C0863z0 f3887e;

    /* JADX INFO: renamed from: f */
    public C0855v0 f3888f;

    /* JADX INFO: renamed from: g */
    public final ArrayList f3889g;

    public C0863z0(int i11) {
        this.f3883a = i11;
        InterfaceC3574k.f19404a.getClass();
        List listM10787a = C3573j.m10787a();
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(listM10787a, 10));
        Iterator it = listM10787a.iterator();
        while (it.hasNext()) {
            ((C4044d) ((InterfaceC3574k) it.next())).getClass();
            arrayList.add(new C4046f());
        }
        this.f3889g = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C0863z0.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type kotlin.metadata.KmType");
        C0863z0 c0863z0 = (C0863z0) obj;
        if (this.f3883a != c0863z0.f3883a) {
            return false;
        }
        AbstractC8554e abstractC8554e = this.f3884b;
        if (abstractC8554e == null) {
            AbstractC6405j.m14283k("classifier");
            throw null;
        }
        AbstractC8554e abstractC8554e2 = c0863z0.f3884b;
        if (abstractC8554e2 != null) {
            return abstractC8554e.equals(abstractC8554e2) && AbstractC6405j.m14274b(this.f3885c, c0863z0.f3885c) && AbstractC6405j.m14274b(this.f3887e, c0863z0.f3887e) && AbstractC6405j.m14274b(this.f3886d, c0863z0.f3886d) && AbstractC6405j.m14274b(this.f3888f, c0863z0.f3888f) && AbstractC6405j.m14274b(this.f3889g, c0863z0.f3889g);
        }
        AbstractC6405j.m14283k("classifier");
        throw null;
    }

    public final int hashCode() {
        int i11 = this.f3883a * 31;
        AbstractC8554e abstractC8554e = this.f3884b;
        if (abstractC8554e != null) {
            return this.f3885c.hashCode() + ((abstractC8554e.hashCode() + i11) * 31);
        }
        AbstractC6405j.m14283k("classifier");
        throw null;
    }
}
