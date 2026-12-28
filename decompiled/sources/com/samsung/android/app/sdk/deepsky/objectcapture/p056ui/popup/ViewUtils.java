package com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.popup;

import android.util.Size;
import android.view.View;
import android.view.ViewGroup;
import com.samsung.android.app.routine.CaptureRoutineContract;
import com.samsung.android.sdk.globalpostprocmgr.parameter.IParameterKey;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J \u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0007J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0005H\u0007J\u0018\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0018\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0007¨\u0006\u0010"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/popup/ViewUtils;", "", "<init>", "()V", "measure", "Landroid/util/Size;", "view", "Landroid/view/View;", "setSize", "", IParameterKey.SRC_WIDTH, "", IParameterKey.SRC_HEIGHT, CaptureRoutineContract.Tool.PARAM_SIZE, "setWidth", "setHeight", "deepsky-sdk-objectcapture-9.5.9_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class ViewUtils {
    public static final ViewUtils INSTANCE = new ViewUtils();

    private ViewUtils() {
    }

    public static final Size measure(View view) {
        AbstractC6405j.m14278f(view, "view");
        view.measure(0, 0);
        return new Size(view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    public static final void setHeight(View view, int height) {
        AbstractC6405j.m14278f(view, "view");
        setSize(view, view.getLayoutParams().width, height);
    }

    public static final void setSize(View view, int width, int height) {
        AbstractC6405j.m14278f(view, "view");
        view.setMinimumWidth(width);
        view.setMinimumHeight(height);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(0, 0);
        }
        layoutParams.width = width;
        layoutParams.height = height;
        view.setLayoutParams(layoutParams);
    }

    public static final void setWidth(View view, int width) {
        AbstractC6405j.m14278f(view, "view");
        setSize(view, width, view.getLayoutParams().height);
    }

    public static final void setSize(View view, Size size) {
        AbstractC6405j.m14278f(view, "view");
        AbstractC6405j.m14278f(size, "size");
        setSize(view, size.getWidth(), size.getHeight());
    }
}
