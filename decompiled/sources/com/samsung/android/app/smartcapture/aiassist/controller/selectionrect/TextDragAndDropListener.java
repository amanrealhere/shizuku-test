package com.samsung.android.app.smartcapture.aiassist.controller.selectionrect;

import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p526wg.C11450b;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/selectionrect/TextDragAndDropListener;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/TextExtractionDrawHelper$DragAndDropListener;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class TextDragAndDropListener implements TextExtractionDrawHelper.DragAndDropListener {

    /* JADX INFO: renamed from: a */
    public final Function1 f11719a;

    public TextDragAndDropListener(C11450b closingServiceCallback) {
        AbstractC6405j.m14278f(closingServiceCallback, "closingServiceCallback");
        this.f11719a = closingServiceCallback;
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper.DragAndDropListener
    public final void onDragAndDropStart() {
        this.f11719a.invoke(Boolean.TRUE);
    }
}
