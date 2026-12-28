package p254k0;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.KProperty;
import p003a2.C0069z0;
import p079d0.C3669s;
import p134f0.C4462i;
import p208i2.AbstractC5621r;
import p208i2.C5609f;
import p208i2.C5612i;
import p208i2.C5619p;
import p208i2.C5622s;
import p231j2.EnumC5994a;

/* JADX INFO: renamed from: k0.e */
/* JADX INFO: loaded from: classes.dex */
public final class C6252e extends C3669s {

    /* JADX INFO: renamed from: A2 */
    public final C0069z0 f27698A2;

    /* JADX INFO: renamed from: y2 */
    public boolean f27699y2;

    /* JADX INFO: renamed from: z2 */
    public Function1 f27700z2;

    public C6252e(boolean z9, C4462i c4462i, boolean z11, C5609f c5609f, Function1 function1) {
        super(c4462i, null, z11, c5609f, new C6251d(function1, z9));
        this.f27699y2 = z9;
        this.f27700z2 = function1;
        this.f27698A2 = new C0069z0(15, this);
    }

    @Override // p079d0.C3669s
    /* JADX INFO: renamed from: y0 */
    public final void mo10895y0(C5612i c5612i) {
        EnumC5994a enumC5994a = this.f27699y2 ? EnumC5994a.f26855On : EnumC5994a.Off;
        KProperty[] kPropertyArr = AbstractC5621r.f25675a;
        C5622s c5622s = C5619p.f25673z;
        KProperty kProperty = AbstractC5621r.f25675a[22];
        c5622s.m13143a(c5612i, enumC5994a);
    }
}
