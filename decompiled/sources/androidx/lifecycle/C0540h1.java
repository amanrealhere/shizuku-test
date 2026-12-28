package androidx.lifecycle;

import android.view.View;
import com.samsung.android.app.smartcapture.R;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6406k;

/* JADX INFO: renamed from: androidx.lifecycle.h1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0540h1 extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: c */
    public static final C0540h1 f2151c;

    /* JADX INFO: renamed from: d */
    public static final C0540h1 f2152d;

    /* JADX INFO: renamed from: e */
    public static final C0540h1 f2153e;

    /* JADX INFO: renamed from: f */
    public static final C0540h1 f2154f;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f2155b;

    static {
        int i11 = 1;
        f2151c = new C0540h1(i11, 0);
        f2152d = new C0540h1(i11, 1);
        f2153e = new C0540h1(i11, 2);
        f2154f = new C0540h1(i11, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0540h1(int i11, int i12) {
        super(i11);
        this.f2155b = i12;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f2155b) {
            case 0:
                View currentView = (View) obj;
                AbstractC6405j.m14278f(currentView, "currentView");
                Object parent = currentView.getParent();
                if (parent instanceof View) {
                    return (View) parent;
                }
                return null;
            case 1:
                View viewParent = (View) obj;
                AbstractC6405j.m14278f(viewParent, "viewParent");
                Object tag = viewParent.getTag(R.id.view_tree_lifecycle_owner);
                if (tag instanceof LifecycleOwner) {
                    return (LifecycleOwner) tag;
                }
                return null;
            case 2:
                View view = (View) obj;
                AbstractC6405j.m14278f(view, "view");
                Object parent2 = view.getParent();
                if (parent2 instanceof View) {
                    return (View) parent2;
                }
                return null;
            default:
                View view2 = (View) obj;
                AbstractC6405j.m14278f(view2, "view");
                Object tag2 = view2.getTag(R.id.view_tree_view_model_store_owner);
                if (tag2 instanceof InterfaceC0537g1) {
                    return (InterfaceC0537g1) tag2;
                }
                return null;
        }
    }
}
