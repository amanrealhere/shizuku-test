package f00;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.C8737a1;
import p410qz.C8783q;
import p410qz.InterfaceC8753g;

/* JADX INFO: renamed from: f00.d0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4474d0 extends AbstractC8774n {

    /* JADX INFO: renamed from: a */
    public C8783q f22016a;

    /* JADX INFO: renamed from: b */
    public InterfaceC8753g f22017b;

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        return new C8737a1(this.f22016a, this.f22017b);
    }

    public final String toString() {
        return "PolicyQualifierInfo[" + this.f22016a + ArcCommonLog.TAG_COMMA + this.f22017b + "]";
    }
}
