package p464u;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import p005a4.C0099k;
import p228j.C5936f;
import p228j.DialogInterfaceC5952n;

/* JADX INFO: renamed from: u.g */
/* JADX INFO: loaded from: classes.dex */
public final class C9943g implements InterfaceC9959w, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a */
    public Context f40717a;

    /* JADX INFO: renamed from: b */
    public LayoutInflater f40718b;

    /* JADX INFO: renamed from: c */
    public MenuC9947k f40719c;

    /* JADX INFO: renamed from: d */
    public ExpandedMenuView f40720d;

    /* JADX INFO: renamed from: e */
    public InterfaceC9958v f40721e;

    /* JADX INFO: renamed from: f */
    public C9942f f40722f;

    public C9943g(ContextWrapper contextWrapper) {
        this.f40717a = contextWrapper;
        this.f40718b = LayoutInflater.from(contextWrapper);
    }

    @Override // p464u.InterfaceC9959w
    /* JADX INFO: renamed from: a */
    public final boolean mo19219a(C9949m c9949m) {
        return false;
    }

    @Override // p464u.InterfaceC9959w
    /* JADX INFO: renamed from: b */
    public final boolean mo19194b(SubMenuC9939c0 subMenuC9939c0) {
        boolean zHasVisibleItems = subMenuC9939c0.hasVisibleItems();
        Context context = subMenuC9939c0.f40732a;
        if (!zHasVisibleItems) {
            return false;
        }
        DialogInterfaceOnKeyListenerC9948l dialogInterfaceOnKeyListenerC9948l = new DialogInterfaceOnKeyListenerC9948l();
        dialogInterfaceOnKeyListenerC9948l.f40756a = subMenuC9939c0;
        C0099k c0099k = new C0099k(context);
        C5936f c5936f = (C5936f) c0099k.f268c;
        C9943g c9943g = new C9943g(c5936f.f26594a);
        dialogInterfaceOnKeyListenerC9948l.f40758c = c9943g;
        c9943g.f40721e = dialogInterfaceOnKeyListenerC9948l;
        subMenuC9939c0.m19225b(c9943g, context);
        C9943g c9943g2 = dialogInterfaceOnKeyListenerC9948l.f40758c;
        if (c9943g2.f40722f == null) {
            c9943g2.f40722f = new C9942f(c9943g2);
        }
        c5936f.f26607n = c9943g2.f40722f;
        c5936f.f26608o = dialogInterfaceOnKeyListenerC9948l;
        View view = subMenuC9939c0.f40746o;
        if (view != null) {
            c5936f.f26598e = view;
        } else {
            c5936f.f26596c = subMenuC9939c0.f40745n;
            c5936f.f26597d = subMenuC9939c0.f40744m;
        }
        c5936f.f26605l = dialogInterfaceOnKeyListenerC9948l;
        DialogInterfaceC5952n dialogInterfaceC5952nM322s = c0099k.m322s();
        dialogInterfaceOnKeyListenerC9948l.f40757b = dialogInterfaceC5952nM322s;
        dialogInterfaceC5952nM322s.setOnDismissListener(dialogInterfaceOnKeyListenerC9948l);
        WindowManager.LayoutParams attributes = dialogInterfaceOnKeyListenerC9948l.f40757b.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH;
        dialogInterfaceOnKeyListenerC9948l.f40757b.show();
        InterfaceC9958v interfaceC9958v = this.f40721e;
        if (interfaceC9958v == null) {
            return true;
        }
        interfaceC9958v.mo16A(subMenuC9939c0);
        return true;
    }

    @Override // p464u.InterfaceC9959w
    /* JADX INFO: renamed from: c */
    public final boolean mo19195c() {
        return false;
    }

    @Override // p464u.InterfaceC9959w
    /* JADX INFO: renamed from: d */
    public final void mo19196d(MenuC9947k menuC9947k, boolean z9) {
        InterfaceC9958v interfaceC9958v = this.f40721e;
        if (interfaceC9958v != null) {
            interfaceC9958v.mo35d(menuC9947k, z9);
        }
    }

    @Override // p464u.InterfaceC9959w
    /* JADX INFO: renamed from: e */
    public final boolean mo19220e(C9949m c9949m) {
        return false;
    }

    @Override // p464u.InterfaceC9959w
    /* JADX INFO: renamed from: f */
    public final void mo19197f(InterfaceC9958v interfaceC9958v) {
        throw null;
    }

    @Override // p464u.InterfaceC9959w
    /* JADX INFO: renamed from: g */
    public final void mo19198g() {
        C9942f c9942f = this.f40722f;
        if (c9942f != null) {
            c9942f.notifyDataSetChanged();
        }
    }

    @Override // p464u.InterfaceC9959w
    /* JADX INFO: renamed from: h */
    public final void mo19221h(Context context, MenuC9947k menuC9947k) {
        if (this.f40717a != null) {
            this.f40717a = context;
            if (this.f40718b == null) {
                this.f40718b = LayoutInflater.from(context);
            }
        }
        this.f40719c = menuC9947k;
        C9942f c9942f = this.f40722f;
        if (c9942f != null) {
            c9942f.notifyDataSetChanged();
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i11, long j11) {
        this.f40719c.m19232q(this.f40722f.getItem(i11), this, 0);
    }
}
