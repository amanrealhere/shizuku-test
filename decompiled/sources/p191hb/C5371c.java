package p191hb;

import android.graphics.RectF;
import java.util.Arrays;
import p545x9.AbstractC11660a6;

/* JADX INFO: renamed from: hb.c */
/* JADX INFO: loaded from: classes.dex */
public final class C5371c implements InterfaceC5372d {

    /* JADX INFO: renamed from: a */
    public final float f24900a;

    public C5371c(float f11) {
        this.f24900a = f11;
    }

    @Override // p191hb.InterfaceC5372d
    /* JADX INFO: renamed from: a */
    public final float mo12868a(RectF rectF) {
        return AbstractC11660a6.m20946a(this.f24900a, 0.0f, Math.min(rectF.width() / 2.0f, rectF.height() / 2.0f));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5371c) && this.f24900a == ((C5371c) obj).f24900a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f24900a)});
    }
}
