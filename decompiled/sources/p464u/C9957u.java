package p464u;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.widget.PopupWindow;
import com.samsung.android.app.smartcapture.R;
import java.util.WeakHashMap;
import p083d4.AbstractC3898n0;
import p491v.C10501b2;

/* JADX INFO: renamed from: u.u */
/* JADX INFO: loaded from: classes.dex */
public class C9957u {

    /* JADX INFO: renamed from: a */
    public final Context f40800a;

    /* JADX INFO: renamed from: b */
    public final MenuC9947k f40801b;

    /* JADX INFO: renamed from: c */
    public final boolean f40802c;

    /* JADX INFO: renamed from: d */
    public final int f40803d;

    /* JADX INFO: renamed from: e */
    public View f40804e;

    /* JADX INFO: renamed from: g */
    public boolean f40806g;

    /* JADX INFO: renamed from: h */
    public InterfaceC9958v f40807h;

    /* JADX INFO: renamed from: i */
    public AbstractC9955s f40808i;

    /* JADX INFO: renamed from: j */
    public PopupWindow.OnDismissListener f40809j;

    /* JADX INFO: renamed from: k */
    public boolean f40810k;

    /* JADX INFO: renamed from: n */
    public boolean f40813n;

    /* JADX INFO: renamed from: o */
    public int f40814o;

    /* JADX INFO: renamed from: p */
    public boolean f40815p;

    /* JADX INFO: renamed from: f */
    public int f40805f = 8388611;

    /* JADX INFO: renamed from: l */
    public final boolean f40811l = true;

    /* JADX INFO: renamed from: m */
    public final int f40812m = -1;

    /* JADX INFO: renamed from: q */
    public final C9956t f40816q = new C9956t(this);

    public C9957u(Context context, MenuC9947k menuC9947k, View view, boolean z9, int i11, int i12) {
        this.f40800a = context;
        this.f40801b = menuC9947k;
        this.f40804e = view;
        this.f40802c = z9;
        this.f40803d = i11;
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC9955s m19245a() {
        C10501b2 c10501b2;
        if (this.f40808i == null) {
            ViewOnKeyListenerC9937b0 viewOnKeyListenerC9937b0 = new ViewOnKeyListenerC9937b0(this.f40800a, this.f40801b, this.f40804e, this.f40803d, this.f40802c);
            if (this.f40810k) {
                viewOnKeyListenerC9937b0.f40691Q = true;
            }
            int i11 = this.f40812m;
            if (i11 != -1 && (c10501b2 = viewOnKeyListenerC9937b0.f40688H) != null) {
                if (i11 < 0 && -2 != i11 && -1 != i11) {
                    throw new IllegalArgumentException("Invalid height. Must be a positive value, MATCH_PARENT, or WRAP_CONTENT.");
                }
                c10501b2.f42393d = i11;
            }
            if (!this.f40811l) {
                viewOnKeyListenerC9937b0.f40693X = false;
            }
            viewOnKeyListenerC9937b0.mo19205q(this.f40816q);
            viewOnKeyListenerC9937b0.mo19201m(this.f40804e);
            viewOnKeyListenerC9937b0.mo19197f(this.f40807h);
            viewOnKeyListenerC9937b0.mo19202n(this.f40806g);
            viewOnKeyListenerC9937b0.mo19203o(this.f40805f);
            viewOnKeyListenerC9937b0.mo19200l();
            viewOnKeyListenerC9937b0.mo19199k(this.f40813n);
            if (this.f40815p) {
                viewOnKeyListenerC9937b0.mo19207s(this.f40814o);
            }
            this.f40808i = viewOnKeyListenerC9937b0;
        }
        return this.f40808i;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m19246b() {
        AbstractC9955s abstractC9955s = this.f40808i;
        return abstractC9955s != null && abstractC9955s.isShowing();
    }

    /* JADX INFO: renamed from: c */
    public void mo19247c() {
        this.f40808i = null;
        PopupWindow.OnDismissListener onDismissListener = this.f40809j;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m19248d(int i11, int i12, boolean z9, boolean z11) {
        AbstractC9955s abstractC9955sM19245a = m19245a();
        abstractC9955sM19245a.mo19206r(z11);
        if (z9) {
            View view = this.f40804e;
            WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
            boolean z12 = view.getLayoutDirection() == 1;
            Context context = this.f40800a;
            int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R.dimen.sesl_menu_popup_offset_horizontal);
            if (z12) {
                abstractC9955sM19245a.mo19204p(dimensionPixelOffset + i11);
            } else {
                abstractC9955sM19245a.mo19204p(i11 - dimensionPixelOffset);
            }
            abstractC9955sM19245a.mo19207s(i12);
            int i13 = (int) ((context.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            abstractC9955sM19245a.f40798a = new Rect(i11 - i13, i12 - i13, i11 + i13, i12 + i13);
        }
        abstractC9955sM19245a.show();
    }
}
