package com.samsung.android.aidrawing.generated.callback;

import android.view.View;
import p210i4.AbstractC5638l;

/* JADX INFO: loaded from: classes.dex */
public final class OnLongClickListener implements View.OnLongClickListener {

    /* JADX INFO: renamed from: a */
    public final AbstractC5638l f8940a;

    public interface Listener {
        /* JADX INFO: renamed from: b */
        boolean mo4928b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OnLongClickListener(Listener listener, int i11) {
        this.f8940a = (AbstractC5638l) listener;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.samsung.android.aidrawing.generated.callback.OnLongClickListener$Listener, i4.l] */
    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        return this.f8940a.mo4928b();
    }
}
