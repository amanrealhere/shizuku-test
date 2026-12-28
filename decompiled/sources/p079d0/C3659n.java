package p079d0;

import a10.C0009b;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6406k;
import p042c2.C1439j0;
import p274l1.AbstractC6516a;
import p274l1.C6521f;
import p299m1.AbstractC7044d0;
import p299m1.C7056j0;
import p306m8.C7238b;
import p333o1.C7763b;
import p333o1.C7768g;
import p333o1.InterfaceC7765d;
import p474u9.AbstractC10073b6;

/* JADX INFO: renamed from: d0.n */
/* JADX INFO: loaded from: classes.dex */
public final class C3659n extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ long f19690H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ C7768g f19691L;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f19692b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC7044d0 f19693c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ long f19694d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ float f19695e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ float f19696f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ long f19697s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3659n(boolean z9, C7056j0 c7056j0, long j11, float f11, float f12, long j12, long j13, C7768g c7768g) {
        super(1);
        this.f19692b = z9;
        this.f19693c = c7056j0;
        this.f19694d = j11;
        this.f19695e = f11;
        this.f19696f = f12;
        this.f19697s = j12;
        this.f19690H = j13;
        this.f19691L = c7768g;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C1439j0 c1439j0 = (C1439j0) obj;
        c1439j0.m3203a();
        C7763b c7763b = c1439j0.f5805a;
        if (this.f19692b) {
            InterfaceC7765d.m16450e0(c1439j0, this.f19693c, 0L, 0L, this.f19694d, null, 246);
        } else {
            long j11 = this.f19694d;
            float fM14514b = AbstractC6516a.m14514b(j11);
            float f11 = this.f19695e;
            if (fM14514b < f11) {
                float f12 = this.f19696f;
                float fM14539d = C6521f.m14539d(c7763b.mo3204c());
                float f13 = this.f19696f;
                float f14 = fM14539d - f13;
                float fM14537b = C6521f.m14537b(c7763b.mo3204c()) - f13;
                AbstractC7044d0 abstractC7044d0 = this.f19693c;
                long j12 = this.f19694d;
                C7238b c7238b = c7763b.f32515b;
                long jM15570w = c7238b.m15570w();
                c7238b.m15564q().save();
                try {
                    ((C7238b) ((C0009b) c7238b.f30697b).f33b).m15564q().mo15254l(f12, f12, f14, fM14537b, 0);
                    InterfaceC7765d.m16450e0(c1439j0, abstractC7044d0, 0L, 0L, j12, null, 246);
                } finally {
                    c7238b.m15564q().mo15256n();
                    c7238b.m15550K(jM15570w);
                }
            } else {
                InterfaceC7765d.m16450e0(c1439j0, this.f19693c, this.f19697s, this.f19690H, AbstractC10073b6.m19328a(j11, f11), this.f19691L, 208);
            }
        }
        return Unit.f28134a;
    }
}
