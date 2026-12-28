package p225iw;

import kotlin.jvm.internal.AbstractC6405j;
import p489uw.C10473f;
import p564xv.C12122o;

/* JADX INFO: renamed from: iw.r */
/* JADX INFO: loaded from: classes2.dex */
public final class C5886r {

    /* JADX INFO: renamed from: a */
    public final C10473f f26462a;

    /* JADX INFO: renamed from: b */
    public final C12122o f26463b;

    public C5886r(C10473f name, C12122o c12122o) {
        AbstractC6405j.m14278f(name, "name");
        this.f26462a = name;
        this.f26463b = c12122o;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C5886r) {
            return AbstractC6405j.m14274b(this.f26462a, ((C5886r) obj).f26462a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f26462a.hashCode();
    }
}
