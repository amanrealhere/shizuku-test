package com.samsung.android.aidrawing.common.utils;

import android.content.Context;
import android.content.res.Resources;
import android.provider.Settings;
import com.samsung.android.aidrawing.common.flow.FlowFactory;
import com.samsung.android.app.smartcapture.R;
import kotlin.Metadata;
import p257k3.AbstractC6317a;
import p566xx.AbstractC12172v;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0003\u0006\u0007\b¨\u0006\t"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/utils/BarHeightParams;", "", "Companion", "BarTypeParams", "TabletTypeParams", "FoldTypeParams", "Lcom/samsung/android/aidrawing/common/utils/BarHeightParams$BarTypeParams;", "Lcom/samsung/android/aidrawing/common/utils/BarHeightParams$FoldTypeParams;", "Lcom/samsung/android/aidrawing/common/utils/BarHeightParams$TabletTypeParams;", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public abstract class BarHeightParams {

    /* JADX INFO: renamed from: a */
    public final Context f8696a;

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/utils/BarHeightParams$BarTypeParams;", "Lcom/samsung/android/aidrawing/common/utils/BarHeightParams;", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class BarTypeParams extends BarHeightParams {

        /* JADX INFO: renamed from: b */
        public final Context f8697b;

        /* JADX INFO: renamed from: c */
        public final boolean f8698c;

        /* JADX INFO: renamed from: d */
        public final boolean f8699d;

        /* JADX INFO: renamed from: e */
        public final boolean f8700e;

        /* JADX INFO: renamed from: f */
        public final Integer f8701f;

        /* JADX INFO: renamed from: g */
        public final boolean f8702g;

        public BarTypeParams(Context context, boolean z9, boolean z11, boolean z12, Integer num) {
            super(context);
            this.f8697b = context;
            this.f8698c = z9;
            this.f8699d = z11;
            this.f8700e = z12;
            this.f8701f = num;
            FlowFactory.f8474a.getClass();
            this.f8702g = ((Boolean) FlowFactory.f8475b.f8632Q.f8586G.f21943a.getValue()).booleanValue();
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0020  */
        /* JADX WARN: Code duplicated, block: B:7:0x0018  */
        /* JADX WARN: Code duplicated, block: B:9:0x001e  */
        @Override // com.samsung.android.aidrawing.common.utils.BarHeightParams
        /* JADX INFO: renamed from: d */
        public final int mo4872d() {
            boolean z9;
            boolean z11;
            boolean z12;
            boolean z13;
            Integer num;
            DisplayUtils.f8715a.getClass();
            if (DisplayUtils.m4896h()) {
                DeviceUtils.f8709a.getClass();
                if (!DeviceUtils.m4883b()) {
                    z9 = this.f8700e;
                    z11 = this.f8702g;
                    if (z11 == z9) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    z13 = this.f8699d;
                    num = this.f8701f;
                    if (!z13 && !DisplayUtils.m4896h()) {
                        return BarHeightParams.m4869a(this, num, false, 2);
                    }
                    if (DisplayUtils.m4896h() && z12) {
                        return BarHeightParams.m4869a(this, num, z11, 4);
                    }
                }
            } else {
                z9 = this.f8700e;
                z11 = this.f8702g;
                if (z11 == z9) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = this.f8699d;
                num = this.f8701f;
                if (!z13) {
                }
                if (DisplayUtils.m4896h()) {
                    return BarHeightParams.m4869a(this, num, z11, 4);
                }
            }
            return 0;
        }

        @Override // com.samsung.android.aidrawing.common.utils.BarHeightParams
        /* JADX INFO: renamed from: e */
        public final int mo4873e() {
            DisplayUtils.f8715a.getClass();
            boolean zM4895g = DisplayUtils.m4895g();
            Context context = this.f8697b;
            if (zM4895g) {
                if (DisplayUtils.m4896h()) {
                    DeviceUtils.f8709a.getClass();
                    if (!DeviceUtils.m4883b() || !DisplayUtils.m4896h()) {
                        boolean z9 = this.f8702g;
                        boolean z11 = this.f8699d;
                        boolean z12 = (z9 || z11) ? false : true;
                        boolean z13 = Settings.Global.getInt(context.getContentResolver(), "navigation_bar_gesture_while_hidden", 0) != 0 && z11;
                        if (z12 || z13) {
                            return m4870b();
                        }
                    }
                }
            } else if (DisplayUtils.m4894f(context)) {
                return m4870b();
            }
            return 0;
        }

        @Override // com.samsung.android.aidrawing.common.utils.BarHeightParams
        /* JADX INFO: renamed from: f */
        public final int mo4874f() {
            DisplayUtils.f8715a.getClass();
            if (DisplayUtils.m4894f(this.f8697b)) {
                return m4870b();
            }
            return 0;
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0020  */
        /* JADX WARN: Code duplicated, block: B:7:0x0018  */
        /* JADX WARN: Code duplicated, block: B:9:0x001e  */
        @Override // com.samsung.android.aidrawing.common.utils.BarHeightParams
        /* JADX INFO: renamed from: g */
        public final int mo4875g() {
            boolean z9;
            boolean z11;
            boolean z12;
            boolean z13;
            Integer num;
            DisplayUtils.f8715a.getClass();
            if (DisplayUtils.m4896h()) {
                DeviceUtils.f8709a.getClass();
                if (!DeviceUtils.m4883b()) {
                    z9 = this.f8700e;
                    z11 = this.f8702g;
                    if (z11 == z9) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    z13 = this.f8699d;
                    num = this.f8701f;
                    if (!z13 && !DisplayUtils.m4896h()) {
                        return BarHeightParams.m4869a(this, num, false, 2);
                    }
                    if (DisplayUtils.m4896h() && z12) {
                        return BarHeightParams.m4869a(this, num, z11, 4);
                    }
                }
            } else {
                z9 = this.f8700e;
                z11 = this.f8702g;
                if (z11 == z9) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = this.f8699d;
                num = this.f8701f;
                if (!z13) {
                }
                if (DisplayUtils.m4896h()) {
                    return BarHeightParams.m4869a(this, num, z11, 4);
                }
            }
            return 0;
        }

        @Override // com.samsung.android.aidrawing.common.utils.BarHeightParams
        /* JADX INFO: renamed from: h */
        public final int mo4876h() {
            DisplayUtils.f8715a.getClass();
            if (!DisplayUtils.m4895g()) {
                return AbstractC6317a.m14160d(this.f8696a, R.dimen.ai_drawing_handler_top_padding, m4871c());
            }
            boolean zM4896h = DisplayUtils.m4896h();
            Context context = this.f8697b;
            if (zM4896h && !DisplayUtils.m4894f(context)) {
                DeviceUtils.f8709a.getClass();
                if (!DeviceUtils.m4883b()) {
                    return context.getResources().getDimensionPixelSize(R.dimen.ai_drawing_handler_top_padding) * 2;
                }
            }
            return context.getResources().getDimensionPixelSize(R.dimen.ai_drawing_handler_top_padding);
        }

        @Override // com.samsung.android.aidrawing.common.utils.BarHeightParams
        /* JADX INFO: renamed from: i */
        public final int mo4877i() {
            DisplayUtils.f8715a.getClass();
            if (!DisplayUtils.m4895g()) {
                return AbstractC6317a.m14160d(this.f8696a, R.dimen.ai_drawing_handler_top_padding, m4871c());
            }
            boolean zM4896h = DisplayUtils.m4896h();
            Context context = this.f8697b;
            return (zM4896h && this.f8698c) ? context.getResources().getDimensionPixelSize(R.dimen.ai_drawing_handler_top_padding) * 2 : context.getResources().getDimensionPixelSize(R.dimen.ai_drawing_handler_top_padding);
        }

        @Override // com.samsung.android.aidrawing.common.utils.BarHeightParams
        /* JADX INFO: renamed from: j */
        public final int mo4878j() {
            return m4871c();
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/utils/BarHeightParams$Companion;", "", "<init>", "()V", "STATUS_BAR_HEIGHT", "", "NAVIGATION_GESTURE_STATUS", "NAVIGATION_TASK_BAR_STATUS", "NAVIGATION_BAR_FRAME_HEIGHT", "NAVIGATION_BAR_HEIGHT", "NAVIGATION_BAR_SHOW_STATUS", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/utils/BarHeightParams$FoldTypeParams;", "Lcom/samsung/android/aidrawing/common/utils/BarHeightParams;", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class FoldTypeParams extends BarHeightParams {
        @Override // com.samsung.android.aidrawing.common.utils.BarHeightParams
        /* JADX INFO: renamed from: d */
        public final int mo4872d() {
            return 0;
        }

        @Override // com.samsung.android.aidrawing.common.utils.BarHeightParams
        /* JADX INFO: renamed from: e */
        public final int mo4873e() {
            DisplayUtils.f8715a.getClass();
            if (DisplayUtils.m4895g()) {
                return 0;
            }
            return m4870b();
        }

        @Override // com.samsung.android.aidrawing.common.utils.BarHeightParams
        /* JADX INFO: renamed from: f */
        public final int mo4874f() {
            return m4870b();
        }

        @Override // com.samsung.android.aidrawing.common.utils.BarHeightParams
        /* JADX INFO: renamed from: g */
        public final int mo4875g() {
            return 0;
        }

        @Override // com.samsung.android.aidrawing.common.utils.BarHeightParams
        /* JADX INFO: renamed from: h */
        public final int mo4876h() {
            return m4871c();
        }

        @Override // com.samsung.android.aidrawing.common.utils.BarHeightParams
        /* JADX INFO: renamed from: i */
        public final int mo4877i() {
            return m4871c();
        }

        @Override // com.samsung.android.aidrawing.common.utils.BarHeightParams
        /* JADX INFO: renamed from: j */
        public final int mo4878j() {
            return m4871c();
        }
    }

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/utils/BarHeightParams$TabletTypeParams;", "Lcom/samsung/android/aidrawing/common/utils/BarHeightParams;", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class TabletTypeParams extends BarHeightParams {

        /* JADX INFO: renamed from: b */
        public final Context f8703b;

        public TabletTypeParams(Context context) {
            super(context);
            this.f8703b = context;
        }

        @Override // com.samsung.android.aidrawing.common.utils.BarHeightParams
        /* JADX INFO: renamed from: d */
        public final int mo4872d() {
            return 0;
        }

        @Override // com.samsung.android.aidrawing.common.utils.BarHeightParams
        /* JADX INFO: renamed from: e */
        public final int mo4873e() {
            DisplayUtils.f8715a.getClass();
            if (DisplayUtils.m4895g()) {
                return 0;
            }
            return m4870b();
        }

        @Override // com.samsung.android.aidrawing.common.utils.BarHeightParams
        /* JADX INFO: renamed from: f */
        public final int mo4874f() {
            return m4870b();
        }

        @Override // com.samsung.android.aidrawing.common.utils.BarHeightParams
        /* JADX INFO: renamed from: g */
        public final int mo4875g() {
            return 0;
        }

        @Override // com.samsung.android.aidrawing.common.utils.BarHeightParams
        /* JADX INFO: renamed from: h */
        public final int mo4876h() {
            return mo4877i();
        }

        @Override // com.samsung.android.aidrawing.common.utils.BarHeightParams
        /* JADX INFO: renamed from: i */
        public final int mo4877i() {
            Integer numM21695p;
            DeviceUtils.f8709a.getClass();
            if (DeviceUtils.m4887f()) {
                Context context = this.f8703b;
                String string = Settings.System.getString(context.getContentResolver(), "new_dex");
                if (((string == null || (numM21695p = AbstractC12172v.m21695p(string)) == null) ? 0 : numM21695p.intValue()) == 1) {
                    DisplayUtils.f8715a.getClass();
                    if (!DisplayUtils.m4895g()) {
                        return AbstractC6317a.m14160d(context, R.dimen.new_dex_caption_height_fullscreen, m4871c());
                    }
                }
            }
            return m4871c();
        }

        @Override // com.samsung.android.aidrawing.common.utils.BarHeightParams
        /* JADX INFO: renamed from: j */
        public final int mo4878j() {
            return m4871c();
        }
    }

    static {
        new Companion(0);
    }

    public BarHeightParams(Context context) {
        this.f8696a = context;
    }

    /* JADX INFO: renamed from: a */
    public static int m4869a(BarTypeParams barTypeParams, Integer num, boolean z9, int i11) {
        if ((i11 & 2) != 0) {
            z9 = false;
        }
        boolean z11 = (i11 & 4) == 0;
        if (num != null && num.intValue() == 1) {
            return (z9 || z11) ? barTypeParams.m4871c() : barTypeParams.m4870b();
        }
        if (num != null && num.intValue() == 3) {
            return (z9 || z11) ? barTypeParams.m4870b() : barTypeParams.m4871c();
        }
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public final int m4870b() {
        Context context = this.f8696a;
        int identifier = context.getResources().getIdentifier("config_showNavigationBar", "bool", "android");
        if (identifier > 0 && context.getResources().getBoolean(identifier)) {
            if (Settings.Global.getInt(context.getContentResolver(), "navigation_bar_gesture_while_hidden", 0) != 0) {
                if (Settings.Global.getInt(context.getContentResolver(), "task_bar", 0) != 1) {
                    return context.getResources().getDimensionPixelSize(R.dimen.navigation_bar_height_for_gesture_hint);
                }
                int identifier2 = context.getResources().getIdentifier("navigation_bar_frame_height", "dimen", "android");
                return AbstractC6317a.m14160d(context, R.dimen.navigation_bar_height_for_gesture_hint, identifier2 > 0 ? context.getResources().getDimensionPixelSize(identifier2) : 0);
            }
            int identifier3 = context.getResources().getIdentifier("navigation_bar_height", "dimen", "android");
            if (identifier3 > 0) {
                return context.getResources().getDimensionPixelSize(identifier3);
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: c */
    public final int m4871c() {
        int identifier = Resources.getSystem().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return this.f8696a.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    /* JADX INFO: renamed from: d */
    public abstract int mo4872d();

    /* JADX INFO: renamed from: e */
    public abstract int mo4873e();

    /* JADX INFO: renamed from: f */
    public abstract int mo4874f();

    /* JADX INFO: renamed from: g */
    public abstract int mo4875g();

    /* JADX INFO: renamed from: h */
    public abstract int mo4876h();

    /* JADX INFO: renamed from: i */
    public abstract int mo4877i();

    /* JADX INFO: renamed from: j */
    public abstract int mo4878j();
}
