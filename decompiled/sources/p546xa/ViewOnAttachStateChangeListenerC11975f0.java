package p546xa;

import android.view.View;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: xa.f0 */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnAttachStateChangeListenerC11975f0 implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f45532a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC11977g0 f45533b;

    public /* synthetic */ ViewOnAttachStateChangeListenerC11975f0(AbstractC11977g0 abstractC11977g0, int i11) {
        this.f45532a = i11;
        this.f45533b = abstractC11977g0;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0002. Please report as an issue. */
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v5) {
        switch (this.f45532a) {
        }
        AbstractC6405j.m14278f(v5, "v");
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        switch (this.f45532a) {
            case 0:
                AbstractC6405j.m14278f(view, "view");
                AbstractC11977g0 abstractC11977g0 = this.f45533b;
                if (AbstractC6405j.m14274b(abstractC11977g0.getNestedScrollView(), view)) {
                    abstractC11977g0.m21389h();
                }
                break;
            default:
                AbstractC6405j.m14278f(view, "view");
                AbstractC11977g0 abstractC11977g1 = this.f45533b;
                if (AbstractC6405j.m14274b(abstractC11977g1.getRecyclerView(), view)) {
                    abstractC11977g1.m21389h();
                }
                break;
        }
    }
}
