package com.sec.spac.shaded.google.protobuf;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import java.util.Arrays;
import p257k3.AbstractC6317a;

/* JADX INFO: renamed from: com.sec.spac.shaded.google.protobuf.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C3454h extends AbstractC3450g {

    /* JADX INFO: renamed from: d */
    public final byte[] f19208d;

    public C3454h(byte[] bArr) {
        bArr.getClass();
        this.f19208d = bArr;
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3458i
    /* JADX INFO: renamed from: k */
    public final void mo10524k(int i11, byte[] bArr) {
        System.arraycopy(this.f19208d, 0, bArr, 0, i11);
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3458i
    /* JADX INFO: renamed from: l */
    public final boolean mo10525l(AbstractC3458i abstractC3458i) {
        boolean z9 = abstractC3458i instanceof C3454h;
        byte[] bArr = this.f19208d;
        if (z9) {
            return Arrays.equals(bArr, ((C3454h) abstractC3458i).f19208d);
        }
        if (!(abstractC3458i instanceof C3446f)) {
            return abstractC3458i.mo10525l(this);
        }
        int length = bArr.length;
        C3446f c3446f = (C3446f) abstractC3458i;
        int i11 = c3446f.f19197f;
        if (length > i11) {
            throw new IllegalArgumentException("Length too large: " + length + bArr.length);
        }
        if (length > i11) {
            throw new IllegalArgumentException(AbstractC6317a.m14163g(length, i11, "Ran off end of other: 0, ", ArcCommonLog.TAG_COMMA));
        }
        if (abstractC3458i instanceof C3454h) {
            return AbstractC3458i.m10580e(bArr, 0, 0, ((C3454h) abstractC3458i).f19208d, length);
        }
        return AbstractC3458i.m10580e(bArr, 0, c3446f.f19196e, c3446f.f19195d, length);
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3458i
    /* JADX INFO: renamed from: q */
    public final byte mo10526q(int i11) {
        return this.f19208d[i11];
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3458i
    /* JADX INFO: renamed from: r */
    public final C3462j mo10527r() {
        byte[] bArr = this.f19208d;
        return AbstractC3474m.m10642f(bArr, 0, bArr.length, true);
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3458i
    /* JADX INFO: renamed from: s */
    public final int mo10528s(int i11, int i12) {
        return AbstractC3487p0.m10716b(this.f19208d, i11, 0, i12);
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3458i
    public final int size() {
        return this.f19208d.length;
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3458i
    /* JADX INFO: renamed from: t */
    public final AbstractC3450g mo10529t(int i11, int i12) {
        byte[] bArr = this.f19208d;
        int iM10581f = AbstractC3458i.m10581f(0, i12, bArr.length);
        return iM10581f == 0 ? AbstractC3458i.f19210b : new C3446f(0, iM10581f, bArr);
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3458i
    /* JADX INFO: renamed from: w */
    public final void mo10530w(AbstractC3490q abstractC3490q) {
        byte[] bArr = this.f19208d;
        abstractC3490q.mo10674t(0, bArr.length, bArr);
    }
}
