package p191hb;

import android.graphics.RectF;
import java.util.Arrays;
import p257k3.AbstractC6317a;

/* JADX INFO: renamed from: hb.j */
/* JADX INFO: loaded from: classes.dex */
public final class C5378j implements InterfaceC5372d {

    /* JADX INFO: renamed from: a */
    public final float f24951a;

    public C5378j(float f11) {
        this.f24951a = f11;
    }

    @Override // p191hb.InterfaceC5372d
    /* JADX INFO: renamed from: a */
    public final float mo12868a(RectF rectF) {
        return Math.min(rectF.width(), rectF.height()) * this.f24951a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5378j) && this.f24951a == ((C5378j) obj).f24951a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f24951a)});
    }

    public final String toString() {
        return AbstractC6317a.m14169m(new StringBuilder(), (int) (this.f24951a * 100.0f), "%");
    }
}
