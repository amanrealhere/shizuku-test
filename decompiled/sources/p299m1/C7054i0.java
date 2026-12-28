package p299m1;

import com.samsung.android.ocr.AbstractC2834b;
import mu.C7340w;
import p003a2.AbstractC0055s0;
import p003a2.InterfaceC0032h0;
import p003a2.InterfaceC0037j0;
import p003a2.InterfaceC0039k0;
import p023b0.C0960d;
import p042c2.InterfaceC1483y;
import p077ct.C3542c;
import p135f1.AbstractC4518k;

/* JADX INFO: renamed from: m1.i0 */
/* JADX INFO: loaded from: classes.dex */
public final class C7054i0 extends AbstractC4518k implements InterfaceC1483y {

    /* JADX INFO: renamed from: V1 */
    public float f30184V1;

    /* JADX INFO: renamed from: Z */
    public float f30185Z;

    /* JADX INFO: renamed from: h2 */
    public float f30186h2;

    /* JADX INFO: renamed from: i2 */
    public float f30187i2;

    /* JADX INFO: renamed from: j2 */
    public float f30188j2;

    /* JADX INFO: renamed from: k2 */
    public float f30189k2;

    /* JADX INFO: renamed from: l2 */
    public long f30190l2;

    /* JADX INFO: renamed from: m2 */
    public InterfaceC7052h0 f30191m2;

    /* JADX INFO: renamed from: n2 */
    public boolean f30192n2;

    /* JADX INFO: renamed from: o2 */
    public long f30193o2;

    /* JADX INFO: renamed from: p2 */
    public long f30194p2;

    /* JADX INFO: renamed from: q2 */
    public C0960d f30195q2;

    @Override // p042c2.InterfaceC1483y
    /* JADX INFO: renamed from: e */
    public final InterfaceC0037j0 mo136e(InterfaceC0039k0 interfaceC0039k0, InterfaceC0032h0 interfaceC0032h0, long j11) {
        AbstractC0055s0 abstractC0055s0Mo94z = interfaceC0032h0.mo94z(j11);
        return interfaceC0039k0.mo109U(abstractC0055s0Mo94z.f104a, abstractC0055s0Mo94z.f105b, C7340w.f30922a, new C3542c(19, abstractC0055s0Mo94z, this));
    }

    @Override // p135f1.AbstractC4518k
    /* JADX INFO: renamed from: k0 */
    public final boolean mo114k0() {
        return false;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SimpleGraphicsLayerModifier(scaleX=");
        sb2.append(this.f30185Z);
        sb2.append(", scaleY=");
        sb2.append(this.f30184V1);
        sb2.append(", alpha = ");
        sb2.append(this.f30186h2);
        sb2.append(", translationX=0.0, translationY=0.0, shadowElevation=");
        sb2.append(this.f30187i2);
        sb2.append(", rotationX=0.0, rotationY=0.0, rotationZ=");
        sb2.append(this.f30188j2);
        sb2.append(", cameraDistance=");
        sb2.append(this.f30189k2);
        sb2.append(", transformOrigin=");
        sb2.append((Object) AbstractC7058k0.m15299d(this.f30190l2));
        sb2.append(", shape=");
        sb2.append(this.f30191m2);
        sb2.append(", clip=");
        sb2.append(this.f30192n2);
        sb2.append(", renderEffect=null, ambientShadowColor=");
        AbstractC2834b.m8507x(this.f30193o2, ", spotShadowColor=", sb2);
        sb2.append((Object) C7064p.m15313i(this.f30194p2));
        sb2.append(", compositingStrategy=CompositingStrategy(value=0))");
        return sb2.toString();
    }
}
