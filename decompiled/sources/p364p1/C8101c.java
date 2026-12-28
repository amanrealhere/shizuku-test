package p364p1;

import android.graphics.Matrix;
import android.graphics.RenderNode;
import p299m1.C7064p;
import p333o1.C7763b;
import p403qr.C8642l;

/* JADX INFO: renamed from: p1.c */
/* JADX INFO: loaded from: classes.dex */
public final class C8101c {

    /* JADX INFO: renamed from: a */
    public final C8642l f34251a;

    /* JADX INFO: renamed from: b */
    public final C7763b f34252b;

    /* JADX INFO: renamed from: c */
    public final RenderNode f34253c;

    /* JADX INFO: renamed from: d */
    public long f34254d;

    /* JADX INFO: renamed from: e */
    public Matrix f34255e;

    /* JADX INFO: renamed from: f */
    public boolean f34256f;

    /* JADX INFO: renamed from: g */
    public float f34257g;

    /* JADX INFO: renamed from: h */
    public final int f34258h;

    /* JADX INFO: renamed from: i */
    public float f34259i;

    /* JADX INFO: renamed from: j */
    public float f34260j;

    /* JADX INFO: renamed from: k */
    public float f34261k;

    /* JADX INFO: renamed from: l */
    public long f34262l;

    /* JADX INFO: renamed from: m */
    public long f34263m;

    /* JADX INFO: renamed from: n */
    public float f34264n;

    /* JADX INFO: renamed from: o */
    public float f34265o;

    /* JADX INFO: renamed from: p */
    public boolean f34266p;

    /* JADX INFO: renamed from: q */
    public boolean f34267q;

    /* JADX INFO: renamed from: r */
    public boolean f34268r;

    /* JADX INFO: renamed from: s */
    public int f34269s;

    public C8101c() {
        C8642l c8642l = new C8642l((byte) 0, 26);
        C7763b c7763b = new C7763b();
        this.f34251a = c8642l;
        this.f34252b = c7763b;
        RenderNode renderNode = new RenderNode("graphicsLayer");
        this.f34253c = renderNode;
        this.f34254d = 0L;
        renderNode.setClipToBounds(false);
        m17187b(renderNode, 0);
        this.f34257g = 1.0f;
        this.f34258h = 3;
        this.f34259i = 1.0f;
        this.f34260j = 1.0f;
        long j11 = C7064p.f30205b;
        this.f34262l = j11;
        this.f34263m = j11;
        this.f34265o = 8.0f;
        this.f34269s = 0;
    }

    /* JADX INFO: renamed from: b */
    public static void m17187b(RenderNode renderNode, int i11) {
        if (i11 == 1) {
            renderNode.setUseCompositingLayer(true, null);
            renderNode.setHasOverlappingRendering(true);
        } else if (i11 == 2) {
            renderNode.setUseCompositingLayer(false, null);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setUseCompositingLayer(false, null);
            renderNode.setHasOverlappingRendering(true);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m17188a() {
        boolean z9 = this.f34266p;
        boolean z11 = false;
        boolean z12 = z9 && !this.f34256f;
        if (z9 && this.f34256f) {
            z11 = true;
        }
        boolean z13 = this.f34267q;
        RenderNode renderNode = this.f34253c;
        if (z12 != z13) {
            this.f34267q = z12;
            renderNode.setClipToBounds(z12);
        }
        if (z11 != this.f34268r) {
            this.f34268r = z11;
            renderNode.setClipToOutline(z11);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m17189c(boolean z9) {
        this.f34266p = z9;
        m17188a();
    }
}
