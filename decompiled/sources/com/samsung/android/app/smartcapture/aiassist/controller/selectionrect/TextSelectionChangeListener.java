package com.samsung.android.app.smartcapture.aiassist.controller.selectionrect;

import android.app.Activity;
import android.graphics.Point;
import android.graphics.RectF;
import android.os.Bundle;
import android.view.inputmethod.InputMethodManager;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.data.SelectionInfo;
import com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewHelper;
import com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewModel;
import com.samsung.android.app.smartcapture.aiassist.model.ScreenBoundaryInfo;
import com.samsung.android.app.smartcapture.aiassist.util.CommonUtil;
import com.samsung.android.app.smartcapture.aiassist.view.OverlayViewController;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.image.ImageUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/selectionrect/TextSelectionChangeListener;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/TextExtractionDrawHelper$OnSelectedTextChangeListener;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class TextSelectionChangeListener implements TextExtractionDrawHelper.OnSelectedTextChangeListener {

    /* JADX INFO: renamed from: a */
    public final Activity f11730a;

    /* JADX INFO: renamed from: b */
    public final CropHandlerViewModel f11731b;

    /* JADX INFO: renamed from: c */
    public final CropBoundaryHolder f11732c;

    /* JADX INFO: renamed from: d */
    public final OverlayViewController f11733d;

    /* JADX INFO: renamed from: e */
    public final TextExtractionViewModel f11734e;

    /* JADX INFO: renamed from: f */
    public final TextHandlerState f11735f;

    /* JADX INFO: renamed from: g */
    public final LoggerBase f11736g;

    public TextSelectionChangeListener(Activity activity, CropHandlerViewModel cropHandlerViewModel, CropBoundaryHolder cropBoundaryHolder, OverlayViewController overlayViewController, TextExtractionViewModel textExtractionViewModel, TextHandlerState textHandlerState) {
        AbstractC6405j.m14278f(cropHandlerViewModel, "cropHandlerViewModel");
        AbstractC6405j.m14278f(cropBoundaryHolder, "cropBoundaryHolder");
        AbstractC6405j.m14278f(textExtractionViewModel, "textExtractionViewModel");
        this.f11730a = activity;
        this.f11731b = cropHandlerViewModel;
        this.f11732c = cropBoundaryHolder;
        this.f11733d = overlayViewController;
        this.f11734e = textExtractionViewModel;
        this.f11735f = textHandlerState;
        Logger.f13199a.getClass();
        this.f11736g = Logger.Companion.m6513b("TextSelectionChangeListener");
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper.OnSelectedTextChangeListener
    public final void onChanged(String selectedText) {
        AbstractC6405j.m14278f(selectedText, "selectedText");
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper.OnSelectedTextChangeListener
    public final void onChanged(SelectionInfo selectionInfo) {
        AbstractC6405j.m14278f(selectionInfo, "selectionInfo");
        Rune.f13043a.getClass();
        boolean z9 = Rune.f13047b0;
        TextExtractionViewModel textExtractionViewModel = this.f11734e;
        Activity activity = this.f11730a;
        if (z9) {
            InputMethodManager inputMethodManager = (InputMethodManager) activity.getSystemService("input_method");
            if (DeviceUtils.m6300Y(activity)) {
                this.f11736g.mo6511c("Send AppPrivateCommand actionUpdateToolKitHbd", new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putString("newSelection", selectionInfo.getSelectedText());
                if (inputMethodManager != null) {
                    TextExtractionViewHelper textExtractionViewHelper = textExtractionViewModel.f11878Q;
                    if (textExtractionViewHelper == null) {
                        AbstractC6405j.m14283k("textExtractionViewHelper");
                        throw null;
                    }
                    inputMethodManager.sendAppPrivateCommand(textExtractionViewHelper.f11839a.f11837a, "actionUpdateToolKitHbd", bundle);
                }
            }
        }
        if (Rune.f12998D0) {
            RectF rectF = null;
            for (Point[] pointArr : selectionInfo.getSelectedPolyList()) {
                ScreenBoundaryInfo.f11993o.getClass();
                ScreenBoundaryInfo screenBoundaryInfo = ScreenBoundaryInfo.f11996r;
                RectF rectF2 = new RectF(ImageUtils.m6468e(screenBoundaryInfo != null ? screenBoundaryInfo.m5977g() : null, pointArr));
                if (rectF != null) {
                    CommonUtil.f12429a.getClass();
                    CommonUtil.m6080a(rectF, rectF2);
                } else {
                    rectF = rectF2;
                }
            }
            textExtractionViewModel.f11892l2 = rectF;
            if (this.f11735f.f11720a && textExtractionViewModel.f11890j2 && rectF != null) {
                RectF rectF3 = new RectF(rectF);
                CropBoundaryRectUtils.f11660a.getClass();
                CropBoundaryRectUtils.m5892a(rectF, activity, null);
                RectF current = this.f11732c.f11653b;
                AbstractC6405j.m14278f(current, "current");
                if (Math.abs(current.top - rectF.top) <= 2.0f) {
                    rectF.top = current.top;
                }
                if (Math.abs(current.left - rectF.left) <= 2.0f) {
                    rectF.left = current.left;
                }
                if (Math.abs(current.right - rectF.right) <= 2.0f) {
                    rectF.right = current.right;
                }
                if (Math.abs(current.bottom - rectF.bottom) <= 2.0f) {
                    rectF.bottom = current.bottom;
                }
                OverlayViewController overlayViewController = this.f11733d;
                if (overlayViewController != null) {
                    overlayViewController.m6148e(rectF, true);
                }
                this.f11731b.m5908g(rectF3, rectF);
            }
        }
    }
}
