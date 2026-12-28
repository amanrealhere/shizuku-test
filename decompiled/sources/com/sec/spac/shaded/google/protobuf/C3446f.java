package com.sec.spac.shaded.google.protobuf;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import p474u9.AbstractC10177l0;

/* JADX INFO: renamed from: com.sec.spac.shaded.google.protobuf.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C3446f extends AbstractC3450g {

    /* JADX INFO: renamed from: d */
    public final byte[] f19195d;

    /* JADX INFO: renamed from: e */
    public final int f19196e;

    /* JADX INFO: renamed from: f */
    public final int f19197f;

    public C3446f(int i11, int i12, byte[] bArr) {
        AbstractC3458i.m10581f(i11, i11 + i12, bArr.length);
        this.f19195d = bArr;
        this.f19196e = i11;
        this.f19197f = i12;
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3458i
    /* JADX INFO: renamed from: k */
    public final void mo10524k(int i11, byte[] bArr) {
        System.arraycopy(this.f19195d, this.f19196e, bArr, 0, i11);
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3458i
    /* JADX INFO: renamed from: l */
    public final boolean mo10525l(AbstractC3458i abstractC3458i) {
        if (!(abstractC3458i instanceof C3454h) && !(abstractC3458i instanceof C3446f)) {
            return abstractC3458i.mo10525l(this);
        }
        int size = abstractC3458i.size();
        int i11 = this.f19197f;
        if (i11 > size) {
            throw new IllegalArgumentException("Length too large: " + i11 + i11);
        }
        if (i11 > abstractC3458i.size()) {
            StringBuilder sbM19444j = AbstractC10177l0.m19444j(i11, "Ran off end of other: 0, ", ArcCommonLog.TAG_COMMA);
            sbM19444j.append(abstractC3458i.size());
            throw new IllegalArgumentException(sbM19444j.toString());
        }
        boolean z9 = abstractC3458i instanceof C3454h;
        byte[] bArr = this.f19195d;
        int i12 = this.f19196e;
        if (z9) {
            return AbstractC3458i.m10580e(bArr, i12, 0, ((C3454h) abstractC3458i).f19208d, i11);
        }
        if (!(abstractC3458i instanceof C3446f)) {
            return abstractC3458i.mo10529t(0, i11).equals(mo10529t(i12, i11 + i12));
        }
        C3446f c3446f = (C3446f) abstractC3458i;
        return AbstractC3458i.m10580e(bArr, i12, c3446f.f19196e, c3446f.f19195d, i11);
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3458i
    /* JADX INFO: renamed from: q */
    public final byte mo10526q(int i11) {
        return this.f19195d[this.f19196e + i11];
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3458i
    /* JADX INFO: renamed from: r */
    public final C3462j mo10527r() {
        return AbstractC3474m.m10642f(this.f19195d, this.f19196e, this.f19197f, true);
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3458i
    /* JADX INFO: renamed from: s */
    public final int mo10528s(int i11, int i12) {
        return AbstractC3487p0.m10716b(this.f19195d, i11, this.f19196e, i12);
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3458i
    public final int size() {
        return this.f19197f;
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3458i
    /* JADX INFO: renamed from: t */
    public final AbstractC3450g mo10529t(int i11, int i12) {
        int iM10581f = AbstractC3458i.m10581f(i11, i12, this.f19197f);
        return iM10581f == 0 ? AbstractC3458i.f19210b : new C3446f(this.f19196e + i11, iM10581f, this.f19195d);
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3458i
    /* JADX INFO: renamed from: w */
    public final void mo10530w(AbstractC3490q abstractC3490q) {
        abstractC3490q.mo10674t(this.f19196e, this.f19197f, this.f19195d);
    }
}
