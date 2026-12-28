package com.samsung.android.app.smartcapture.aiassist.controller.capsule.layout;

import android.content.Context;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.ToolbarBackground;
import com.samsung.android.app.smartcapture.aiassist.p061vi.util.DimensionUtilsKt;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.sesl.AIPresenceView.AIPresenceViewPreset;
import com.samsung.android.sesl.AIPresenceView.PresetType;
import com.samsung.android.sesl.widget.AIPresenceView;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/layout/ToolbarLayoutManager;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/layout/AbstractLayoutManager;", "<init>", "()V", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ToolbarLayoutManager extends AbstractLayoutManager {

    /* JADX INFO: renamed from: a */
    public int f11081a;

    /* JADX INFO: renamed from: b */
    public LinearLayout f11082b;

    /* JADX INFO: renamed from: c */
    public FrameLayout f11083c;

    /* JADX INFO: renamed from: d */
    public int f11084d;

    /* JADX INFO: renamed from: e */
    public int f11085e;

    /* JADX INFO: renamed from: f */
    public int f11086f;

    /* JADX INFO: renamed from: g */
    public RectF f11087g;

    @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/layout/ToolbarLayoutManager$Companion;", "", "<init>", "()V", "TOOLBAR_OUTSIDE_BOTTOM", "", "TOOLBAR_OUTSIDE_TOP", "TOOLBAR_OUTSIDE_BOTTOM_WITH_CAPSULE", "TOOLBAR_INSIDE", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    /* JADX INFO: renamed from: b */
    public final int m5779b() {
        int dimensionPixelSize = m5780c().getResources().getDimensionPixelSize(R.dimen.ai_select_toolbar_layout_icon_margin_between_capsule);
        int dimensionPixelSize2 = m5780c().getResources().getDimensionPixelSize(R.dimen.ai_select_toolbar_layout_button_height_width);
        int iM6136a = (int) DimensionUtilsKt.m6136a(10.0f);
        int i11 = this.f11086f;
        return (i11 * 2 * dimensionPixelSize) + (dimensionPixelSize2 * i11) + iM6136a;
    }

    /* JADX INFO: renamed from: c */
    public final LinearLayout m5780c() {
        LinearLayout linearLayout = this.f11082b;
        if (linearLayout != null) {
            return linearLayout;
        }
        AbstractC6405j.m14283k("toolbarLayout");
        throw null;
    }

    /* JADX INFO: renamed from: d */
    public final void m5781d(Context context) {
        if (!Rune.f13068j0) {
            ToolbarBackground toolbarBackground = (ToolbarBackground) m5780c().findViewById(R.id.toolbar_background_color_view);
            if (toolbarBackground != null) {
                toolbarBackground.setElevation(context.getResources().getDimension(R.dimen.ai_select_capsule_elevation));
                return;
            }
            return;
        }
        m5780c().setBackgroundDrawable(new ColorDrawable(0));
        ((ToolbarBackground) m5780c().findViewById(R.id.toolbar_background_color_view)).setVisibility(8);
        AIPresenceView aIPresenceView = (AIPresenceView) m5780c().findViewById(R.id.nudgeView);
        if (aIPresenceView != null) {
            AIPresenceView.Preset preset = AIPresenceViewPreset.INSTANCE.getPreset(PresetType.NUDGE);
            if (preset != null) {
                aIPresenceView.setLightsViewData(preset.getLights(), preset.getViewData());
            }
            aIPresenceView.setClipToOutline(true);
        }
    }
}
