package com.samsung.android.app.smartcapture.pinscreen.util;

import android.R;
import android.content.Context;
import android.view.ContextThemeWrapper;
import android.widget.Toast;
import androidx.fragment.app.C0436e0;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/pinscreen/util/ToastHelper;", "", "<init>", "()V", "pinscreen_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ToastHelper {

    /* JADX INFO: renamed from: a */
    public static final ToastHelper f13831a = new ToastHelper();

    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f13832a;

        static {
            int[] iArr = new int[ToastReason.values().length];
            try {
                iArr[ToastReason.MAX_PIN_WINDOW_REACHED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ToastReason.DROP_NOT_POSSIBLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ToastReason.GIF_SAVED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ToastReason.IMAGE_SAVED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ToastReason.PIN_CLOSED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f13832a = iArr;
        }
    }

    private ToastHelper() {
    }

    /* JADX INFO: renamed from: a */
    public static void m7000a(Context context, ToastReason toastReason) {
        String string;
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(toastReason, "toastReason");
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, R.style.Theme.DeviceDefault.Light);
        int i11 = WhenMappings.f13832a[toastReason.ordinal()];
        if (i11 == 1) {
            string = context.getString(Rune.f13098y0 ? com.samsung.android.app.smartcapture.R.string.dual_pin_remove_pinned_image_and_try_again : com.samsung.android.app.smartcapture.R.string.remove_pinned_image_and_try_again);
            AbstractC6405j.m14275c(string);
        } else if (i11 == 2) {
            string = context.getString(com.samsung.android.app.smartcapture.R.string.drop_not_possible);
            AbstractC6405j.m14275c(string);
        } else if (i11 == 3) {
            string = context.getString(com.samsung.android.app.smartcapture.R.string.gif_saved);
            AbstractC6405j.m14275c(string);
        } else if (i11 == 4) {
            string = context.getResources().getString(com.samsung.android.app.smartcapture.R.string.saved_in_gallery);
            AbstractC6405j.m14275c(string);
        } else {
            if (i11 != 5) {
                throw new C0436e0(7);
            }
            string = context.getString(Rune.f13062g0 ? com.samsung.android.app.smartcapture.R.string.ai_select_closed : com.samsung.android.app.smartcapture.R.string.smart_select_closed_and_selection_discarded);
            AbstractC6405j.m14275c(string);
        }
        Toast.makeText(contextThemeWrapper, string, 0).show();
    }
}
