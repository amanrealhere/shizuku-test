package p003a2;

import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import kotlin.jvm.functions.Function1;
import p494v2.C10640a;
import p494v2.C10648i;
import p522w9.AbstractC11346v1;
import p578y9.AbstractC12378ea;
import p578y9.AbstractC12396fa;

/* JADX INFO: renamed from: a2.s0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0055s0 {

    /* JADX INFO: renamed from: a */
    public int f104a;

    /* JADX INFO: renamed from: b */
    public int f105b;

    /* JADX INFO: renamed from: c */
    public long f106c = AbstractC12396fa.m21909a(0, 0);

    /* JADX INFO: renamed from: d */
    public long f107d = AbstractC0059u0.f115a;

    /* JADX INFO: renamed from: e */
    public long f108e = 0;

    /* JADX INFO: renamed from: B */
    public Object mo89B() {
        return null;
    }

    /* JADX INFO: renamed from: S */
    public abstract int mo107S(C0040l c0040l);

    /* JADX INFO: renamed from: W */
    public final int m132W() {
        return (int) (this.f106c >> 32);
    }

    /* JADX INFO: renamed from: Y */
    public final void m133Y() {
        this.f104a = AbstractC11346v1.m20596c((int) (this.f106c >> 32), C10640a.m19967j(this.f107d), C10640a.m19965h(this.f107d));
        int iM20596c = AbstractC11346v1.m20596c((int) (this.f106c & SeslTokenColorPrimitives.basic_token_gray_white), C10640a.m19966i(this.f107d), C10640a.m19964g(this.f107d));
        this.f105b = iM20596c;
        int i11 = this.f104a;
        long j11 = this.f106c;
        this.f108e = AbstractC12378ea.m21897a((i11 - ((int) (j11 >> 32))) / 2, (iM20596c - ((int) (j11 & SeslTokenColorPrimitives.basic_token_gray_white))) / 2);
    }

    /* JADX INFO: renamed from: a0 */
    public abstract void mo108a0(long j11, float f11, Function1 function1);

    /* JADX INFO: renamed from: b0 */
    public final void m134b0(long j11) {
        if (C10648i.m19975a(this.f106c, j11)) {
            return;
        }
        this.f106c = j11;
        m133Y();
    }

    /* JADX INFO: renamed from: c0 */
    public final void m135c0(long j11) {
        if (C10640a.m19959b(this.f107d, j11)) {
            return;
        }
        this.f107d = j11;
        m133Y();
    }
}
