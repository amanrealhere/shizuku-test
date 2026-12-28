package p079d0;

import kotlin.reflect.KProperty;
import p042c2.InterfaceC1485y1;
import p135f1.AbstractC4518k;
import p208i2.AbstractC5621r;
import p208i2.C5610g;
import p208i2.C5612i;
import p208i2.C5619p;
import p208i2.C5622s;

/* JADX INFO: renamed from: d0.c1 */
/* JADX INFO: loaded from: classes.dex */
public final class C3633c1 extends AbstractC4518k implements InterfaceC1485y1 {

    /* JADX INFO: renamed from: V1 */
    public boolean f19601V1;

    /* JADX INFO: renamed from: Z */
    public C3642f1 f19602Z;

    @Override // p042c2.InterfaceC1485y1
    /* JADX INFO: renamed from: O */
    public final void mo3084O(C5612i c5612i) {
        KProperty[] kPropertyArr = AbstractC5621r.f25675a;
        C5622s c5622s = C5619p.f25659l;
        KProperty[] kPropertyArr2 = AbstractC5621r.f25675a;
        KProperty kProperty = kPropertyArr2[6];
        c5622s.m13143a(c5612i, Boolean.TRUE);
        C5610g c5610g = new C5610g(new C3630b1(this, 0), new C3630b1(this, 1));
        if (this.f19601V1) {
            C5622s c5622s2 = C5619p.f25663p;
            KProperty kProperty2 = kPropertyArr2[11];
            c5622s2.m13143a(c5612i, c5610g);
        } else {
            C5622s c5622s3 = C5619p.f25662o;
            KProperty kProperty3 = kPropertyArr2[10];
            c5622s3.m13143a(c5612i, c5610g);
        }
    }
}
