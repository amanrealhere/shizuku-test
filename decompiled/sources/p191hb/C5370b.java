package p191hb;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: renamed from: hb.b */
/* JADX INFO: loaded from: classes.dex */
public final class C5370b implements InterfaceC5372d {

    /* JADX INFO: renamed from: a */
    public final InterfaceC5372d f24898a;

    /* JADX INFO: renamed from: b */
    public final float f24899b;

    public C5370b(float f11, InterfaceC5372d interfaceC5372d) {
        while (interfaceC5372d instanceof C5370b) {
            interfaceC5372d = ((C5370b) interfaceC5372d).f24898a;
            f11 += ((C5370b) interfaceC5372d).f24899b;
        }
        this.f24898a = interfaceC5372d;
        this.f24899b = f11;
    }

    @Override // p191hb.InterfaceC5372d
    /* JADX INFO: renamed from: a */
    public final float mo12868a(RectF rectF) {
        return Math.max(0.0f, this.f24898a.mo12868a(rectF) + this.f24899b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5370b)) {
            return false;
        }
        C5370b c5370b = (C5370b) obj;
        return this.f24898a.equals(c5370b.f24898a) && this.f24899b == c5370b.f24899b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f24898a, Float.valueOf(this.f24899b)});
    }
}
