package p474u9;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import p157fv.AbstractC4891a;
import p157fv.AbstractC4894d;
import p200hv.C5479h;

/* JADX INFO: renamed from: u9.w8 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10298w8 {
    /* JADX INFO: renamed from: a */
    public static final String m19556a(Number number, Number number2) {
        return "Random range is empty: [" + number + ArcCommonLog.TAG_COMMA + number2 + ").";
    }

    /* JADX INFO: renamed from: b */
    public static final int m19557b(C5479h c5479h) {
        AbstractC4891a abstractC4891a = AbstractC4894d.f23327a;
        int i11 = c5479h.f25222a;
        if (c5479h.isEmpty()) {
            throw new IllegalArgumentException("Cannot get random in empty range: " + c5479h);
        }
        int i12 = c5479h.f25223b;
        if (i12 < Integer.MAX_VALUE) {
            return AbstractC4894d.f23327a.mo12352c(i11, i12 + 1);
        }
        if (i11 <= Integer.MIN_VALUE) {
            return AbstractC4894d.f23327a.mo12348b();
        }
        return AbstractC4894d.f23327a.mo12352c(i11 - 1, i12) + 1;
    }
}
