package p003a2;

import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import p042c2.InterfaceC1418c1;
import p494v2.C10646g;
import p494v2.EnumC10649j;
import p578y9.AbstractC12378ea;

/* JADX INFO: renamed from: a2.r0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0053r0 {

    /* JADX INFO: renamed from: a */
    public boolean f102a;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final void m126a(AbstractC0053r0 abstractC0053r0, AbstractC0055s0 abstractC0055s0) {
        abstractC0053r0.getClass();
        if (abstractC0055s0 instanceof InterfaceC1418c1) {
            ((InterfaceC1418c1) abstractC0055s0).mo3105O(abstractC0053r0.f102a);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m127d(AbstractC0053r0 abstractC0053r0, AbstractC0055s0 abstractC0055s0, int i11, int i12) {
        abstractC0053r0.getClass();
        long jM21897a = AbstractC12378ea.m21897a(i11, i12);
        m126a(abstractC0053r0, abstractC0055s0);
        abstractC0055s0.mo108a0(C10646g.m19973c(jM21897a, abstractC0055s0.f108e), 0.0f, null);
    }

    /* JADX INFO: renamed from: e */
    public static void m128e(AbstractC0053r0 abstractC0053r0, AbstractC0055s0 abstractC0055s0, long j11) {
        abstractC0053r0.getClass();
        m126a(abstractC0053r0, abstractC0055s0);
        abstractC0055s0.mo108a0(C10646g.m19973c(j11, abstractC0055s0.f108e), 0.0f, null);
    }

    /* JADX INFO: renamed from: f */
    public static void m129f(AbstractC0053r0 abstractC0053r0, AbstractC0055s0 abstractC0055s0, int i11, int i12) {
        long jM21897a = AbstractC12378ea.m21897a(i11, i12);
        if (abstractC0053r0.mo80b() == EnumC10649j.Ltr || abstractC0053r0.mo81c() == 0) {
            m126a(abstractC0053r0, abstractC0055s0);
            abstractC0055s0.mo108a0(C10646g.m19973c(jM21897a, abstractC0055s0.f108e), 0.0f, null);
        } else {
            long jM21897a2 = AbstractC12378ea.m21897a((abstractC0053r0.mo81c() - abstractC0055s0.f104a) - ((int) (jM21897a >> 32)), (int) (jM21897a & SeslTokenColorPrimitives.basic_token_gray_white));
            m126a(abstractC0053r0, abstractC0055s0);
            abstractC0055s0.mo108a0(C10646g.m19973c(jM21897a2, abstractC0055s0.f108e), 0.0f, null);
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m130g(AbstractC0053r0 abstractC0053r0, AbstractC0055s0 abstractC0055s0, int i11, int i12) {
        int i13 = AbstractC0059u0.f116b;
        C0057t0 c0057t0 = C0057t0.f111c;
        long jM21897a = AbstractC12378ea.m21897a(i11, i12);
        if (abstractC0053r0.mo80b() == EnumC10649j.Ltr || abstractC0053r0.mo81c() == 0) {
            m126a(abstractC0053r0, abstractC0055s0);
            abstractC0055s0.mo108a0(C10646g.m19973c(jM21897a, abstractC0055s0.f108e), 0.0f, c0057t0);
        } else {
            long jM21897a2 = AbstractC12378ea.m21897a((abstractC0053r0.mo81c() - abstractC0055s0.f104a) - ((int) (jM21897a >> 32)), (int) (jM21897a & SeslTokenColorPrimitives.basic_token_gray_white));
            m126a(abstractC0053r0, abstractC0055s0);
            abstractC0055s0.mo108a0(C10646g.m19973c(jM21897a2, abstractC0055s0.f108e), 0.0f, c0057t0);
        }
    }

    /* JADX INFO: renamed from: b */
    public abstract EnumC10649j mo80b();

    /* JADX INFO: renamed from: c */
    public abstract int mo81c();
}
