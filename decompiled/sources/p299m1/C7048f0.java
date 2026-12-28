package p299m1;

import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import p494v2.EnumC10649j;
import p494v2.InterfaceC10641b;

/* JADX INFO: renamed from: m1.f0 */
/* JADX INFO: loaded from: classes.dex */
public final class C7048f0 implements InterfaceC10641b {

    /* JADX INFO: renamed from: H */
    public float f30158H;

    /* JADX INFO: renamed from: L */
    public float f30159L;

    /* JADX INFO: renamed from: M */
    public long f30160M;

    /* JADX INFO: renamed from: Q */
    public InterfaceC7052h0 f30161Q;

    /* JADX INFO: renamed from: V1 */
    public EnumC10649j f30162V1;

    /* JADX INFO: renamed from: X */
    public boolean f30163X;

    /* JADX INFO: renamed from: Y */
    public long f30164Y;

    /* JADX INFO: renamed from: Z */
    public InterfaceC10641b f30165Z;

    /* JADX INFO: renamed from: a */
    public int f30166a;

    /* JADX INFO: renamed from: b */
    public float f30167b;

    /* JADX INFO: renamed from: c */
    public float f30168c;

    /* JADX INFO: renamed from: d */
    public float f30169d;

    /* JADX INFO: renamed from: e */
    public float f30170e;

    /* JADX INFO: renamed from: f */
    public long f30171f;

    /* JADX INFO: renamed from: h2 */
    public AbstractC7038a0 f30172h2;

    /* JADX INFO: renamed from: s */
    public long f30173s;

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: J */
    public final float mo117J() {
        return this.f30165Z.mo117J();
    }

    /* JADX INFO: renamed from: a */
    public final void m15288a(float f11) {
        if (this.f30169d == f11) {
            return;
        }
        this.f30166a |= 4;
        this.f30169d = f11;
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: b */
    public final float mo122b() {
        return this.f30165Z.mo122b();
    }

    /* JADX INFO: renamed from: d */
    public final void m15289d(float f11) {
        if (this.f30167b == f11) {
            return;
        }
        this.f30166a |= 1;
        this.f30167b = f11;
    }

    /* JADX INFO: renamed from: e */
    public final void m15290e(float f11) {
        if (this.f30168c == f11) {
            return;
        }
        this.f30166a |= 2;
        this.f30168c = f11;
    }

    /* JADX INFO: renamed from: f */
    public final void m15291f(long j11) {
        if (AbstractC7058k0.m15296a(this.f30160M, j11)) {
            return;
        }
        this.f30166a |= SpenSettingSelectionInfo.FIND_TYPE_WEB;
        this.f30160M = j11;
    }
}
