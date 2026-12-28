package com.samsung.android.aidrawing.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.samsung.android.aidrawing.common.flow.FlowFactory;
import com.samsung.android.aidrawing.common.flow.share.FlowEvent;
import com.samsung.android.aidrawing.common.logging.Logger;
import com.samsung.android.aidrawing.databinding.RootLayoutBinding;
import com.samsung.android.aidrawing.view.anim.ButtonAnimator;
import com.samsung.android.app.smartcapture.R;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p210i4.AbstractC5631e;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0016\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u001c\u001a\u00020\u00178\u0006X\u0086D¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m14256d2 = {"Lcom/samsung/android/aidrawing/view/RootLayout;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/graphics/Bitmap;", "bitmap", "", "setImage", "(Landroid/graphics/Bitmap;)V", "Lcom/samsung/android/aidrawing/databinding/RootLayoutBinding;", "n2", "Lcom/samsung/android/aidrawing/databinding/RootLayoutBinding;", "getBinding", "()Lcom/samsung/android/aidrawing/databinding/RootLayoutBinding;", "binding", "", "o2", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "TAG", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class RootLayout extends ConstraintLayout {

    /* JADX INFO: renamed from: n2, reason: from kotlin metadata */
    public final RootLayoutBinding binding;

    /* JADX INFO: renamed from: o2, reason: from kotlin metadata */
    public final String TAG;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RootLayout(Context context) {
        this(context, null);
        AbstractC6405j.m14278f(context, "context");
    }

    public final RootLayoutBinding getBinding() {
        return this.binding;
    }

    public final String getTAG() {
        return this.TAG;
    }

    public final void setImage(Bitmap bitmap) {
        FlowFactory.f8474a.getClass();
        FlowFactory.f8475b.f8631P.m4815E(bitmap);
        FlowFactory.f8476c.f8552d.m4809a(FlowEvent.UpdateFooterViewVisibility.f8540a, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RootLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        AbstractC6405j.m14278f(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RootLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        AbstractC6405j.m14278f(context, "context");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int i12 = RootLayoutBinding.f8887n2;
        RootLayoutBinding rootLayoutBinding = (RootLayoutBinding) AbstractC5631e.m13150c(layoutInflaterFrom, R.layout.root_layout, this, true);
        AbstractC6405j.m14277e(rootLayoutBinding, "inflate(...)");
        this.binding = rootLayoutBinding;
        this.TAG = "RootLayout";
        Logger.f8663a.getClass();
        Logger.Companion companion = Logger.Companion.f8664a;
        new ButtonAnimator();
    }
}
