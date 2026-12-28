package androidx.datastore.preferences.protobuf;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import p257k3.AbstractC6317a;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.e */
/* JADX INFO: loaded from: classes.dex */
public final class C0353e extends C0356f {

    /* JADX INFO: renamed from: e */
    public final int f1627e;

    /* JADX INFO: renamed from: f */
    public final int f1628f;

    public C0353e(int i11, int i12, byte[] bArr) {
        super(bArr);
        C0356f.m953f(i11, i11 + i12, bArr.length);
        this.f1627e = i11;
        this.f1628f = i12;
    }

    @Override // androidx.datastore.preferences.protobuf.C0356f
    /* JADX INFO: renamed from: e */
    public final byte mo914e(int i11) {
        int i12 = this.f1628f;
        if (((i12 - (i11 + 1)) | i11) >= 0) {
            return this.f1636b[this.f1627e + i11];
        }
        if (i11 < 0) {
            throw new ArrayIndexOutOfBoundsException(AbstractC8471a.m17545f(i11, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(AbstractC6317a.m14163g(i11, i12, "Index > length: ", ArcCommonLog.TAG_COMMA));
    }

    @Override // androidx.datastore.preferences.protobuf.C0356f
    /* JADX INFO: renamed from: j */
    public final void mo915j(int i11, byte[] bArr) {
        System.arraycopy(this.f1636b, this.f1627e, bArr, 0, i11);
    }

    @Override // androidx.datastore.preferences.protobuf.C0356f
    /* JADX INFO: renamed from: k */
    public final int mo916k() {
        return this.f1627e;
    }

    @Override // androidx.datastore.preferences.protobuf.C0356f
    /* JADX INFO: renamed from: l */
    public final byte mo917l(int i11) {
        return this.f1636b[this.f1627e + i11];
    }

    @Override // androidx.datastore.preferences.protobuf.C0356f
    public final int size() {
        return this.f1628f;
    }
}
