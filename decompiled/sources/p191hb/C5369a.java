package p191hb;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: renamed from: hb.a */
/* JADX INFO: loaded from: classes.dex */
public final class C5369a implements InterfaceC5372d {

    /* JADX INFO: renamed from: a */
    public final float f24897a;

    public C5369a(float f11) {
        this.f24897a = f11;
    }

    @Override // p191hb.InterfaceC5372d
    /* JADX INFO: renamed from: a */
    public final float mo12868a(RectF rectF) {
        return this.f24897a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5369a) && this.f24897a == ((C5369a) obj).f24897a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f24897a)});
    }

    public final String toString() {
        return this.f24897a + "px";
    }
}
