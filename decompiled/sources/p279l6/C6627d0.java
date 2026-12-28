package p279l6;

import android.view.View;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.HashMap;
import p474u9.AbstractC10177l0;

/* JADX INFO: renamed from: l6.d0 */
/* JADX INFO: loaded from: classes.dex */
public final class C6627d0 {

    /* JADX INFO: renamed from: b */
    public final View f28935b;

    /* JADX INFO: renamed from: a */
    public final HashMap f28934a = new HashMap();

    /* JADX INFO: renamed from: c */
    public final ArrayList f28936c = new ArrayList();

    public C6627d0(View view) {
        this.f28935b = view;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C6627d0)) {
            return false;
        }
        C6627d0 c6627d0 = (C6627d0) obj;
        return this.f28935b == c6627d0.f28935b && this.f28934a.equals(c6627d0.f28934a);
    }

    public final int hashCode() {
        return this.f28934a.hashCode() + (this.f28935b.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sbM8500q = AbstractC2834b.m8500q("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n", "    view = ");
        sbM8500q.append(this.f28935b);
        sbM8500q.append("\n");
        String strM19441g = AbstractC10177l0.m19441g(sbM8500q.toString(), "    values:");
        HashMap map = this.f28934a;
        for (String str : map.keySet()) {
            strM19441g = strM19441g + "    " + str + ": " + map.get(str) + "\n";
        }
        return strM19441g;
    }
}
