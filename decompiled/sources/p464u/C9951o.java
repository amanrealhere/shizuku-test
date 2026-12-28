package p464u;

import android.view.CollapsibleActionView;
import android.view.View;
import android.widget.FrameLayout;
import p449t.InterfaceC9605c;

/* JADX INFO: renamed from: u.o */
/* JADX INFO: loaded from: classes.dex */
public final class C9951o extends FrameLayout implements InterfaceC9605c {

    /* JADX INFO: renamed from: a */
    public final CollapsibleActionView f40791a;

    /* JADX WARN: Multi-variable type inference failed */
    public C9951o(View view) {
        super(view.getContext());
        this.f40791a = (CollapsibleActionView) view;
        addView(view);
    }
}
