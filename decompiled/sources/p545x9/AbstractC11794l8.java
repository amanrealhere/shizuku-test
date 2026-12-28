package p545x9;

import android.text.Spannable;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import p104dv.AbstractC4040a;
import p299m1.AbstractC7044d0;
import p494v2.C10651l;
import p494v2.C10652m;
import p494v2.InterfaceC10641b;

/* JADX INFO: renamed from: x9.l8 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11794l8 {
    /* JADX INFO: renamed from: a */
    public static final void m21100a(Spannable spannable, long j11, int i11, int i12) {
        if (j11 != 16) {
            spannable.setSpan(new ForegroundColorSpan(AbstractC7044d0.m15280t(j11)), i11, i12, 33);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m21101b(Spannable spannable, long j11, InterfaceC10641b interfaceC10641b, int i11, int i12) {
        long jM19980b = C10651l.m19980b(j11);
        if (C10652m.m19983a(jM19980b, 4294967296L)) {
            spannable.setSpan(new AbsoluteSizeSpan(AbstractC4040a.m11465b(interfaceC10641b.mo121Z(j11)), false), i11, i12, 33);
        } else if (C10652m.m19983a(jM19980b, 8589934592L)) {
            spannable.setSpan(new RelativeSizeSpan(C10651l.m19981c(j11)), i11, i12, 33);
        }
    }
}
