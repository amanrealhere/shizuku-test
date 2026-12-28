package com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.popup;

import android.content.Context;
import android.util.Size;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ListView;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.ObjectCapturePopup;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0014J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u000eH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/popup/OverflowPanel;", "Landroid/widget/ListView;", "context", "Landroid/content/Context;", "popup", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/ObjectCapturePopup;", "<init>", "(Landroid/content/Context;Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/ObjectCapturePopup;)V", "onMeasure", "", "widthMeasureSpec", "", "heightMeasureSpecRaw", "dispatchTouchEvent", "", "ev", "Landroid/view/MotionEvent;", "awakenScrollBars", "deepsky-sdk-objectcapture-9.5.9_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class OverflowPanel extends ListView {
    private final ObjectCapturePopup popup;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OverflowPanel(Context context, ObjectCapturePopup popup) {
        super(context);
        AbstractC6405j.m14278f(popup, "popup");
        this.popup = popup;
        setScrollBarDefaultDelayBeforeFade(ViewConfiguration.getScrollDefaultDelay() * 3);
    }

    @Override // android.view.View
    public boolean awakenScrollBars() {
        return super.awakenScrollBars();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent ev2) {
        AbstractC6405j.m14278f(ev2, "ev");
        if (canScrollVertically(1) || canScrollVertically(-1)) {
            this.popup.setScrolling(true);
        }
        if (this.popup.isOverflowAnimating()) {
            return true;
        }
        return super.dispatchTouchEvent(ev2);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpecRaw) {
        Size overflowPanelSize = this.popup.getOverflowPanelSize();
        AbstractC6405j.m14275c(overflowPanelSize);
        super.onMeasure(widthMeasureSpec, View.MeasureSpec.makeMeasureSpec(overflowPanelSize.getHeight() - this.popup.getOverflowButtonSize().getHeight(), 1073741824));
    }
}
