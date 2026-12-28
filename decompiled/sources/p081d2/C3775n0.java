package p081d2;

import android.content.Context;
import android.view.View;
import java.util.WeakHashMap;
import p083d4.AbstractC3880h0;
import p083d4.AbstractC3898n0;
import p163g0.C4942a1;
import p206i0.C5563j0;
import p450t0.InterfaceC9626c0;

/* JADX INFO: renamed from: d2.n0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3775n0 implements InterfaceC9626c0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20120a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f20121b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f20122c;

    public /* synthetic */ C3775n0(int i11, Object obj, Object obj2) {
        this.f20120a = i11;
        this.f20121b = obj;
        this.f20122c = obj2;
    }

    @Override // p450t0.InterfaceC9626c0
    public final void dispose() {
        int i11 = this.f20120a;
        Object obj = this.f20122c;
        Object obj2 = this.f20121b;
        switch (i11) {
            case 0:
                ((Context) obj2).getApplicationContext().unregisterComponentCallbacks((ComponentCallbacks2C3779o0) obj);
                break;
            case 1:
                ((Context) obj2).getApplicationContext().unregisterComponentCallbacks((ComponentCallbacks2C3783p0) obj);
                break;
            case 2:
                C4942a1 c4942a1 = (C4942a1) obj2;
                View view = (View) obj;
                int i12 = c4942a1.f23451s - 1;
                c4942a1.f23451s = i12;
                if (i12 == 0) {
                    WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
                    AbstractC3880h0.m11279i(view, null);
                    view.setWindowInsetsAnimationCallback(null);
                    view.removeOnAttachStateChangeListener(c4942a1.f23452t);
                }
                break;
            default:
                ((C5563j0) obj2).f25470c.add(obj);
                break;
        }
    }
}
