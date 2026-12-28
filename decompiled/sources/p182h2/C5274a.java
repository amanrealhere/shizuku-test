package p182h2;

import android.view.ScrollCaptureSession;
import p494v2.C10647h;
import su.AbstractC9529c;

/* JADX INFO: renamed from: h2.a */
/* JADX INFO: loaded from: classes.dex */
public final class C5274a extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f24486H;

    /* JADX INFO: renamed from: L */
    public int f24487L;

    /* JADX INFO: renamed from: M */
    public /* synthetic */ Object f24488M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ ScrollCaptureCallbackC5276c f24489Q;

    /* JADX INFO: renamed from: X */
    public int f24490X;

    /* JADX INFO: renamed from: e */
    public ScrollCaptureCallbackC5276c f24491e;

    /* JADX INFO: renamed from: f */
    public ScrollCaptureSession f24492f;

    /* JADX INFO: renamed from: s */
    public C10647h f24493s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5274a(ScrollCaptureCallbackC5276c scrollCaptureCallbackC5276c, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f24489Q = scrollCaptureCallbackC5276c;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f24488M = obj;
        this.f24490X |= Integer.MIN_VALUE;
        return ScrollCaptureCallbackC5276c.m12754a(this.f24489Q, null, null, this);
    }
}
