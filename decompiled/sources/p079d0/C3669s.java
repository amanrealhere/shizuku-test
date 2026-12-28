package p079d0;

import android.view.KeyEvent;
import androidx.lifecycle.C0548l0;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.reflect.KProperty;
import p003a2.C0069z0;
import p021ay.AbstractC0878d0;
import p042c2.AbstractC1426f;
import p042c2.AbstractC1450n;
import p042c2.InterfaceC1415b2;
import p042c2.InterfaceC1447m;
import p042c2.InterfaceC1479w1;
import p042c2.InterfaceC1485y1;
import p134f0.C4459f;
import p134f0.C4460g;
import p134f0.C4462i;
import p134f0.C4463j;
import p134f0.C4464k;
import p208i2.AbstractC5611h;
import p208i2.AbstractC5621r;
import p208i2.C5604a;
import p208i2.C5609f;
import p208i2.C5612i;
import p208i2.C5619p;
import p255k1.EnumC6272s;
import p255k1.InterfaceC6256c;
import p466u1.C9995a;
import p466u1.InterfaceC9997c;
import p517w1.AbstractC10913r;
import p517w1.C10902g;
import p517w1.C10918w;
import p517w1.EnumC10903h;
import p522w9.AbstractC11247pd;
import p578y9.AbstractC12475k0;
import p578y9.AbstractC12493l0;

/* JADX INFO: renamed from: d0.s */
/* JADX INFO: loaded from: classes.dex */
public class C3669s extends AbstractC1450n implements InterfaceC1479w1, InterfaceC9997c, InterfaceC6256c, InterfaceC1485y1, InterfaceC1415b2 {

    /* JADX INFO: renamed from: x2 */
    public static final C3678w0 f19719x2 = new C3678w0(2);

    /* JADX INFO: renamed from: h2 */
    public C4462i f19720h2;

    /* JADX INFO: renamed from: i2 */
    public InterfaceC3668r0 f19721i2;

    /* JADX INFO: renamed from: j2 */
    public C5609f f19722j2;

    /* JADX INFO: renamed from: k2 */
    public boolean f19723k2;

    /* JADX INFO: renamed from: l2 */
    public Function0 f19724l2;

    /* JADX INFO: renamed from: n2 */
    public final C3629b0 f19726n2;

    /* JADX INFO: renamed from: o2 */
    public C10918w f19727o2;

    /* JADX INFO: renamed from: p2 */
    public InterfaceC1447m f19728p2;

    /* JADX INFO: renamed from: q2 */
    public C4464k f19729q2;

    /* JADX INFO: renamed from: r2 */
    public C4459f f19730r2;

    /* JADX INFO: renamed from: u2 */
    public C4462i f19733u2;

    /* JADX INFO: renamed from: v2 */
    public boolean f19734v2;

    /* JADX INFO: renamed from: w2 */
    public final C3678w0 f19735w2;

    /* JADX INFO: renamed from: m2 */
    public final C3683z f19725m2 = new C3683z();

    /* JADX INFO: renamed from: s2 */
    public final LinkedHashMap f19731s2 = new LinkedHashMap();

    /* JADX INFO: renamed from: t2 */
    public long f19732t2 = 0;

    public C3669s(C4462i c4462i, InterfaceC3668r0 interfaceC3668r0, boolean z9, C5609f c5609f, Function0 function0) {
        this.f19720h2 = c4462i;
        this.f19721i2 = interfaceC3668r0;
        this.f19722j2 = c5609f;
        this.f19723k2 = z9;
        this.f19724l2 = function0;
        this.f19726n2 = new C3629b0(c4462i);
        C4462i c4462i2 = this.f19720h2;
        this.f19733u2 = c4462i2;
        this.f19734v2 = c4462i2 == null && this.f19721i2 != null;
        this.f19735w2 = f19719x2;
    }

    /* JADX INFO: renamed from: A0 */
    public final void m10891A0() {
        InterfaceC3668r0 interfaceC3668r0;
        if (this.f19728p2 == null && (interfaceC3668r0 = this.f19721i2) != null) {
            if (this.f19720h2 == null) {
                this.f19720h2 = new C4462i();
            }
            this.f19726n2.m10861y0(this.f19720h2);
            C4462i c4462i = this.f19720h2;
            AbstractC6405j.m14275c(c4462i);
            InterfaceC1447m interfaceC1447mMo10890a = interfaceC3668r0.mo10890a(c4462i);
            m3264v0(interfaceC1447mMo10890a);
            this.f19728p2 = interfaceC1447mMo10890a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x006c  */
    /* JADX INFO: renamed from: B0 */
    public final void m10892B0(C4462i c4462i, InterfaceC3668r0 interfaceC3668r0, boolean z9, C5609f c5609f, Function0 function0) {
        boolean z11;
        boolean z12;
        InterfaceC1447m interfaceC1447m;
        boolean z13 = false;
        if (AbstractC6405j.m14274b(this.f19733u2, c4462i)) {
            z11 = false;
        } else {
            m10896z0();
            this.f19733u2 = c4462i;
            this.f19720h2 = c4462i;
            z11 = true;
        }
        if (!AbstractC6405j.m14274b(this.f19721i2, interfaceC3668r0)) {
            this.f19721i2 = interfaceC3668r0;
            z11 = true;
        }
        boolean z14 = this.f19723k2;
        C3629b0 c3629b0 = this.f19726n2;
        if (z14 != z9) {
            InterfaceC1447m interfaceC1447m2 = this.f19725m2;
            if (z9) {
                m3264v0(interfaceC1447m2);
                m3264v0(c3629b0);
            } else {
                m3265w0(interfaceC1447m2);
                m3265w0(c3629b0);
                m10896z0();
            }
            AbstractC1426f.m3131p(this);
            this.f19723k2 = z9;
        }
        if (!AbstractC6405j.m14274b(this.f19722j2, c5609f)) {
            this.f19722j2 = c5609f;
            AbstractC1426f.m3131p(this);
        }
        this.f19724l2 = function0;
        boolean z15 = this.f19734v2;
        C4462i c4462i2 = this.f19733u2;
        if (z15 != (c4462i2 == null && this.f19721i2 != null)) {
            if (c4462i2 == null && this.f19721i2 != null) {
                z13 = true;
            }
            this.f19734v2 = z13;
            z12 = (z13 || this.f19728p2 != null) ? z11 : true;
        }
        if (z12 && ((interfaceC1447m = this.f19728p2) != null || !this.f19734v2)) {
            if (interfaceC1447m != null) {
                m3265w0(interfaceC1447m);
            }
            this.f19728p2 = null;
            m10891A0();
        }
        c3629b0.m10861y0(this.f19720h2);
    }

    @Override // p042c2.InterfaceC1485y1
    /* JADX INFO: renamed from: O */
    public final void mo3084O(C5612i c5612i) {
        C5609f c5609f = this.f19722j2;
        if (c5609f != null) {
            AbstractC5621r.m13142c(c5612i, c5609f.f25586a);
        }
        C0069z0 c0069z0 = new C0069z0(9, this);
        KProperty[] kPropertyArr = AbstractC5621r.f25675a;
        c5612i.m13122f(AbstractC5611h.f25590b, new C5604a(null, c0069z0));
        if (this.f19723k2) {
            this.f19726n2.mo3084O(c5612i);
        } else {
            c5612i.m13122f(C5619p.f25656i, Unit.f28134a);
        }
        mo10895y0(c5612i);
    }

    @Override // p255k1.InterfaceC6256c
    /* JADX INFO: renamed from: a0 */
    public final void mo3089a0(EnumC6272s enumC6272s) {
        if (enumC6272s.m14118a()) {
            m10891A0();
        }
        if (this.f19723k2) {
            this.f19726n2.mo3089a0(enumC6272s);
        }
    }

    @Override // p042c2.InterfaceC1485y1
    /* JADX INFO: renamed from: b0 */
    public final boolean mo3320b0() {
        return true;
    }

    @Override // p042c2.InterfaceC1479w1
    /* JADX INFO: renamed from: c0 */
    public final void mo3092c0(C10902g c10902g, EnumC10903h enumC10903h, long j11) {
        long j12 = ((j11 >> 33) << 32) | (((j11 << 32) >> 33) & SeslTokenColorPrimitives.basic_token_gray_white);
        this.f19732t2 = AbstractC11247pd.m20526a((int) (j12 >> 32), (int) (j12 & SeslTokenColorPrimitives.basic_token_gray_white));
        m10891A0();
        Continuation continuation = null;
        if (this.f19723k2 && enumC10903h == EnumC10903h.Main) {
            int i11 = c10902g.f43466b;
            if (i11 == 4) {
                AbstractC0878d0.m2345C(m11933j0(), null, null, new C3634d(this, continuation, 0), 3);
            } else if (i11 == 5) {
                AbstractC0878d0.m2345C(m11933j0(), null, null, new C3634d(this, continuation, 1), 3);
            }
        }
        if (this.f19727o2 == null) {
            C0548l0 c0548l0 = new C0548l0(this, continuation, 8);
            C10902g c10902g2 = AbstractC10913r.f43498a;
            C10918w c10918w = new C10918w(c0548l0, null, null);
            m3264v0(c10918w);
            this.f19727o2 = c10918w;
        }
        C10918w c10918w2 = this.f19727o2;
        if (c10918w2 != null) {
            c10918w2.mo3092c0(c10902g, enumC10903h, j11);
        }
    }

    @Override // p466u1.InterfaceC9997c
    /* JADX INFO: renamed from: f */
    public final boolean mo10893f(KeyEvent keyEvent) {
        return false;
    }

    @Override // p042c2.InterfaceC1415b2
    /* JADX INFO: renamed from: g */
    public final Object mo3081g() {
        return this.f19735w2;
    }

    @Override // p135f1.AbstractC4518k
    /* JADX INFO: renamed from: k0 */
    public final boolean mo114k0() {
        return false;
    }

    @Override // p135f1.AbstractC4518k
    /* JADX INFO: renamed from: n0 */
    public final void mo3097n0() {
        if (!this.f19734v2) {
            m10891A0();
        }
        if (this.f19723k2) {
            m3264v0(this.f19725m2);
            m3264v0(this.f19726n2);
        }
    }

    @Override // p135f1.AbstractC4518k
    /* JADX INFO: renamed from: o0 */
    public final void mo3098o0() {
        m10896z0();
        if (this.f19733u2 == null) {
            this.f19720h2 = null;
        }
        InterfaceC1447m interfaceC1447m = this.f19728p2;
        if (interfaceC1447m != null) {
            m3265w0(interfaceC1447m);
        }
        this.f19728p2 = null;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x006a  */
    /* JADX WARN: Code duplicated, block: B:19:0x006e  */
    /* JADX WARN: Code duplicated, block: B:21:0x0076  */
    @Override // p466u1.InterfaceC9997c
    /* JADX INFO: renamed from: q */
    public final boolean mo10894q(KeyEvent keyEvent) {
        int iM22005a;
        C4464k c4464k;
        int iM22005a2;
        m10891A0();
        boolean z9 = this.f19723k2;
        LinkedHashMap linkedHashMap = this.f19731s2;
        if (z9) {
            int i11 = AbstractC3671t.f19737b;
            if (AbstractC12475k0.m21991a(keyEvent) == 2 && ((iM22005a2 = (int) (AbstractC12493l0.m22005a(keyEvent.getKeyCode()) >> 32)) == 23 || iM22005a2 == 66 || iM22005a2 == 160)) {
                if (!linkedHashMap.containsKey(new C9995a(AbstractC12493l0.m22005a(keyEvent.getKeyCode())))) {
                    C4464k c4464k2 = new C4464k(this.f19732t2);
                    linkedHashMap.put(new C9995a(AbstractC12493l0.m22005a(keyEvent.getKeyCode())), c4464k2);
                    if (this.f19720h2 != null) {
                        AbstractC0878d0.m2345C(m11933j0(), null, null, new C3631c(this, c4464k2, null, 0), 3);
                    }
                    return true;
                }
            } else if (this.f19723k2) {
                int i12 = AbstractC3671t.f19737b;
                if (AbstractC12475k0.m21991a(keyEvent) == 1) {
                    iM22005a = (int) (AbstractC12493l0.m22005a(keyEvent.getKeyCode()) >> 32);
                    if (iM22005a == 23 && iM22005a != 66 && iM22005a != 160) {
                        return false;
                    }
                    c4464k = (C4464k) linkedHashMap.remove(new C9995a(AbstractC12493l0.m22005a(keyEvent.getKeyCode())));
                    if (c4464k != null && this.f19720h2 != null) {
                        AbstractC0878d0.m2345C(m11933j0(), null, null, new C3631c(this, c4464k, null, 1), 3);
                    }
                    this.f19724l2.invoke();
                    return true;
                }
            }
        } else if (this.f19723k2) {
            int i13 = AbstractC3671t.f19737b;
            if (AbstractC12475k0.m21991a(keyEvent) == 1) {
                iM22005a = (int) (AbstractC12493l0.m22005a(keyEvent.getKeyCode()) >> 32);
                if (iM22005a == 23) {
                }
                c4464k = (C4464k) linkedHashMap.remove(new C9995a(AbstractC12493l0.m22005a(keyEvent.getKeyCode())));
                if (c4464k != null) {
                    AbstractC0878d0.m2345C(m11933j0(), null, null, new C3631c(this, c4464k, null, 1), 3);
                }
                this.f19724l2.invoke();
                return true;
            }
        }
        return false;
    }

    @Override // p042c2.InterfaceC1479w1
    /* JADX INFO: renamed from: r */
    public final void mo3099r() {
        C4459f c4459f;
        C4462i c4462i = this.f19720h2;
        if (c4462i != null && (c4459f = this.f19730r2) != null) {
            c4462i.m11868b(new C4460g(c4459f));
        }
        this.f19730r2 = null;
        C10918w c10918w = this.f19727o2;
        if (c10918w != null) {
            c10918w.mo3099r();
        }
    }

    /* JADX INFO: renamed from: y0 */
    public void mo10895y0(C5612i c5612i) {
    }

    /* JADX INFO: renamed from: z0 */
    public final void m10896z0() {
        C4462i c4462i = this.f19720h2;
        LinkedHashMap linkedHashMap = this.f19731s2;
        if (c4462i != null) {
            C4464k c4464k = this.f19729q2;
            if (c4464k != null) {
                c4462i.m11868b(new C4463j(c4464k));
            }
            C4459f c4459f = this.f19730r2;
            if (c4459f != null) {
                c4462i.m11868b(new C4460g(c4459f));
            }
            Iterator it = linkedHashMap.values().iterator();
            while (it.hasNext()) {
                c4462i.m11868b(new C4463j((C4464k) it.next()));
            }
        }
        this.f19729q2 = null;
        this.f19730r2 = null;
        linkedHashMap.clear();
    }
}
