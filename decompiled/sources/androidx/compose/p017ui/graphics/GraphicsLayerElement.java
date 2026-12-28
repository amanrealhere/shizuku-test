package androidx.compose.p017ui.graphics;

import com.samsung.android.ocr.AbstractC2834b;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p023b0.C0960d;
import p042c2.AbstractC1414b1;
import p042c2.AbstractC1426f;
import p042c2.AbstractC1440j1;
import p135f1.AbstractC4518k;
import p299m1.AbstractC7058k0;
import p299m1.C7054i0;
import p299m1.C7064p;
import p299m1.InterfaceC7052h0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m14256d2 = {"Landroidx/compose/ui/graphics/GraphicsLayerElement;", "Lc2/b1;", "Lm1/i0;", "ui_release"}, m14257k = 1, m14258mv = {1, 8, 0}, m14260xi = 48)
final /* data */ class GraphicsLayerElement extends AbstractC1414b1 {

    /* JADX INFO: renamed from: a */
    public final float f1407a;

    /* JADX INFO: renamed from: b */
    public final float f1408b;

    /* JADX INFO: renamed from: c */
    public final float f1409c;

    /* JADX INFO: renamed from: d */
    public final long f1410d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC7052h0 f1411e;

    /* JADX INFO: renamed from: f */
    public final boolean f1412f;

    /* JADX INFO: renamed from: g */
    public final long f1413g;

    /* JADX INFO: renamed from: h */
    public final long f1414h;

    public GraphicsLayerElement(float f11, float f12, float f13, long j11, InterfaceC7052h0 interfaceC7052h0, boolean z9, long j12, long j13) {
        this.f1407a = f11;
        this.f1408b = f12;
        this.f1409c = f13;
        this.f1410d = j11;
        this.f1411e = interfaceC7052h0;
        this.f1412f = z9;
        this.f1413g = j12;
        this.f1414h = j13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GraphicsLayerElement)) {
            return false;
        }
        GraphicsLayerElement graphicsLayerElement = (GraphicsLayerElement) obj;
        return Float.compare(1.0f, 1.0f) == 0 && Float.compare(1.0f, 1.0f) == 0 && Float.compare(this.f1407a, graphicsLayerElement.f1407a) == 0 && Float.compare(0.0f, 0.0f) == 0 && Float.compare(0.0f, 0.0f) == 0 && Float.compare(this.f1408b, graphicsLayerElement.f1408b) == 0 && Float.compare(0.0f, 0.0f) == 0 && Float.compare(0.0f, 0.0f) == 0 && Float.compare(this.f1409c, graphicsLayerElement.f1409c) == 0 && Float.compare(8.0f, 8.0f) == 0 && AbstractC7058k0.m15296a(this.f1410d, graphicsLayerElement.f1410d) && AbstractC6405j.m14274b(this.f1411e, graphicsLayerElement.f1411e) && this.f1412f == graphicsLayerElement.f1412f && C7064p.m15307c(this.f1413g, graphicsLayerElement.f1413g) && C7064p.m15307c(this.f1414h, graphicsLayerElement.f1414h);
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: f */
    public final AbstractC4518k mo733f() {
        C7054i0 c7054i0 = new C7054i0();
        c7054i0.f30185Z = 1.0f;
        c7054i0.f30184V1 = 1.0f;
        c7054i0.f30186h2 = this.f1407a;
        c7054i0.f30187i2 = this.f1408b;
        c7054i0.f30188j2 = this.f1409c;
        c7054i0.f30189k2 = 8.0f;
        c7054i0.f30190l2 = this.f1410d;
        c7054i0.f30191m2 = this.f1411e;
        c7054i0.f30192n2 = this.f1412f;
        c7054i0.f30193o2 = this.f1413g;
        c7054i0.f30194p2 = this.f1414h;
        c7054i0.f30195q2 = new C0960d(29, c7054i0);
        return c7054i0;
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: g */
    public final void mo734g(AbstractC4518k abstractC4518k) {
        C7054i0 c7054i0 = (C7054i0) abstractC4518k;
        c7054i0.f30185Z = 1.0f;
        c7054i0.f30184V1 = 1.0f;
        c7054i0.f30186h2 = this.f1407a;
        c7054i0.f30187i2 = this.f1408b;
        c7054i0.f30188j2 = this.f1409c;
        c7054i0.f30189k2 = 8.0f;
        c7054i0.f30190l2 = this.f1410d;
        c7054i0.f30191m2 = this.f1411e;
        c7054i0.f30192n2 = this.f1412f;
        c7054i0.f30193o2 = this.f1413g;
        c7054i0.f30194p2 = this.f1414h;
        AbstractC1440j1 abstractC1440j1 = AbstractC1426f.m3135t(c7054i0, 2).f5813Y;
        if (abstractC1440j1 != null) {
            abstractC1440j1.m3228U0(c7054i0.f30195q2, true);
        }
    }

    public final int hashCode() {
        int iM149a = AbstractC0073a.m149a(8.0f, AbstractC0073a.m149a(this.f1409c, AbstractC0073a.m149a(0.0f, AbstractC0073a.m149a(0.0f, AbstractC0073a.m149a(this.f1408b, AbstractC0073a.m149a(0.0f, AbstractC0073a.m149a(0.0f, AbstractC0073a.m149a(this.f1407a, AbstractC0073a.m149a(1.0f, Float.hashCode(1.0f) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31);
        int i11 = AbstractC7058k0.f30201b;
        int iM151c = AbstractC0073a.m151c((this.f1411e.hashCode() + AbstractC0073a.m153e(iM149a, this.f1410d, 31)) * 31, 961, this.f1412f);
        int i12 = C7064p.f30211h;
        return Integer.hashCode(0) + AbstractC0073a.m153e(AbstractC0073a.m153e(iM151c, this.f1413g, 31), this.f1414h, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("GraphicsLayerElement(scaleX=1.0, scaleY=1.0, alpha=");
        sb2.append(this.f1407a);
        sb2.append(", translationX=0.0, translationY=0.0, shadowElevation=");
        sb2.append(this.f1408b);
        sb2.append(", rotationX=0.0, rotationY=0.0, rotationZ=");
        sb2.append(this.f1409c);
        sb2.append(", cameraDistance=8.0, transformOrigin=");
        sb2.append((Object) AbstractC7058k0.m15299d(this.f1410d));
        sb2.append(", shape=");
        sb2.append(this.f1411e);
        sb2.append(", clip=");
        sb2.append(this.f1412f);
        sb2.append(", renderEffect=null, ambientShadowColor=");
        AbstractC2834b.m8507x(this.f1413g, ", spotShadowColor=", sb2);
        sb2.append((Object) C7064p.m15313i(this.f1414h));
        sb2.append(", compositingStrategy=CompositingStrategy(value=0))");
        return sb2.toString();
    }
}
