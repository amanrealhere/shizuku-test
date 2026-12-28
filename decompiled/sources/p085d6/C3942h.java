package p085d6;

import android.view.View;
import com.samsung.android.app.smartcapture.R;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6406k;

/* JADX INFO: renamed from: d6.h */
/* JADX INFO: loaded from: classes.dex */
public final class C3942h extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: c */
    public static final C3942h f20550c;

    /* JADX INFO: renamed from: d */
    public static final C3942h f20551d;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f20552b;

    static {
        int i11 = 1;
        f20550c = new C3942h(i11, 0);
        f20551d = new C3942h(i11, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3942h(int i11, int i12) {
        super(i11);
        this.f20552b = i12;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f20552b) {
            case 0:
                View view = (View) obj;
                AbstractC6405j.m14278f(view, "view");
                Object parent = view.getParent();
                if (parent instanceof View) {
                    return (View) parent;
                }
                return null;
            default:
                View view2 = (View) obj;
                AbstractC6405j.m14278f(view2, "view");
                Object tag = view2.getTag(R.id.view_tree_saved_state_registry_owner);
                if (tag instanceof InterfaceC3941g) {
                    return (InterfaceC3941g) tag;
                }
                return null;
        }
    }
}
