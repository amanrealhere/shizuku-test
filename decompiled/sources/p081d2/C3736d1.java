package p081d2;

import com.samsung.android.app.settings.developermenu.DeveloperMenuActivity;
import kotlin.jvm.functions.Function2;
import p003a2.C0056t;
import p450t0.C9619a1;
import p450t0.C9629d;
import p450t0.C9641g1;
import p450t0.C9663o;
import p450t0.C9664o0;

/* JADX INFO: renamed from: d2.d1 */
/* JADX INFO: loaded from: classes.dex */
public final class C3736d1 extends AbstractC3722a {

    /* JADX INFO: renamed from: L */
    public final C9619a1 f19959L;

    /* JADX INFO: renamed from: M */
    public boolean f19960M;

    public C3736d1(DeveloperMenuActivity developerMenuActivity) {
        super(developerMenuActivity);
        this.f19959L = C9629d.m18748F(null, C9664o0.f39924f);
    }

    public static /* synthetic */ void getShouldCreateCompositionOnAttachedToWindow$annotations() {
    }

    @Override // p081d2.AbstractC3722a
    /* JADX INFO: renamed from: a */
    public final void mo11007a(C9663o c9663o, int i11) {
        c9663o.m18844R(420213850);
        if ((((c9663o.m18863h(this) ? 4 : 2) | i11) & 3) == 2 && c9663o.m18879x()) {
            c9663o.m18838L();
        } else {
            Function2 function2 = (Function2) this.f19959L.getValue();
            if (function2 == null) {
                c9663o.m18843Q(358373017);
            } else {
                c9663o.m18843Q(150107752);
                function2.invoke(c9663o, 0);
            }
            c9663o.m18871p(false);
        }
        C9641g1 c9641g1M18873r = c9663o.m18873r();
        if (c9641g1M18873r != null) {
            c9641g1M18873r.f39799d = new C0056t(this, i11, 6);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return C3736d1.class.getName();
    }

    @Override // p081d2.AbstractC3722a
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.f19960M;
    }

    public final void setContent(Function2 function2) {
        this.f19960M = true;
        this.f19959L.setValue(function2);
        if (isAttachedToWindow()) {
            if (this.f19907d == null && !isAttachedToWindow()) {
                throw new IllegalStateException("createComposition requires either a parent reference or the View to be attachedto a window. Attach the View or call setParentCompositionReference.");
            }
            m11010d();
        }
    }
}
