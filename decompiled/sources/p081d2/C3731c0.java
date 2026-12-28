package p081d2;

import android.view.accessibility.AccessibilityEvent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6406k;
import p040c0.C1275f;

/* JADX INFO: renamed from: d2.c0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3731c0 extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f19930b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C3739e0 f19931c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3731c0(C3739e0 c3739e0, int i11) {
        super(1);
        this.f19930b = i11;
        this.f19931c = c3739e0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f19930b) {
            case 0:
                C3739e0 c3739e0 = this.f19931c;
                return Boolean.valueOf(c3739e0.f19977a.getParent().requestSendAccessibilityEvent(c3739e0.f19977a, (AccessibilityEvent) obj));
            default:
                C3796s1 c3796s1 = (C3796s1) obj;
                if (c3796s1.f20255b.contains(c3796s1)) {
                    C3739e0 c3739e1 = this.f19931c;
                    c3739e1.f19977a.getSnapshotObserver().m3304a(c3796s1, c3739e1.f19976J, new C1275f(6, c3796s1, c3739e1));
                }
                return Unit.f28134a;
        }
    }
}
