package p557xo;

import com.samsung.android.ocr.AbstractC2834b;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: xo.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C12048l extends AbstractC12049m {

    /* JADX INFO: renamed from: a */
    public final String f45888a;

    public C12048l(String str) {
        this.f45888a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C12048l) && AbstractC6405j.m14274b(this.f45888a, ((C12048l) obj).f45888a);
    }

    public final int hashCode() {
        return this.f45888a.hashCode();
    }

    public final String toString() {
        return AbstractC2834b.m8493j("Text(text=", this.f45888a, ")");
    }
}
