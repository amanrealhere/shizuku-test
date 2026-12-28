package com.samsung.android.app.sdk.deepsky.objectcapture.p056ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0013\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001d\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB%\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\u000e\u001a\u00020\rJ\u0006\u0010\u000f\u001a\u00020\rJ\u0006\u0010\u0010\u001a\u00020\u0011¨\u0006\u0012"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/DimView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "startLightDimAnimation", "", "startRemoveDimAnimation", "startDarkDimAnimation", "isShowing", "", "deepsky-sdk-objectcapture-9.5.9_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class DimView extends View {
    public DimView(Context context) {
        super(context);
    }

    public final boolean isShowing() {
        return !(getAlpha() == 0.0f);
    }

    public final void startDarkDimAnimation() {
        animate().alpha(0.3f).setDuration(200L);
    }

    public final void startLightDimAnimation() {
        setAlpha(0.0f);
        animate().alpha(0.2f).setDuration(200L);
    }

    public final void startRemoveDimAnimation() {
        animate().alpha(0.0f).setDuration(200L);
    }

    public DimView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public DimView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
