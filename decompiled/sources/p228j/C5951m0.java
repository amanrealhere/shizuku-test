package p228j;

import android.content.Context;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.Window;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import com.samsung.android.app.smartcapture.R;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p012ab.RunnableC0209u;
import p027b4.C0998f;
import p083d4.AbstractC3898n0;
import p115e8.C4206c;
import p403qr.C8642l;
import p464u.C9949m;
import p491v.C10551l;
import p491v.C10600u3;
import p491v.C10625z3;
import p522w9.AbstractC11094hb;
import tm.C9809a;

/* JADX INFO: renamed from: j.m0 */
/* JADX INFO: loaded from: classes.dex */
public final class C5951m0 extends AbstractC11094hb {

    /* JADX INFO: renamed from: a */
    public final C10625z3 f26724a;

    /* JADX INFO: renamed from: b */
    public final Window.Callback f26725b;

    /* JADX INFO: renamed from: c */
    public final C4206c f26726c;

    /* JADX INFO: renamed from: d */
    public boolean f26727d;

    /* JADX INFO: renamed from: e */
    public boolean f26728e;

    /* JADX INFO: renamed from: f */
    public boolean f26729f;

    /* JADX INFO: renamed from: g */
    public final ArrayList f26730g = new ArrayList();

    /* JADX INFO: renamed from: h */
    public final RunnableC0209u f26731h = new RunnableC0209u(16, this);

    public C5951m0(Toolbar toolbar, CharSequence charSequence, WindowCallbackC5929b0 windowCallbackC5929b0) {
        C8642l c8642l = new C8642l(20, this);
        toolbar.getClass();
        C10625z3 c10625z3 = new C10625z3(toolbar, false);
        this.f26724a = c10625z3;
        windowCallbackC5929b0.getClass();
        this.f26725b = windowCallbackC5929b0;
        c10625z3.f42444k = windowCallbackC5929b0;
        toolbar.setOnMenuItemClickListener(c8642l);
        if (!c10625z3.f42440g) {
            c10625z3.f42441h = charSequence;
            if ((c10625z3.f42435b & 8) != 0) {
                toolbar.setTitle(charSequence);
                if (c10625z3.f42440g) {
                    AbstractC3898n0.m11323i(toolbar.getRootView(), charSequence);
                }
            }
        }
        this.f26726c = new C4206c(17, this);
    }

    @Override // p522w9.AbstractC11094hb
    /* JADX INFO: renamed from: a */
    public final boolean mo13622a() {
        C10551l c10551l;
        ActionMenuView actionMenuView = this.f26724a.f42434a.f1197a;
        return (actionMenuView == null || (c10551l = actionMenuView.f987o2) == null || !c10551l.m19826j()) ? false : true;
    }

    @Override // p522w9.AbstractC11094hb
    /* JADX INFO: renamed from: b */
    public final boolean mo13623b() {
        C9949m c9949m;
        C10600u3 c10600u3 = this.f26724a.f42434a.f1177H2;
        if (c10600u3 == null || (c9949m = c10600u3.f42347b) == null) {
            return false;
        }
        if (c10600u3 == null) {
            c9949m = null;
        }
        if (c9949m == null) {
            return true;
        }
        c9949m.collapseActionView();
        return true;
    }

    @Override // p522w9.AbstractC11094hb
    /* JADX INFO: renamed from: c */
    public final void mo13624c(boolean z9) {
        if (z9 == this.f26729f) {
            return;
        }
        this.f26729f = z9;
        ArrayList arrayList = this.f26730g;
        if (arrayList.size() <= 0) {
            return;
        }
        arrayList.get(0).getClass();
        throw new ClassCastException();
    }

    @Override // p522w9.AbstractC11094hb
    /* JADX INFO: renamed from: d */
    public final int mo13625d() {
        return this.f26724a.f42435b;
    }

    @Override // p522w9.AbstractC11094hb
    /* JADX INFO: renamed from: e */
    public final Context mo13626e() {
        return this.f26724a.f42434a.getContext();
    }

    @Override // p522w9.AbstractC11094hb
    /* JADX INFO: renamed from: f */
    public final boolean mo13627f() {
        C10625z3 c10625z3 = this.f26724a;
        Toolbar toolbar = c10625z3.f42434a;
        RunnableC0209u runnableC0209u = this.f26731h;
        toolbar.removeCallbacks(runnableC0209u);
        Toolbar toolbar2 = c10625z3.f42434a;
        WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
        toolbar2.postOnAnimation(runnableC0209u);
        return true;
    }

    @Override // p522w9.AbstractC11094hb
    /* JADX INFO: renamed from: g */
    public final void mo13628g() {
    }

    @Override // p522w9.AbstractC11094hb
    /* JADX INFO: renamed from: h */
    public final void mo13629h() {
        this.f26724a.f42434a.removeCallbacks(this.f26731h);
    }

    @Override // p522w9.AbstractC11094hb
    /* JADX INFO: renamed from: i */
    public final boolean mo13630i(int i11, KeyEvent keyEvent) {
        Menu menuM13639s = m13639s();
        if (menuM13639s == null) {
            return false;
        }
        menuM13639s.setQwertyMode(KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1);
        return menuM13639s.performShortcut(i11, keyEvent, 0);
    }

    @Override // p522w9.AbstractC11094hb
    /* JADX INFO: renamed from: j */
    public final boolean mo13631j(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            mo13632k();
        }
        return true;
    }

    @Override // p522w9.AbstractC11094hb
    /* JADX INFO: renamed from: k */
    public final boolean mo13632k() {
        C10551l c10551l;
        C10625z3 c10625z3 = this.f26724a;
        ActionMenuView actionMenuView = c10625z3.f42434a.f1197a;
        if (actionMenuView == null || (c10551l = actionMenuView.f987o2) == null || (c10551l.f42135m2 == null && !c10551l.m19827k())) {
            return c10625z3.f42434a.m731z();
        }
        return true;
    }

    @Override // p522w9.AbstractC11094hb
    /* JADX INFO: renamed from: l */
    public final void mo13633l(boolean z9) {
    }

    @Override // p522w9.AbstractC11094hb
    /* JADX INFO: renamed from: m */
    public final void mo13634m(boolean z9) {
        C10625z3 c10625z3 = this.f26724a;
        c10625z3.m19926a((c10625z3.f42435b & (-5)) | 4);
    }

    @Override // p522w9.AbstractC11094hb
    /* JADX INFO: renamed from: n */
    public final void mo13635n(boolean z9) {
    }

    @Override // p522w9.AbstractC11094hb
    /* JADX INFO: renamed from: o */
    public final void mo13636o() {
        C10625z3 c10625z3 = this.f26724a;
        CharSequence text = c10625z3.f42434a.getContext().getText(R.string.ai_select);
        c10625z3.f42440g = true;
        Toolbar toolbar = c10625z3.f42434a;
        c10625z3.f42441h = text;
        if ((c10625z3.f42435b & 8) != 0) {
            toolbar.setTitle(text);
            if (c10625z3.f42440g) {
                AbstractC3898n0.m11323i(toolbar.getRootView(), text);
            }
        }
    }

    @Override // p522w9.AbstractC11094hb
    /* JADX INFO: renamed from: p */
    public final void mo13637p(String str) {
        C10625z3 c10625z3 = this.f26724a;
        c10625z3.f42440g = true;
        Toolbar toolbar = c10625z3.f42434a;
        c10625z3.f42441h = str;
        if ((c10625z3.f42435b & 8) != 0) {
            toolbar.setTitle(str);
            if (c10625z3.f42440g) {
                AbstractC3898n0.m11323i(toolbar.getRootView(), str);
            }
        }
    }

    @Override // p522w9.AbstractC11094hb
    /* JADX INFO: renamed from: q */
    public final void mo13638q(CharSequence charSequence) {
        C10625z3 c10625z3 = this.f26724a;
        if (c10625z3.f42440g) {
            return;
        }
        Toolbar toolbar = c10625z3.f42434a;
        c10625z3.f42441h = charSequence;
        if ((c10625z3.f42435b & 8) != 0) {
            toolbar.setTitle(charSequence);
            if (c10625z3.f42440g) {
                AbstractC3898n0.m11323i(toolbar.getRootView(), charSequence);
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public final Menu m13639s() {
        boolean z9 = this.f26728e;
        C10625z3 c10625z3 = this.f26724a;
        if (!z9) {
            C0998f c0998f = new C0998f(5, this);
            C9809a c9809a = new C9809a(19, this);
            Toolbar toolbar = c10625z3.f42434a;
            toolbar.f1178I2 = c0998f;
            toolbar.f1179J2 = c9809a;
            ActionMenuView actionMenuView = toolbar.f1197a;
            if (actionMenuView != null) {
                actionMenuView.f988p2 = c0998f;
                actionMenuView.f989q2 = c9809a;
            }
            this.f26728e = true;
        }
        return c10625z3.f42434a.getMenu();
    }
}
