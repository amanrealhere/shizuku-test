package com.sec.spac.shaded.google.protobuf;

import androidx.datastore.preferences.protobuf.C0371k;
import com.samsung.android.ocr.AbstractC2834b;
import p004a3.AbstractC0073a;
import p115e8.C4206c;

/* JADX INFO: renamed from: com.sec.spac.shaded.google.protobuf.f1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3448f1 implements InterfaceC3480n1 {

    /* JADX INFO: renamed from: a */
    public final AbstractC3426a f19199a;

    /* JADX INFO: renamed from: b */
    public final C3439d0 f19200b;

    public C3448f1(C3439d0 c3439d0, AbstractC3426a abstractC3426a) {
        this.f19200b = c3439d0;
        this.f19199a = abstractC3426a;
    }

    @Override // com.sec.spac.shaded.google.protobuf.InterfaceC3480n1
    /* JADX INFO: renamed from: a */
    public final void mo10492a(Object obj, Object obj2) {
        AbstractC3484o1.m10691k(this.f19200b, obj, obj2);
    }

    @Override // com.sec.spac.shaded.google.protobuf.InterfaceC3480n1
    /* JADX INFO: renamed from: b */
    public final void mo10493b(Object obj) {
        this.f19200b.getClass();
        C3429a2 c3429a2 = ((AbstractC3455h0) obj).unknownFields;
        if (c3429a2.f19163e) {
            c3429a2.f19163e = false;
        }
        AbstractC2834b.m8509z(obj);
        throw null;
    }

    @Override // com.sec.spac.shaded.google.protobuf.InterfaceC3480n1
    /* JADX INFO: renamed from: c */
    public final boolean mo10494c(Object obj) {
        AbstractC2834b.m8509z(obj);
        throw null;
    }

    @Override // com.sec.spac.shaded.google.protobuf.InterfaceC3480n1
    /* JADX INFO: renamed from: d */
    public final AbstractC3455h0 mo10495d() {
        AbstractC3426a abstractC3426a = this.f19199a;
        return abstractC3426a instanceof AbstractC3455h0 ? ((AbstractC3455h0) abstractC3426a).m10578m() : ((AbstractC3443e0) ((AbstractC3455h0) abstractC3426a).mo2151g(EnumC3451g0.NEW_BUILDER)).m10467b();
    }

    @Override // com.sec.spac.shaded.google.protobuf.InterfaceC3480n1
    /* JADX INFO: renamed from: e */
    public final boolean mo10496e(AbstractC3455h0 abstractC3455h0, AbstractC3455h0 abstractC3455h1) {
        this.f19200b.getClass();
        return abstractC3455h0.unknownFields.equals(abstractC3455h1.unknownFields);
    }

    @Override // com.sec.spac.shaded.google.protobuf.InterfaceC3480n1
    /* JADX INFO: renamed from: f */
    public final void mo10497f(Object obj, byte[] bArr, int i11, int i12, C3438d c3438d) {
        AbstractC3455h0 abstractC3455h0 = (AbstractC3455h0) obj;
        if (abstractC3455h0.unknownFields == C3429a2.f19158f) {
            abstractC3455h0.unknownFields = C3429a2.m10435c();
        }
        throw AbstractC0073a.m154f(obj);
    }

    @Override // com.sec.spac.shaded.google.protobuf.InterfaceC3480n1
    /* JADX INFO: renamed from: g */
    public final void mo10498g(Object obj, C4206c c4206c) {
        AbstractC2834b.m8509z(obj);
        throw null;
    }

    @Override // com.sec.spac.shaded.google.protobuf.InterfaceC3480n1
    /* JADX INFO: renamed from: h */
    public final int mo10499h(AbstractC3455h0 abstractC3455h0) {
        this.f19200b.getClass();
        C3429a2 c3429a2 = abstractC3455h0.unknownFields;
        int i11 = c3429a2.f19162d;
        if (i11 != -1) {
            return i11;
        }
        int iM10717b = 0;
        for (int i12 = 0; i12 < c3429a2.f19159a; i12++) {
            int i13 = c3429a2.f19160b[i12] >>> 3;
            iM10717b += AbstractC3490q.m10717b(3, (AbstractC3458i) c3429a2.f19161c[i12]) + AbstractC3490q.m10721f(i13) + AbstractC3490q.m10720e(2) + (AbstractC3490q.m10720e(1) * 2);
        }
        c3429a2.f19162d = iM10717b;
        return iM10717b;
    }

    @Override // com.sec.spac.shaded.google.protobuf.InterfaceC3480n1
    /* JADX INFO: renamed from: i */
    public final int mo10500i(AbstractC3455h0 abstractC3455h0) {
        this.f19200b.getClass();
        return abstractC3455h0.unknownFields.hashCode();
    }

    @Override // com.sec.spac.shaded.google.protobuf.InterfaceC3480n1
    /* JADX INFO: renamed from: j */
    public final void mo10501j(Object obj, C0371k c0371k, C3512w c3512w) {
        this.f19200b.getClass();
        C3439d0.m10459a(obj);
        obj.getClass();
        throw new ClassCastException();
    }
}
