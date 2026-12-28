package p081d2;

import android.content.ClipboardManager;
import android.content.Context;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: d2.i */
/* JADX INFO: loaded from: classes.dex */
public final class C3754i implements InterfaceC3724a1 {

    /* JADX INFO: renamed from: a */
    public final ClipboardManager f20039a;

    public C3754i(Context context) {
        Object systemService = context.getSystemService("clipboard");
        AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        this.f20039a = (ClipboardManager) systemService;
    }
}
