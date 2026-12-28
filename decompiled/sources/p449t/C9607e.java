package p449t;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import aq.C0726b0;
import java.lang.ref.WeakReference;
import p143f9.C4679l;
import p464u.InterfaceC9945i;
import p464u.MenuC9947k;
import p491v.C10551l;

/* JADX INFO: renamed from: t.e */
/* JADX INFO: loaded from: classes.dex */
public final class C9607e extends AbstractC9604b implements InterfaceC9945i {

    /* JADX INFO: renamed from: H */
    public MenuC9947k f39680H;

    /* JADX INFO: renamed from: c */
    public Context f39681c;

    /* JADX INFO: renamed from: d */
    public ActionBarContextView f39682d;

    /* JADX INFO: renamed from: e */
    public C4679l f39683e;

    /* JADX INFO: renamed from: f */
    public WeakReference f39684f;

    /* JADX INFO: renamed from: s */
    public boolean f39685s;

    @Override // p464u.InterfaceC9945i
    /* JADX INFO: renamed from: a */
    public final void mo13587a(MenuC9947k menuC9947k) {
        mo13654i();
        C10551l c10551l = this.f39682d.f927d;
        if (c10551l != null) {
            c10551l.m19830o();
        }
    }

    @Override // p464u.InterfaceC9945i
    /* JADX INFO: renamed from: b */
    public final boolean mo13588b(MenuC9947k menuC9947k, MenuItem menuItem) {
        return ((C0726b0) this.f39683e.f22897b).m2244b0(this, menuItem);
    }

    @Override // p449t.AbstractC9604b
    /* JADX INFO: renamed from: c */
    public final void mo13648c() {
        if (this.f39685s) {
            return;
        }
        this.f39685s = true;
        this.f39683e.m12137J(this);
    }

    @Override // p449t.AbstractC9604b
    /* JADX INFO: renamed from: d */
    public final View mo13649d() {
        WeakReference weakReference = this.f39684f;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // p449t.AbstractC9604b
    /* JADX INFO: renamed from: e */
    public final MenuC9947k mo13650e() {
        return this.f39680H;
    }

    @Override // p449t.AbstractC9604b
    /* JADX INFO: renamed from: f */
    public final MenuInflater mo13651f() {
        return new C9611i(this.f39682d.getContext());
    }

    @Override // p449t.AbstractC9604b
    /* JADX INFO: renamed from: g */
    public final CharSequence mo13652g() {
        return this.f39682d.getSubtitle();
    }

    @Override // p449t.AbstractC9604b
    /* JADX INFO: renamed from: h */
    public final CharSequence mo13653h() {
        return this.f39682d.getTitle();
    }

    @Override // p449t.AbstractC9604b
    /* JADX INFO: renamed from: i */
    public final void mo13654i() {
        this.f39683e.m12138K(this, this.f39680H);
    }

    @Override // p449t.AbstractC9604b
    /* JADX INFO: renamed from: j */
    public final boolean mo13655j() {
        return this.f39682d.f935m2;
    }

    @Override // p449t.AbstractC9604b
    /* JADX INFO: renamed from: k */
    public final void mo13656k(View view) {
        this.f39682d.setCustomView(view);
        this.f39684f = view != null ? new WeakReference(view) : null;
    }

    @Override // p449t.AbstractC9604b
    /* JADX INFO: renamed from: l */
    public final void mo13657l(int i11) {
        mo13658m(this.f39681c.getString(i11));
    }

    @Override // p449t.AbstractC9604b
    /* JADX INFO: renamed from: m */
    public final void mo13658m(CharSequence charSequence) {
        this.f39682d.setSubtitle(charSequence);
    }

    @Override // p449t.AbstractC9604b
    /* JADX INFO: renamed from: n */
    public final void mo13659n(int i11) {
        mo13660o(this.f39681c.getString(i11));
    }

    @Override // p449t.AbstractC9604b
    /* JADX INFO: renamed from: o */
    public final void mo13660o(CharSequence charSequence) {
        this.f39682d.setTitle(charSequence);
    }

    @Override // p449t.AbstractC9604b
    /* JADX INFO: renamed from: p */
    public final void mo13661p(boolean z9) {
        this.f39673b = z9;
        this.f39682d.setTitleOptional(z9);
    }
}
