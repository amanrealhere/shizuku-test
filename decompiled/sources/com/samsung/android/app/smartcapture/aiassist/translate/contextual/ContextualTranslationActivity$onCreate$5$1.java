package com.samsung.android.app.smartcapture.aiassist.translate.contextual;

import android.view.MotionEvent;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6403h;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
final /* synthetic */ class ContextualTranslationActivity$onCreate$5$1 extends AbstractC6403h implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MotionEvent p3 = (MotionEvent) obj;
        AbstractC6405j.m14278f(p3, "p0");
        return Boolean.valueOf(((ContextualTranslationActivity) this.receiver).dispatchTouchEvent(p3));
    }
}
