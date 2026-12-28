package p467u2;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import java.util.ArrayList;
import p578y9.AbstractC12649tc;

/* JADX INFO: renamed from: u2.h */
/* JADX INFO: loaded from: classes.dex */
public final class C10007h {

    /* JADX INFO: renamed from: b */
    public static final C10007h f40941b = new C10007h(0);

    /* JADX INFO: renamed from: c */
    public static final C10007h f40942c = new C10007h(1);

    /* JADX INFO: renamed from: a */
    public final int f40943a;

    public C10007h(int i11) {
        this.f40943a = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C10007h) {
            return this.f40943a == ((C10007h) obj).f40943a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f40943a;
    }

    public final String toString() {
        int i11 = this.f40943a;
        if (i11 == 0) {
            return "TextDecoration.None";
        }
        ArrayList arrayList = new ArrayList();
        if ((i11 & 1) != 0) {
            arrayList.add("Underline");
        }
        if ((i11 & 2) != 0) {
            arrayList.add("LineThrough");
        }
        if (arrayList.size() == 1) {
            return "TextDecoration." + ((String) arrayList.get(0));
        }
        return "TextDecoration[" + AbstractC12649tc.m22168a(ArcCommonLog.TAG_COMMA, arrayList) + ']';
    }
}
