package p464u;

import androidx.appcompat.view.menu.ActionMenuItemView;
import p491v.AbstractViewOnTouchListenerC10568o1;
import p491v.C10526g;
import p491v.C10531h;

/* JADX INFO: renamed from: u.b */
/* JADX INFO: loaded from: classes.dex */
public final class C9936b extends AbstractViewOnTouchListenerC10568o1 {

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ ActionMenuItemView f40687M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9936b(ActionMenuItemView actionMenuItemView) {
        super(actionMenuItemView);
        this.f40687M = actionMenuItemView;
    }

    @Override // p491v.AbstractViewOnTouchListenerC10568o1
    /* JADX INFO: renamed from: b */
    public final InterfaceC9935a0 mo19192b() {
        C10526g c10526g;
        AbstractC9938c abstractC9938c = this.f40687M.f878f;
        if (abstractC9938c == null || (c10526g = ((C10531h) abstractC9938c).f42062a.f42134l2) == null) {
            return null;
        }
        return c10526g.m19245a();
    }

    @Override // p491v.AbstractViewOnTouchListenerC10568o1
    /* JADX INFO: renamed from: c */
    public final boolean mo19193c() {
        InterfaceC9935a0 interfaceC9935a0Mo19192b;
        ActionMenuItemView actionMenuItemView = this.f40687M;
        InterfaceC9946j interfaceC9946j = actionMenuItemView.f876d;
        return interfaceC9946j != null && interfaceC9946j.mo630b(actionMenuItemView.f873a) && (interfaceC9935a0Mo19192b = mo19192b()) != null && interfaceC9935a0Mo19192b.isShowing();
    }
}
