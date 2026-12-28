package p491v;

import android.view.MenuItem;
import androidx.appcompat.widget.Toolbar;
import p464u.InterfaceC9945i;
import p464u.MenuC9947k;
import tm.C9809a;

/* JADX INFO: renamed from: v.s3 */
/* JADX INFO: loaded from: classes.dex */
public final class C10590s3 implements InterfaceC10566o, InterfaceC9945i {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Toolbar f42329a;

    public /* synthetic */ C10590s3(Toolbar toolbar) {
        this.f42329a = toolbar;
    }

    @Override // p464u.InterfaceC9945i
    /* JADX INFO: renamed from: a */
    public void mo13587a(MenuC9947k menuC9947k) {
        Toolbar toolbar = this.f42329a;
        C10551l c10551l = toolbar.f1197a.f987o2;
        if (c10551l == null || !c10551l.m19827k()) {
            toolbar.f1170B2.m229x(menuC9947k);
        }
        C9809a c9809a = toolbar.f1179J2;
        if (c9809a != null) {
            c9809a.mo13587a(menuC9947k);
        }
    }

    @Override // p464u.InterfaceC9945i
    /* JADX INFO: renamed from: b */
    public boolean mo13588b(MenuC9947k menuC9947k, MenuItem menuItem) {
        return false;
    }
}
