package p163g0;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.ocr.AbstractC2834b;
import p003a2.InterfaceC0039k0;
import p004a3.AbstractC0073a;
import p494v2.C10644e;
import p494v2.EnumC10649j;
import p494v2.InterfaceC10641b;

/* JADX INFO: renamed from: g0.f */
/* JADX INFO: loaded from: classes.dex */
public final class C4955f implements InterfaceC4952e, InterfaceC4957g {

    /* JADX INFO: renamed from: a */
    public final float f23481a;

    /* JADX INFO: renamed from: b */
    public final float f23482b;

    public C4955f(float f11) {
        this.f23481a = f11;
        this.f23482b = f11;
    }

    @Override // p163g0.InterfaceC4952e, p163g0.InterfaceC4957g
    /* JADX INFO: renamed from: a */
    public final float mo12384a() {
        return this.f23482b;
    }

    @Override // p163g0.InterfaceC4952e
    /* JADX INFO: renamed from: b */
    public final void mo12385b(InterfaceC10641b interfaceC10641b, int i11, int[] iArr, EnumC10649j enumC10649j, int[] iArr2) {
        int i12;
        int iMin;
        if (iArr.length == 0) {
            return;
        }
        int iMo119T = interfaceC10641b.mo119T(this.f23481a);
        boolean z9 = enumC10649j == EnumC10649j.Rtl;
        C4949d c4949d = AbstractC4961i.f23486a;
        if (z9) {
            i12 = 0;
            iMin = 0;
            for (int length = iArr.length - 1; -1 < length; length--) {
                int i13 = iArr[length];
                int iMin2 = Math.min(i12, i11 - i13);
                iArr2[length] = iMin2;
                iMin = Math.min(iMo119T, (i11 - iMin2) - i13);
                i12 = iArr2[length] + i13 + iMin;
            }
        } else {
            int length2 = iArr.length;
            int i14 = 0;
            i12 = 0;
            iMin = 0;
            int i15 = 0;
            while (i14 < length2) {
                int i16 = iArr[i14];
                int iMin3 = Math.min(i12, i11 - i16);
                iArr2[i15] = iMin3;
                int iMin4 = Math.min(iMo119T, (i11 - iMin3) - i16);
                int i17 = iArr2[i15] + i16 + iMin4;
                i14++;
                iMin = iMin4;
                i12 = i17;
                i15++;
            }
        }
        int i18 = i12 - iMin;
        if (i18 < i11) {
            int iRound = Math.round((1 + (enumC10649j != EnumC10649j.Ltr ? (-1.0f) * (-1) : -1.0f)) * ((i11 - i18) / 2.0f));
            int length3 = iArr2.length;
            for (int i19 = 0; i19 < length3; i19++) {
                iArr2[i19] = iArr2[i19] + iRound;
            }
        }
    }

    @Override // p163g0.InterfaceC4957g
    /* JADX INFO: renamed from: c */
    public final void mo12383c(int i11, InterfaceC0039k0 interfaceC0039k0, int[] iArr, int[] iArr2) {
        mo12385b(interfaceC0039k0, i11, iArr, EnumC10649j.Ltr, iArr2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4955f) || !C10644e.m19969a(this.f23481a, ((C4955f) obj).f23481a)) {
            return false;
        }
        Object obj2 = C4959h.f23485b;
        return obj2.equals(obj2);
    }

    public final int hashCode() {
        return C4959h.f23485b.hashCode() + AbstractC0073a.m151c(Float.hashCode(this.f23481a) * 31, 31, true);
    }

    public final String toString() {
        StringBuilder sbM8500q = AbstractC2834b.m8500q("", "Arrangement#spacedAligned(");
        sbM8500q.append((Object) C10644e.m19970b(this.f23481a));
        sbM8500q.append(ArcCommonLog.TAG_COMMA);
        sbM8500q.append(C4959h.f23485b);
        sbM8500q.append(')');
        return sbM8500q.toString();
    }
}
