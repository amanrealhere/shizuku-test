package p546xa;

import android.graphics.Rect;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: xa.e */
/* JADX INFO: loaded from: classes.dex */
public final class C11972e {

    /* JADX INFO: renamed from: a */
    public final String f45526a;

    /* JADX INFO: renamed from: b */
    public final List f45527b;

    /* JADX INFO: renamed from: c */
    public final Rect f45528c;

    public C11972e(String id2, List referenceViews, Rect inset, int i11) {
        inset = (i11 & 4) != 0 ? new Rect() : inset;
        AbstractC6405j.m14278f(id2, "id");
        AbstractC6405j.m14278f(referenceViews, "referenceViews");
        AbstractC6405j.m14278f(inset, "inset");
        this.f45526a = id2;
        this.f45527b = referenceViews;
        this.f45528c = inset;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11972e)) {
            return false;
        }
        C11972e c11972e = (C11972e) obj;
        return AbstractC6405j.m14274b(this.f45526a, c11972e.f45526a) && AbstractC6405j.m14274b(this.f45527b, c11972e.f45527b) && AbstractC6405j.m14274b(this.f45528c, c11972e.f45528c);
    }

    public final int hashCode() {
        return (this.f45528c.hashCode() + AbstractC8471a.m17541b(this.f45526a.hashCode() * 31, 31, this.f45527b)) * 923521;
    }

    public final String toString() {
        return "FloatingBackgroundSlot(id=" + this.f45526a + ", referenceViews=" + this.f45527b + ", inset=" + this.f45528c + ", onShow=null, onHide=null, onBackgroundVisibilityStart=null, onBackgroundVisibilityEnd=null)";
    }
}
