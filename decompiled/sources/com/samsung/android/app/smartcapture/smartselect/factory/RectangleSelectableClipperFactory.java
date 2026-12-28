package com.samsung.android.app.smartcapture.smartselect.factory;

import android.content.Context;
import com.samsung.android.app.smartcapture.smartselect.SmartClipMainService;
import com.samsung.android.app.smartcapture.smartselect.intentbuilder.IntentBuilder;
import com.samsung.android.app.smartcapture.smartselect.intentbuilder.RectangleIntentBuilder;
import com.samsung.android.app.smartcapture.smartselect.view.CropView;
import com.samsung.android.app.smartcapture.smartselect.view.CropViewSelectListener;
import com.samsung.android.app.smartcapture.smartselect.view.RectangleSelectableCropView;

/* JADX INFO: loaded from: classes.dex */
public class RectangleSelectableClipperFactory extends SelectableActionFactory implements ClipperFactoryHelper {
    @Override // com.samsung.android.app.smartcapture.smartselect.factory.ClipperFactory
    /* JADX INFO: renamed from: c */
    public final IntentBuilder mo7650c(Context context) {
        return new RectangleIntentBuilder(context, m7647g());
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.factory.ClipperFactory
    /* JADX INFO: renamed from: d */
    public final CropView mo7651d(Context context, SmartClipMainService smartClipMainService, CropViewSelectListener cropViewSelectListener) {
        return new RectangleSelectableCropView(context, smartClipMainService, cropViewSelectListener);
    }
}
