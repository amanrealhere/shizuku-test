package com.samsung.android.app.smartcapture.pinscreen.view;

import android.content.Context;
import android.graphics.Point;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.pinscreen.util.PinLogger;
import com.samsung.android.app.smartcapture.pinscreen.util.PinLoggerImpl;
import com.samsung.android.sesl.token.SeslTokenTypography;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p264kj.ViewOnApplyWindowInsetsListenerC6364b;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u00002\u00020\u0001:\u0002\u001a\u001bJ\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0010\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0016\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0019\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015¨\u0006\u001c"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/pinscreen/view/TrashBoxLayout;", "Landroid/widget/FrameLayout;", "Lcom/samsung/android/app/smartcapture/pinscreen/view/TrashBoxLayout$TrashBoxAnimationListener;", "listener", "", "setAnimationListener", "(Lcom/samsung/android/app/smartcapture/pinscreen/view/TrashBoxLayout$TrashBoxAnimationListener;)V", "", "isShow", "setTrashboxVisibility", "(Z)V", "Landroid/graphics/Point;", "c", "Landroid/graphics/Point;", "getTrashBoxLocation", "()Landroid/graphics/Point;", "trashBoxLocation", "", "d", "I", "getTrashButtonHeight", "()I", "trashButtonHeight", "e", "getTrashButtonWidth", "trashButtonWidth", "TrashBoxAnimationListener", "Companion", "pinscreen_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class TrashBoxLayout extends FrameLayout {

    /* JADX INFO: renamed from: H */
    public static final /* synthetic */ int f13863H = 0;

    /* JADX INFO: renamed from: a */
    public final View f13864a;

    /* JADX INFO: renamed from: b */
    public final View f13865b;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Point trashBoxLocation;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final int trashButtonHeight;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final int trashButtonWidth;

    /* JADX INFO: renamed from: f */
    public TrashBoxAnimationListener f13869f;

    /* JADX INFO: renamed from: s */
    public final PathInterpolator f13870s;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/pinscreen/view/TrashBoxLayout$Companion;", "", "<init>", "()V", "TAG", "", "pinscreen_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/pinscreen/view/TrashBoxLayout$TrashBoxAnimationListener;", "", "pinscreen_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public interface TrashBoxAnimationListener {
    }

    static {
        new Companion(0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrashBoxLayout(Context context) {
        super(context, null);
        AbstractC6405j.m14278f(context, "context");
        PinLogger.f13827a.getClass();
        PinLoggerImpl pinLoggerImplM6994a = PinLogger.Companion.m6994a("TrashBoxLayout");
        this.trashBoxLocation = new Point();
        this.f13870s = new PathInterpolator(0.22f, 0.25f, 0.0f, 1.0f);
        pinLoggerImplM6994a.mo6511c("init trash box view", new Object[0]);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.trash_box_layout, (ViewGroup) null);
        AbstractC6405j.m14277e(viewInflate, "inflate(...)");
        this.f13864a = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R.id.trash_box_container);
        AbstractC6405j.m14277e(viewFindViewById, "findViewById(...)");
        this.f13865b = viewFindViewById;
        viewFindViewById.measure(0, 0);
        this.trashButtonHeight = viewFindViewById.getMeasuredHeight();
        int measuredWidth = viewFindViewById.getMeasuredWidth();
        this.trashButtonWidth = measuredWidth;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(measuredWidth, -2);
        layoutParams.gravity = 1;
        addView(viewInflate, layoutParams);
        viewInflate.setOnApplyWindowInsetsListener(new ViewOnApplyWindowInsetsListenerC6364b(0, this));
    }

    /* JADX INFO: renamed from: a */
    public final void m7005a(boolean z9) {
        float f11;
        float f12 = 0.95f;
        View view = this.f13864a;
        if (z9) {
            view.setScaleX(0.95f);
            view.setScaleY(0.95f);
            view.setAlpha(0.95f);
            view.animate().cancel();
            setTrashboxVisibility(true);
            TextView textView = (TextView) view.findViewById(R.id.trash_box_text);
            float f13 = getContext().getResources().getConfiguration().fontScale;
            float dimensionPixelOffset = getContext().getResources().getDimensionPixelOffset(R.dimen.remove_button_text_size);
            if (f13 > 1.3f) {
                textView.setTextSize(0, (dimensionPixelOffset / f13) * 1.3f);
            } else {
                textView.setTextSize(0, dimensionPixelOffset);
            }
            f12 = 1.0f;
            f11 = 1.0f;
        } else {
            f11 = 0.0f;
        }
        view.animate().cancel();
        view.animate().scaleX(f12).scaleY(f12).alpha(f11).setDuration(SeslTokenTypography.FontWeight.basic_token_sys_font_weight_400_regular).setStartDelay(0L).setInterpolator(this.f13870s).withLayer().start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return false;
    }

    public final Point getTrashBoxLocation() {
        return this.trashBoxLocation;
    }

    public final int getTrashButtonHeight() {
        return this.trashButtonHeight;
    }

    public final int getTrashButtonWidth() {
        return this.trashButtonWidth;
    }

    public final void setAnimationListener(TrashBoxAnimationListener listener) {
        AbstractC6405j.m14278f(listener, "listener");
        this.f13869f = listener;
    }

    public final void setTrashboxVisibility(boolean isShow) {
        View view = this.f13864a;
        if (isShow) {
            view.setVisibility(0);
        } else {
            view.setVisibility(4);
        }
    }
}
