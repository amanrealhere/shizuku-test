package p202hx;

import kotlin.jvm.internal.AbstractC6405j;
import p489uw.C10469b;

/* JADX INFO: renamed from: hx.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C5497h {

    /* JADX INFO: renamed from: a */
    public final C10469b f25275a;

    /* JADX INFO: renamed from: b */
    public final C5495f f25276b;

    public C5497h(C10469b classId, C5495f c5495f) {
        AbstractC6405j.m14278f(classId, "classId");
        this.f25275a = classId;
        this.f25276b = c5495f;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C5497h) {
            return AbstractC6405j.m14274b(this.f25275a, ((C5497h) obj).f25275a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f25275a.hashCode();
    }
}
