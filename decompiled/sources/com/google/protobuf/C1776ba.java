package com.google.protobuf;

import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Map;
import java.util.TreeMap;
import java.util.logging.Logger;
import je.C6146a;

/* JADX INFO: renamed from: com.google.protobuf.ba */
/* JADX INFO: loaded from: classes.dex */
public final class C1776ba implements InterfaceC1870j8 {

    /* JADX INFO: renamed from: b */
    public static final C1776ba f7465b = new C1776ba(new TreeMap());

    /* JADX INFO: renamed from: c */
    public static final C1763aa f7466c = new C1763aa();

    /* JADX INFO: renamed from: a */
    public final TreeMap f7467a;

    public C1776ba(TreeMap treeMap) {
        this.f7467a = treeMap;
    }

    /* JADX INFO: renamed from: j */
    public static C2039x9 m3946j() {
        C2039x9 c2039x9 = new C2039x9();
        c2039x9.f8247a = new TreeMap();
        return c2039x9;
    }

    @Override // com.google.protobuf.InterfaceC1882k8, com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: a */
    public final InterfaceC1870j8 mo3881a() {
        return f7465b;
    }

    @Override // com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        return true;
    }

    @Override // com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: c */
    public final void mo3947c(OutputStream outputStream) {
        Logger logger = AbstractC1993u.f8112b;
        C1981t c1981t = new C1981t(outputStream, SpenSettingSelectionInfo.FIND_TYPE_WEB);
        mo3884f(c1981t);
        if (c1981t.f8087f > 0) {
            c1981t.m4619S();
        }
    }

    @Override // com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: d */
    public final InterfaceC1858i8 mo3883d() {
        C2039x9 c2039x9M3946j = m3946j();
        c2039x9M3946j.m4748B(this);
        return c2039x9M3946j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1776ba) {
            return this.f7467a.equals(((C1776ba) obj).f7467a);
        }
        return false;
    }

    @Override // com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: f */
    public final void mo3884f(AbstractC1993u abstractC1993u) {
        TreeMap treeMap = this.f7467a;
        if (treeMap.isEmpty()) {
            return;
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            C2063z9 c2063z9 = (C2063z9) entry.getValue();
            int iIntValue = ((Integer) entry.getKey()).intValue();
            for (int i11 = 0; i11 < c2063z9.f8355a.size(); i11++) {
                abstractC1993u.mo4581L(iIntValue, ((Long) c2063z9.f8355a.get(i11)).longValue());
            }
            for (int i12 = 0; i12 < c2063z9.f8356b.size(); i12++) {
                abstractC1993u.mo4591v(iIntValue, ((Integer) c2063z9.f8356b.get(i12)).intValue());
            }
            for (int i13 = 0; i13 < c2063z9.f8357c.size(); i13++) {
                abstractC1993u.mo4593x(iIntValue, ((Long) c2063z9.f8357c.get(i13)).longValue());
            }
            for (int i14 = 0; i14 < c2063z9.f8358d.size(); i14++) {
                abstractC1993u.mo4589t(iIntValue, (ByteString) c2063z9.f8358d.get(i14));
            }
            for (int i15 = 0; i15 < c2063z9.f8359e.size(); i15++) {
                C1776ba c1776ba = (C1776ba) c2063z9.f8359e.get(i15);
                abstractC1993u.mo4578I(iIntValue, 3);
                c1776ba.mo3884f(abstractC1993u);
                abstractC1993u.mo4578I(iIntValue, 4);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final int m3948h() {
        TreeMap treeMap = this.f7467a;
        if (treeMap.isEmpty()) {
            return 0;
        }
        int i11 = 0;
        for (Map.Entry entry : treeMap.entrySet()) {
            C2063z9 c2063z9 = (C2063z9) entry.getValue();
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iM4636d = 0;
            for (int i12 = 0; i12 < c2063z9.f8358d.size(); i12++) {
                iM4636d += AbstractC1993u.m4636d(3, (ByteString) c2063z9.f8358d.get(i12)) + AbstractC1993u.m4645m(iIntValue) + AbstractC1993u.m4644l(2) + (AbstractC1993u.m4644l(1) * 2);
            }
            i11 += iM4636d;
        }
        return i11;
    }

    public final int hashCode() {
        TreeMap treeMap = this.f7467a;
        if (treeMap.isEmpty()) {
            return 0;
        }
        return treeMap.hashCode();
    }

    @Override // com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: i */
    public final C1897m mo3949i() {
        try {
            int iMo3885k = mo3885k();
            C1897m c1897m = ByteString.f7388b;
            byte[] bArr = new byte[iMo3885k];
            Logger logger = AbstractC1993u.f8112b;
            C1969s c1969s = new C1969s(0, iMo3885k, bArr);
            mo3884f(c1969s);
            c1969s.m4647b();
            return new C1897m(bArr);
        } catch (IOException e2) {
            throw new RuntimeException("Serializing to a ByteString threw an IOException (should never happen).", e2);
        }
    }

    @Override // com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: k */
    public final int mo3885k() {
        TreeMap treeMap = this.f7467a;
        if (treeMap.isEmpty()) {
            return 0;
        }
        int i11 = 0;
        for (Map.Entry entry : treeMap.entrySet()) {
            C2063z9 c2063z9 = (C2063z9) entry.getValue();
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iMo3885k = 0;
            for (int i12 = 0; i12 < c2063z9.f8355a.size(); i12++) {
                iMo3885k += AbstractC1993u.m4646n(((Long) c2063z9.f8355a.get(i12)).longValue()) + AbstractC1993u.m4644l(iIntValue);
            }
            for (int i13 = 0; i13 < c2063z9.f8356b.size(); i13++) {
                ((Integer) c2063z9.f8356b.get(i13)).getClass();
                iMo3885k += AbstractC1993u.m4644l(iIntValue) + 4;
            }
            for (int i14 = 0; i14 < c2063z9.f8357c.size(); i14++) {
                ((Long) c2063z9.f8357c.get(i14)).getClass();
                iMo3885k += AbstractC1993u.m4644l(iIntValue) + 8;
            }
            for (int i15 = 0; i15 < c2063z9.f8358d.size(); i15++) {
                iMo3885k += AbstractC1993u.m4636d(iIntValue, (ByteString) c2063z9.f8358d.get(i15));
            }
            for (int i16 = 0; i16 < c2063z9.f8359e.size(); i16++) {
                iMo3885k += ((C1776ba) c2063z9.f8359e.get(i16)).mo3885k() + (AbstractC1993u.m4644l(iIntValue) * 2);
            }
            i11 += iMo3885k;
        }
        return i11;
    }

    /* JADX INFO: renamed from: l */
    public final void m3950l(AbstractC1993u abstractC1993u) {
        TreeMap treeMap = this.f7467a;
        if (treeMap.isEmpty()) {
            return;
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            C2063z9 c2063z9 = (C2063z9) entry.getValue();
            int iIntValue = ((Integer) entry.getKey()).intValue();
            for (int i11 = 0; i11 < c2063z9.f8358d.size(); i11++) {
                abstractC1993u.mo4575F(iIntValue, (ByteString) c2063z9.f8358d.get(i11));
            }
        }
    }

    @Override // com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: p */
    public final byte[] mo3951p() {
        try {
            int iMo3885k = mo3885k();
            byte[] bArr = new byte[iMo3885k];
            Logger logger = AbstractC1993u.f8112b;
            C1969s c1969s = new C1969s(0, iMo3885k, bArr);
            mo3884f(c1969s);
            c1969s.m4647b();
            return bArr;
        } catch (IOException e2) {
            throw new RuntimeException("Serializing to a byte array threw an IOException (should never happen).", e2);
        }
    }

    @Override // com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: q */
    public final InterfaceC1858i8 mo3886q() {
        return m3946j();
    }

    public final String toString() {
        Logger logger = AbstractC1979s9.f8084a;
        C1967r9.f8048c.getClass();
        try {
            StringBuilder sb2 = new StringBuilder();
            C1967r9.m4565e(this, new C6146a(sb2));
            return sb2.toString();
        } catch (IOException e2) {
            throw new IllegalStateException(e2);
        }
    }

    @Override // com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: v */
    public final InterfaceC2026w8 mo3887v() {
        return f7466c;
    }
}
