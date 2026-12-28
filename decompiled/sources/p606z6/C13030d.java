package p606z6;

import android.net.Uri;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: z6.d */
/* JADX INFO: loaded from: classes.dex */
public final class C13030d {

    /* JADX INFO: renamed from: a */
    public final Uri f48160a;

    /* JADX INFO: renamed from: b */
    public final boolean f48161b;

    public C13030d(boolean z9, Uri uri) {
        this.f48160a = uri;
        this.f48161b = z9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C13030d.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type androidx.work.Constraints.ContentUriTrigger");
        C13030d c13030d = (C13030d) obj;
        return AbstractC6405j.m14274b(this.f48160a, c13030d.f48160a) && this.f48161b == c13030d.f48161b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f48161b) + (this.f48160a.hashCode() * 31);
    }
}
