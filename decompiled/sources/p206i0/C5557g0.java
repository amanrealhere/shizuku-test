package p206i0;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.reflect.KProperty;
import p023b0.C0960d;
import p042c2.InterfaceC1485y1;
import p108e0.EnumC4118i0;
import p135f1.AbstractC4518k;
import p180h0.C5204d;
import p208i2.AbstractC5611h;
import p208i2.AbstractC5621r;
import p208i2.C5604a;
import p208i2.C5605b;
import p208i2.C5610g;
import p208i2.C5612i;
import p208i2.C5619p;
import p208i2.C5622s;

/* JADX INFO: renamed from: i0.g0 */
/* JADX INFO: loaded from: classes.dex */
public final class C5557g0 extends AbstractC4518k implements InterfaceC1485y1 {

    /* JADX INFO: renamed from: V1 */
    public C5204d f25453V1;

    /* JADX INFO: renamed from: Z */
    public Function0 f25454Z;

    /* JADX INFO: renamed from: h2 */
    public EnumC4118i0 f25455h2;

    /* JADX INFO: renamed from: i2 */
    public boolean f25456i2;

    /* JADX INFO: renamed from: j2 */
    public C5610g f25457j2;

    /* JADX INFO: renamed from: k2 */
    public final C5553e0 f25458k2 = new C5553e0(this, 0);

    /* JADX INFO: renamed from: l2 */
    public C5553e0 f25459l2;

    public C5557g0(Function0 function0, C5204d c5204d, EnumC4118i0 enumC4118i0, boolean z9) {
        this.f25454Z = function0;
        this.f25453V1 = c5204d;
        this.f25455h2 = enumC4118i0;
        this.f25456i2 = z9;
        m13092v0();
    }

    @Override // p042c2.InterfaceC1485y1
    /* JADX INFO: renamed from: O */
    public final void mo3084O(C5612i c5612i) {
        KProperty[] kPropertyArr = AbstractC5621r.f25675a;
        C5622s c5622s = C5619p.f25659l;
        KProperty[] kPropertyArr2 = AbstractC5621r.f25675a;
        KProperty kProperty = kPropertyArr2[6];
        c5622s.m13143a(c5612i, Boolean.TRUE);
        c5612i.m13122f(C5619p.f25645C, this.f25458k2);
        if (this.f25455h2 == EnumC4118i0.Vertical) {
            C5610g c5610g = this.f25457j2;
            if (c5610g == null) {
                AbstractC6405j.m14283k("scrollAxisRange");
                throw null;
            }
            C5622s c5622s2 = C5619p.f25663p;
            KProperty kProperty2 = kPropertyArr2[11];
            c5622s2.m13143a(c5612i, c5610g);
        } else {
            C5610g c5610g2 = this.f25457j2;
            if (c5610g2 == null) {
                AbstractC6405j.m14283k("scrollAxisRange");
                throw null;
            }
            C5622s c5622s3 = C5619p.f25662o;
            KProperty kProperty3 = kPropertyArr2[10];
            c5622s3.m13143a(c5612i, c5610g2);
        }
        C5553e0 c5553e0 = this.f25459l2;
        if (c5553e0 != null) {
            c5612i.m13122f(AbstractC5611h.f25594f, new C5604a(null, c5553e0));
        }
        c5612i.m13122f(AbstractC5611h.f25614z, new C5604a(null, new C0960d(26, new C5551d0(this, 0))));
        this.f25453V1.getClass();
        C5605b c5605b = new C5605b(-1, 1);
        C5622s c5622s4 = C5619p.f25653f;
        KProperty kProperty4 = kPropertyArr2[20];
        c5622s4.m13143a(c5612i, c5605b);
    }

    @Override // p135f1.AbstractC4518k
    /* JADX INFO: renamed from: k0 */
    public final boolean mo114k0() {
        return false;
    }

    /* JADX INFO: renamed from: v0 */
    public final void m13092v0() {
        this.f25457j2 = new C5610g(new C5551d0(this, 1), new C5551d0(this, 2));
        this.f25459l2 = this.f25456i2 ? new C5553e0(this, 1) : null;
    }
}
