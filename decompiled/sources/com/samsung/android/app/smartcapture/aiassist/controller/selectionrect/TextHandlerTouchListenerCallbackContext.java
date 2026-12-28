package com.samsung.android.app.smartcapture.aiassist.controller.selectionrect;

import android.view.MotionEvent;
import com.samsung.android.app.smartcapture.aiassist.controller.selectiontype.SelectionMethod;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/selectionrect/TextHandlerTouchListenerCallbackContext;", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class TextHandlerTouchListenerCallbackContext {

    /* JADX INFO: renamed from: a */
    public final MotionEvent f11725a;

    /* JADX INFO: renamed from: b */
    public final SelectionMethod f11726b;

    public TextHandlerTouchListenerCallbackContext(MotionEvent motionEvent, SelectionMethod decidedSelectionMethod) {
        AbstractC6405j.m14278f(motionEvent, "motionEvent");
        AbstractC6405j.m14278f(decidedSelectionMethod, "decidedSelectionMethod");
        this.f11725a = motionEvent;
        this.f11726b = decidedSelectionMethod;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextHandlerTouchListenerCallbackContext)) {
            return false;
        }
        TextHandlerTouchListenerCallbackContext textHandlerTouchListenerCallbackContext = (TextHandlerTouchListenerCallbackContext) obj;
        return AbstractC6405j.m14274b(this.f11725a, textHandlerTouchListenerCallbackContext.f11725a) && this.f11726b == textHandlerTouchListenerCallbackContext.f11726b;
    }

    public final int hashCode() {
        return this.f11726b.hashCode() + (this.f11725a.hashCode() * 31);
    }

    public final String toString() {
        return "TextHandlerTouchListenerCallbackContext(motionEvent=" + this.f11725a + ", decidedSelectionMethod=" + this.f11726b + ")";
    }
}
