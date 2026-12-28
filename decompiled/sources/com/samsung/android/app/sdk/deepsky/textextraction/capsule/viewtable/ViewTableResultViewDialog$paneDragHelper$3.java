package com.samsung.android.app.sdk.deepsky.textextraction.capsule.viewtable;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6403h;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
public /* synthetic */ class ViewTableResultViewDialog$paneDragHelper$3 extends AbstractC6403h implements Function1 {
    public ViewTableResultViewDialog$paneDragHelper$3(Object obj) {
        super(1, 0, ViewTableResultViewDialog.class, obj, "onPaneFling", "onPaneFling(Z)V");
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke(((Boolean) obj).booleanValue());
        return Unit.f28134a;
    }

    public final void invoke(boolean z9) {
        ((ViewTableResultViewDialog) this.receiver).onPaneFling(z9);
    }
}
