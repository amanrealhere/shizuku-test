package p143f9;

import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import java.util.Arrays;
import p088d9.C3973c;
import p172g9.AbstractC5116s;

/* JADX INFO: renamed from: f9.p */
/* JADX INFO: loaded from: classes.dex */
public final class C4683p {

    /* JADX INFO: renamed from: a */
    public final C4669b f22913a;

    /* JADX INFO: renamed from: b */
    public final C3973c f22914b;

    public /* synthetic */ C4683p(C4669b c4669b, C3973c c3973c) {
        this.f22913a = c4669b;
        this.f22914b = c3973c;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof C4683p)) {
            C4683p c4683p = (C4683p) obj;
            if (AbstractC5116s.m12598h(this.f22913a, c4683p.f22913a) && AbstractC5116s.m12598h(this.f22914b, c4683p.f22914b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f22913a, this.f22914b});
    }

    public final String toString() {
        C4679l c4679l = new C4679l(this);
        c4679l.m12160y(this.f22913a, "key");
        c4679l.m12160y(this.f22914b, ExtensionConst.KEY_PARAM_FEATURE);
        return c4679l.toString();
    }
}
