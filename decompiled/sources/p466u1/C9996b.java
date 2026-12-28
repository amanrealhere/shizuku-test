package p466u1;

import android.view.KeyEvent;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: u1.b */
/* JADX INFO: loaded from: classes.dex */
public final class C9996b {

    /* JADX INFO: renamed from: a */
    public final KeyEvent f40905a;

    public final boolean equals(Object obj) {
        if (obj instanceof C9996b) {
            return AbstractC6405j.m14274b(this.f40905a, ((C9996b) obj).f40905a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f40905a.hashCode();
    }

    public final String toString() {
        return "KeyEvent(nativeKeyEvent=" + this.f40905a + ')';
    }
}
