package p079d0;

import a10.C0009b;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6406k;
import kotlin.jvm.internal.C6415t;
import p042c2.C1439j0;
import p274l1.C6519d;
import p299m1.C7047f;
import p299m1.C7057k;
import p333o1.C7763b;
import p333o1.InterfaceC7765d;

/* JADX INFO: renamed from: d0.m */
/* JADX INFO: loaded from: classes.dex */
public final class C3657m extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C6519d f19686b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C6415t f19687c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ long f19688d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C7057k f19689e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3657m(C6519d c6519d, C6415t c6415t, long j11, C7057k c7057k) {
        super(1);
        this.f19686b = c6519d;
        this.f19687c = c6415t;
        this.f19688d = j11;
        this.f19689e = c7057k;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C1439j0 c1439j0 = (C1439j0) obj;
        c1439j0.m3203a();
        C6519d c6519d = this.f19686b;
        float f11 = c6519d.f28598a;
        float f12 = c6519d.f28599b;
        C6415t c6415t = this.f19687c;
        long j11 = this.f19688d;
        C7057k c7057k = this.f19689e;
        C7763b c7763b = c1439j0.f5805a;
        ((C0009b) c7763b.f32515b.f30697b).m31P(f11, f12);
        try {
            InterfaceC7765d.m16452t(c1439j0, (C7047f) c6415t.f28155a, j11, 0L, 0.0f, c7057k, 0, 890);
            return Unit.f28134a;
        } finally {
            ((C0009b) c7763b.f32515b.f30697b).m31P(-f11, -f12);
        }
    }
}
