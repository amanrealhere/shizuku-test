package p135f1;

import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import p004a3.AbstractC0073a;
import p494v2.EnumC10649j;
import p578y9.AbstractC12378ea;

/* JADX INFO: renamed from: f1.d */
/* JADX INFO: loaded from: classes.dex */
public final class C4511d {

    /* JADX INFO: renamed from: a */
    public final float f22160a;

    /* JADX INFO: renamed from: b */
    public final float f22161b;

    public C4511d(float f11, float f12) {
        this.f22160a = f11;
        this.f22161b = f12;
    }

    /* JADX INFO: renamed from: a */
    public final long m11929a(long j11, long j12, EnumC10649j enumC10649j) {
        float f11 = (((int) (j12 >> 32)) - ((int) (j11 >> 32))) / 2.0f;
        float f12 = (((int) (j12 & SeslTokenColorPrimitives.basic_token_gray_white)) - ((int) (j11 & SeslTokenColorPrimitives.basic_token_gray_white))) / 2.0f;
        EnumC10649j enumC10649j2 = EnumC10649j.Ltr;
        float f13 = this.f22160a;
        if (enumC10649j != enumC10649j2) {
            f13 *= -1;
        }
        float f14 = 1;
        return AbstractC12378ea.m21897a(Math.round((f13 + f14) * f11), Math.round((f14 + this.f22161b) * f12));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4511d)) {
            return false;
        }
        C4511d c4511d = (C4511d) obj;
        return Float.compare(this.f22160a, c4511d.f22160a) == 0 && Float.compare(this.f22161b, c4511d.f22161b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f22161b) + (Float.hashCode(this.f22160a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BiasAlignment(horizontalBias=");
        sb2.append(this.f22160a);
        sb2.append(", verticalBias=");
        return AbstractC0073a.m165q(sb2, this.f22161b, ')');
    }
}
