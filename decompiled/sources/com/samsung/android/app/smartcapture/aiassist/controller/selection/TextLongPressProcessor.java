package com.samsung.android.app.smartcapture.aiassist.controller.selection;

import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropBoundaryRectController;
import com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewModel;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/selection/TextLongPressProcessor;", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class TextLongPressProcessor {

    /* JADX INFO: renamed from: a */
    public final CropBoundaryRectController f11647a;

    /* JADX INFO: renamed from: b */
    public final TextExtractionViewModel f11648b;

    /* JADX INFO: renamed from: c */
    public final LoggerBase f11649c;

    public TextLongPressProcessor(CropBoundaryRectController cropBoundaryRectController, TextExtractionViewModel textExtractionViewModel) {
        AbstractC6405j.m14278f(cropBoundaryRectController, "cropBoundaryRectController");
        this.f11647a = cropBoundaryRectController;
        this.f11648b = textExtractionViewModel;
        Logger.f13199a.getClass();
        this.f11649c = Logger.Companion.m6513b("TextLongPressProcessor");
    }
}
