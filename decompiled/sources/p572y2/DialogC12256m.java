package p572y2;

import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.C0436e0;
import androidx.lifecycle.AbstractC0568v0;
import androidx.lifecycle.C0540h1;
import androidx.lifecycle.InterfaceC0537g1;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.util.UUID;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import p039c.C1236a0;
import p039c.C1264z;
import p039c.DialogC1251m;
import p081d2.C3725a2;
import p474u9.AbstractC10266t6;
import p494v2.EnumC10649j;
import p494v2.InterfaceC10641b;
import p534wx.AbstractC11564l;

/* JADX INFO: renamed from: y2.m */
/* JADX INFO: loaded from: classes.dex */
public final class DialogC12256m extends DialogC1251m {

    /* JADX INFO: renamed from: a */
    public Function0 f46467a;

    /* JADX INFO: renamed from: b */
    public C12254k f46468b;

    /* JADX INFO: renamed from: c */
    public final View f46469c;

    /* JADX INFO: renamed from: d */
    public final C12253j f46470d;

    public DialogC12256m(Function0 function0, C12254k c12254k, View view, EnumC10649j enumC10649j, InterfaceC10641b interfaceC10641b, UUID uuid) {
        super(new ContextThemeWrapper(view.getContext(), R.style.DialogWindowTheme), 0);
        this.f46467a = function0;
        this.f46468b = c12254k;
        this.f46469c = view;
        float f11 = 8;
        Window window = getWindow();
        if (window == null) {
            throw new IllegalStateException("Dialog has no window");
        }
        int i11 = window.getAttributes().softInputMode;
        window.requestFeature(1);
        window.setBackgroundDrawableResource(android.R.color.transparent);
        this.f46468b.getClass();
        window.setDecorFitsSystemWindows(true);
        C12253j c12253j = new C12253j(getContext(), window);
        c12253j.setTag(R.id.compose_view_saveable_id_tag, "Dialog:" + uuid);
        c12253j.setClipChildren(false);
        c12253j.setElevation(interfaceC10641b.mo118N(f11));
        c12253j.setOutlineProvider(new C3725a2(1));
        this.f46470d = c12253j;
        View decorView = window.getDecorView();
        ViewGroup viewGroup = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
        if (viewGroup != null) {
            m21789b(viewGroup);
        }
        setContentView(c12253j);
        AbstractC0568v0.m1525j(c12253j, AbstractC0568v0.m1520e(view));
        AbstractC0568v0.m1526k(c12253j, (InterfaceC0537g1) AbstractC11564l.m20812e(AbstractC11564l.m20818k(AbstractC11564l.m20814g(view, C0540h1.f2153e), C0540h1.f2154f)));
        AbstractC10266t6.m19537b(c12253j, AbstractC10266t6.m19536a(view));
        m21790c(this.f46467a, this.f46468b, enumC10649j);
        C1264z onBackPressedDispatcher = getOnBackPressedDispatcher();
        C12244a c12244a = new C12244a(this, 1);
        AbstractC6405j.m14278f(onBackPressedDispatcher, "<this>");
        onBackPressedDispatcher.m2988a(this, new C1236a0(c12244a));
    }

    /* JADX INFO: renamed from: b */
    public static final void m21789b(ViewGroup viewGroup) {
        viewGroup.setClipChildren(false);
        if (viewGroup instanceof C12253j) {
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = viewGroup.getChildAt(i11);
            ViewGroup viewGroup2 = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
            if (viewGroup2 != null) {
                m21789b(viewGroup2);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m21790c(Function0 function0, C12254k c12254k, EnumC10649j enumC10649j) {
        Window window;
        this.f46467a = function0;
        this.f46468b = c12254k;
        EnumC12257n enumC12257n = c12254k.f46465a;
        int i11 = AbstractC12250g.f46458a;
        ViewGroup.LayoutParams layoutParams = this.f46469c.getRootView().getLayoutParams();
        WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
        int i12 = 0;
        boolean z9 = (layoutParams2 == null || (layoutParams2.flags & SpenSettingSelectionInfo.FIND_TYPE_PAINTING) == 0) ? false : true;
        int i13 = AbstractC12258o.f46471a[enumC12257n.ordinal()];
        if (i13 == 1) {
            z9 = false;
        } else if (i13 == 2) {
            z9 = true;
        } else if (i13 != 3) {
            throw new C0436e0(7);
        }
        Window window2 = getWindow();
        AbstractC6405j.m14275c(window2);
        window2.setFlags(z9 ? 8192 : -8193, SpenSettingSelectionInfo.FIND_TYPE_PAINTING);
        int i14 = AbstractC12255l.f46466a[enumC10649j.ordinal()];
        if (i14 != 1) {
            if (i14 != 2) {
                throw new C0436e0(7);
            }
            i12 = 1;
        }
        C12253j c12253j = this.f46470d;
        c12253j.setLayoutDirection(i12);
        if (!c12253j.f46463Q && (window = getWindow()) != null) {
            window.setLayout(-2, -2);
        }
        c12253j.f46463Q = true;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
    }

    @Override // android.app.Dialog
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        if (zOnTouchEvent) {
            this.f46468b.getClass();
            this.f46467a.invoke();
        }
        return zOnTouchEvent;
    }
}
