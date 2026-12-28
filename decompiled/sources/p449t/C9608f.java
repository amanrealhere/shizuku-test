package p449t;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import p464u.MenuC9962z;

/* JADX INFO: renamed from: t.f */
/* JADX INFO: loaded from: classes.dex */
public final class C9608f extends ActionMode {

    /* JADX INFO: renamed from: a */
    public final Context f39686a;

    /* JADX INFO: renamed from: b */
    public final AbstractC9604b f39687b;

    public C9608f(Context context, AbstractC9604b abstractC9604b) {
        this.f39686a = context;
        this.f39687b = abstractC9604b;
    }

    @Override // android.view.ActionMode
    public final void finish() {
        this.f39687b.mo13648c();
    }

    @Override // android.view.ActionMode
    public final View getCustomView() {
        return this.f39687b.mo13649d();
    }

    @Override // android.view.ActionMode
    public final Menu getMenu() {
        return new MenuC9962z(this.f39686a, this.f39687b.mo13650e());
    }

    @Override // android.view.ActionMode
    public final MenuInflater getMenuInflater() {
        return this.f39687b.mo13651f();
    }

    @Override // android.view.ActionMode
    public final CharSequence getSubtitle() {
        return this.f39687b.mo13652g();
    }

    @Override // android.view.ActionMode
    public final Object getTag() {
        return this.f39687b.f39672a;
    }

    @Override // android.view.ActionMode
    public final CharSequence getTitle() {
        return this.f39687b.mo13653h();
    }

    @Override // android.view.ActionMode
    public final boolean getTitleOptionalHint() {
        return this.f39687b.f39673b;
    }

    @Override // android.view.ActionMode
    public final void invalidate() {
        this.f39687b.mo13654i();
    }

    @Override // android.view.ActionMode
    public final boolean isTitleOptional() {
        return this.f39687b.mo13655j();
    }

    @Override // android.view.ActionMode
    public final void setCustomView(View view) {
        this.f39687b.mo13656k(view);
    }

    @Override // android.view.ActionMode
    public final void setSubtitle(CharSequence charSequence) {
        this.f39687b.mo13658m(charSequence);
    }

    @Override // android.view.ActionMode
    public final void setTag(Object obj) {
        this.f39687b.f39672a = obj;
    }

    @Override // android.view.ActionMode
    public final void setTitle(CharSequence charSequence) {
        this.f39687b.mo13660o(charSequence);
    }

    @Override // android.view.ActionMode
    public final void setTitleOptionalHint(boolean z9) {
        this.f39687b.mo13661p(z9);
    }

    @Override // android.view.ActionMode
    public final void setSubtitle(int i11) {
        this.f39687b.mo13657l(i11);
    }

    @Override // android.view.ActionMode
    public final void setTitle(int i11) {
        this.f39687b.mo13659n(i11);
    }
}
