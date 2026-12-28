package p228j;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import aq.C0726b0;
import java.lang.ref.WeakReference;
import p143f9.C4679l;
import p449t.AbstractC9604b;
import p449t.C9611i;
import p464u.InterfaceC9945i;
import p464u.MenuC9947k;
import p491v.C10551l;

/* JADX INFO: renamed from: j.q0 */
/* JADX INFO: loaded from: classes.dex */
public final class C5959q0 extends AbstractC9604b implements InterfaceC9945i {

    /* JADX INFO: renamed from: c */
    public final Context f26748c;

    /* JADX INFO: renamed from: d */
    public final MenuC9947k f26749d;

    /* JADX INFO: renamed from: e */
    public C4679l f26750e;

    /* JADX INFO: renamed from: f */
    public WeakReference f26751f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C5961r0 f26752s;

    public C5959q0(C5961r0 c5961r0, Context context, C4679l c4679l) {
        this.f26752s = c5961r0;
        this.f26748c = context;
        this.f26750e = c4679l;
        MenuC9947k menuC9947k = new MenuC9947k(context);
        menuC9947k.f40743l = 1;
        this.f26749d = menuC9947k;
        menuC9947k.f40736e = this;
    }

    @Override // p464u.InterfaceC9945i
    /* JADX INFO: renamed from: a */
    public final void mo13587a(MenuC9947k menuC9947k) {
        if (this.f26750e == null) {
            return;
        }
        mo13654i();
        C10551l c10551l = this.f26752s.f26760f.f927d;
        if (c10551l != null) {
            c10551l.m19830o();
        }
    }

    @Override // p464u.InterfaceC9945i
    /* JADX INFO: renamed from: b */
    public final boolean mo13588b(MenuC9947k menuC9947k, MenuItem menuItem) {
        C4679l c4679l = this.f26750e;
        if (c4679l != null) {
            return ((C0726b0) c4679l.f22897b).m2244b0(this, menuItem);
        }
        return false;
    }

    @Override // p449t.AbstractC9604b
    /* JADX INFO: renamed from: c */
    public final void mo13648c() {
        C5961r0 c5961r0 = this.f26752s;
        if (c5961r0.f26763i != this) {
            return;
        }
        if (c5961r0.f26770p) {
            c5961r0.f26764j = this;
            c5961r0.f26765k = this.f26750e;
        } else {
            this.f26750e.m12137J(this);
        }
        this.f26750e = null;
        c5961r0.m13664s(false);
        ActionBarContextView actionBarContextView = c5961r0.f26760f;
        if (actionBarContextView.f921M == null) {
            actionBarContextView.m637e();
        }
        c5961r0.f26757c.setHideOnContentScrollEnabled(c5961r0.f26775u);
        c5961r0.f26763i = null;
    }

    @Override // p449t.AbstractC9604b
    /* JADX INFO: renamed from: d */
    public final View mo13649d() {
        WeakReference weakReference = this.f26751f;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // p449t.AbstractC9604b
    /* JADX INFO: renamed from: e */
    public final MenuC9947k mo13650e() {
        return this.f26749d;
    }

    @Override // p449t.AbstractC9604b
    /* JADX INFO: renamed from: f */
    public final MenuInflater mo13651f() {
        return new C9611i(this.f26748c);
    }

    @Override // p449t.AbstractC9604b
    /* JADX INFO: renamed from: g */
    public final CharSequence mo13652g() {
        return this.f26752s.f26760f.getSubtitle();
    }

    @Override // p449t.AbstractC9604b
    /* JADX INFO: renamed from: h */
    public final CharSequence mo13653h() {
        return this.f26752s.f26760f.getTitle();
    }

    @Override // p449t.AbstractC9604b
    /* JADX INFO: renamed from: i */
    public final void mo13654i() {
        if (this.f26752s.f26763i != this) {
            return;
        }
        MenuC9947k menuC9947k = this.f26749d;
        menuC9947k.m19238w();
        try {
            this.f26750e.m12138K(this, menuC9947k);
        } finally {
            menuC9947k.m19237v();
        }
    }

    @Override // p449t.AbstractC9604b
    /* JADX INFO: renamed from: j */
    public final boolean mo13655j() {
        return this.f26752s.f26760f.f935m2;
    }

    @Override // p449t.AbstractC9604b
    /* JADX INFO: renamed from: k */
    public final void mo13656k(View view) {
        this.f26752s.f26760f.setCustomView(view);
        this.f26751f = new WeakReference(view);
    }

    @Override // p449t.AbstractC9604b
    /* JADX INFO: renamed from: l */
    public final void mo13657l(int i11) {
        mo13658m(this.f26752s.f26755a.getResources().getString(i11));
    }

    @Override // p449t.AbstractC9604b
    /* JADX INFO: renamed from: m */
    public final void mo13658m(CharSequence charSequence) {
        this.f26752s.f26760f.setSubtitle(charSequence);
    }

    @Override // p449t.AbstractC9604b
    /* JADX INFO: renamed from: n */
    public final void mo13659n(int i11) {
        mo13660o(this.f26752s.f26755a.getResources().getString(i11));
    }

    @Override // p449t.AbstractC9604b
    /* JADX INFO: renamed from: o */
    public final void mo13660o(CharSequence charSequence) {
        this.f26752s.f26760f.setTitle(charSequence);
    }

    @Override // p449t.AbstractC9604b
    /* JADX INFO: renamed from: p */
    public final void mo13661p(boolean z9) {
        this.f39673b = z9;
        this.f26752s.f26760f.setTitleOptional(z9);
    }
}
