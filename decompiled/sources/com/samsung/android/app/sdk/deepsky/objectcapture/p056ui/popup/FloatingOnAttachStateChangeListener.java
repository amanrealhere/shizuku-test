package com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.popup;

import android.view.View;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.ObjectCapturePopup;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u0016\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/popup/FloatingOnAttachStateChangeListener;", "Landroid/view/View$OnAttachStateChangeListener;", "popup", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/ObjectCapturePopup;", "<init>", "(Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/ObjectCapturePopup;)V", "objectCapturePopup", "Ljava/lang/ref/WeakReference;", "onViewAttachedToWindow", "", "v", "Landroid/view/View;", "onViewDetachedFromWindow", "deepsky-sdk-objectcapture-9.5.9_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class FloatingOnAttachStateChangeListener implements View.OnAttachStateChangeListener {
    private final WeakReference<ObjectCapturePopup> objectCapturePopup;

    public FloatingOnAttachStateChangeListener(ObjectCapturePopup objectCapturePopup) {
        this.objectCapturePopup = new WeakReference<>(objectCapturePopup);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View v5) {
        AbstractC6405j.m14278f(v5, "v");
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View v5) {
        AbstractC6405j.m14278f(v5, "v");
        if (this.objectCapturePopup.get() != null) {
            ObjectCapturePopup objectCapturePopup = this.objectCapturePopup.get();
            AbstractC6405j.m14275c(objectCapturePopup);
            objectCapturePopup.onDetachFromWindow();
        }
        v5.removeOnAttachStateChangeListener(this);
    }
}
