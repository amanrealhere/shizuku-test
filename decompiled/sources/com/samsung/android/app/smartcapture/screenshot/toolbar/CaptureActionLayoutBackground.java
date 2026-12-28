package com.samsung.android.app.smartcapture.screenshot.toolbar;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\bB\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/screenshot/toolbar/CaptureActionLayoutBackground;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Companion", "screenshot_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class CaptureActionLayoutBackground extends LinearLayout {

    /* JADX INFO: renamed from: a */
    public final ColorBackgroundRenderer f15187a;

    /* JADX INFO: renamed from: b */
    public final boolean f15188b;

    /* JADX INFO: renamed from: c */
    public final ColorConfig f15189c;

    /* JADX INFO: renamed from: d */
    public final ColorConfig f15190d;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/screenshot/toolbar/CaptureActionLayoutBackground$Companion;", "", "<init>", "()V", "DEFAULT_ALPHA", "", "screenshot_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CaptureActionLayoutBackground(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        AbstractC6405j.m14278f(context, "context");
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        AbstractC6405j.m14278f(canvas, "canvas");
        this.f15187a.m7445b(canvas, this.f15188b ? this.f15190d : this.f15189c);
        super.onDraw(canvas);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CaptureActionLayoutBackground(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        AbstractC6405j.m14278f(context, "context");
        this.f15187a = new ColorBackgroundRenderer(this, 1.0f);
        this.f15188b = DeviceUtils.m6321j0(context);
        this.f15189c = new ColorConfig(new PointF(0.48f, 0.0f), 1.5f, new PointF(0.3f, 1.53f), 0.7f, new PointF(0.75f, 1.3f), 0.7f);
        this.f15190d = new ColorConfig(new PointF(0.55f, -0.7f), 1.4f, new PointF(0.2f, 1.63f), 1.3f, new PointF(0.85f, 1.53f), 0.3f);
        setWillNotDraw(false);
    }

    public /* synthetic */ CaptureActionLayoutBackground(Context context, AttributeSet attributeSet, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet);
    }
}
