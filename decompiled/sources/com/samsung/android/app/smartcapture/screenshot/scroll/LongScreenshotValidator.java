package com.samsung.android.app.smartcapture.screenshot.scroll;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.solution.solutionadapter.live.OverlappedAreaDetector;
import com.samsung.android.sdk.cover.ScoverState;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p200hv.C5477f;
import p257k3.AbstractC6317a;
import p522w9.AbstractC11346v1;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/screenshot/scroll/LongScreenshotValidator;", "", "Companion", "screenshot_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class LongScreenshotValidator {

    /* JADX INFO: renamed from: a */
    public final Context f14918a;

    @Metadata(m14255d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/screenshot/scroll/LongScreenshotValidator$Companion;", "", "<init>", "()V", "TAG", "", "BLACK_SCREEN_THRESHOLD", "", "BLACK_PIXEL_THRESHOLD", "", "MIN_SIZE_RATIO", "BLACK_BAND_AREA_RATIO_THRESHOLD", "screenshot_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    public LongScreenshotValidator(Context context) {
        AbstractC6405j.m14278f(context, "context");
        this.f14918a = context;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m7374a(Bitmap bitmap) {
        if (!bitmap.isRecycled()) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            float f11 = width * height;
            int i11 = (int) (0.1f * f11);
            int iMax = Math.max(1, width / 100);
            boolean[] zArr = new boolean[height];
            for (int i12 = 0; i12 < height; i12++) {
                boolean z9 = true;
                for (int i13 = 0; i13 < width && z9; i13 += iMax) {
                    int pixel = bitmap.getPixel(i13, i12);
                    int i14 = (pixel >> 16) & ScoverState.TYPE_NFC_SMART_COVER;
                    int i15 = (pixel >> 8) & ScoverState.TYPE_NFC_SMART_COVER;
                    int i16 = pixel & ScoverState.TYPE_NFC_SMART_COVER;
                    if (i14 > 30 || i15 > 30 || i16 > 30) {
                        z9 = false;
                    }
                }
                zArr[i12] = z9;
            }
            int i17 = -1;
            for (int i18 = 0; i18 < height; i18++) {
                if (zArr[i18]) {
                    if (i17 < 0) {
                        i17 = i18;
                    }
                } else if (i17 < 0) {
                    continue;
                } else {
                    int i19 = i18 - i17;
                    int i21 = width * i19;
                    if (i21 >= i11) {
                        Log.m6501a("LongScreenshotValidator", "hasLargeBlackBand: Found black band height=" + i19 + ", area ratio=" + (i21 / f11));
                        return true;
                    }
                    i17 = -1;
                }
            }
            if (i17 >= 0 && (height - i17) * width >= i11) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m7375c(Bitmap bitmap) {
        boolean z9;
        int i11;
        int i12;
        boolean z11 = true;
        if (bitmap.isRecycled()) {
            return true;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int iMax = Math.max(1, Math.min(width, height) / 100);
        C5477f c5477fM20599f = AbstractC11346v1.m20599f(AbstractC11346v1.m20600g(0, height), iMax);
        int i13 = c5477fM20599f.f25222a;
        int i14 = c5477fM20599f.f25223b;
        int i15 = c5477fM20599f.f25224c;
        if ((i15 > 0 && i13 <= i14) || (i15 < 0 && i14 <= i13)) {
            i11 = 0;
            i12 = 0;
            while (true) {
                C5477f c5477fM20599f2 = AbstractC11346v1.m20599f(AbstractC11346v1.m20600g(0, width), iMax);
                int i16 = c5477fM20599f2.f25222a;
                int i17 = c5477fM20599f2.f25223b;
                int i18 = c5477fM20599f2.f25224c;
                if ((i18 > 0 && i16 <= i17) || (i18 < 0 && i17 <= i16)) {
                    while (true) {
                        int pixel = bitmap.getPixel(i16, i13);
                        int i19 = (pixel >> 16) & ScoverState.TYPE_NFC_SMART_COVER;
                        int i21 = (pixel >> 8) & ScoverState.TYPE_NFC_SMART_COVER;
                        int i22 = pixel & ScoverState.TYPE_NFC_SMART_COVER;
                        z9 = z11;
                        if (i19 <= 30 && i21 <= 30 && i22 <= 30) {
                            i12++;
                        }
                        i11++;
                        if (i16 == i17) {
                            break;
                        }
                        i16 += i18;
                        z11 = z9;
                    }
                } else {
                    z9 = z11;
                }
                if (i13 == i14) {
                    break;
                }
                i13 += i15;
                z11 = z9;
            }
        } else {
            z9 = true;
            i11 = 0;
            i12 = 0;
        }
        if (i11 == 0) {
            return z9;
        }
        float f11 = i12 / i11;
        Log.m6501a("LongScreenshotValidator", "isMostlyBlackScreen: Black pixel ratio = " + f11 + " (" + i12 + "/" + i11 + ")");
        if (f11 >= 0.85f) {
            return z9;
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m7376b(Bitmap bitmap, Bitmap bitmap2) {
        int width;
        int iMin;
        if (!bitmap.isRecycled() && !bitmap2.isRecycled() && (width = bitmap.getWidth()) == bitmap2.getWidth() && (iMin = Math.min(bitmap.getHeight(), bitmap2.getHeight())) > 0) {
            Rect rect = new Rect(0, 0, width, iMin);
            Rect rect2 = new Rect();
            Rect rect3 = new Rect();
            int i11 = iMin / 3;
            int i12 = i11 < 10 ? 10 : i11;
            int iM8101b = OverlappedAreaDetector.m8101b(new OverlappedAreaDetector(this.f14918a), bitmap, bitmap2, rect, rect2, rect3, i12, 2.0f, 0, 0, 768);
            Log.m6501a("LongScreenshotValidator", "hasSufficientOverlappingArea: Overlap detection result = " + iM8101b + ", resultRect1 = " + rect2 + ", resultRect2 = " + rect3);
            if (iM8101b != 1 && iM8101b != 2 && iM8101b == 0) {
                int iMin2 = Math.min(rect2.height(), rect3.height());
                if (iMin2 >= i12) {
                    return true;
                }
                Log.m6502b("LongScreenshotValidator", AbstractC6317a.m14167k("hasSufficientOverlappingArea: Overlapped height (", ") is less than minimum required (", ")", iMin2, i12));
                return false;
            }
        }
        return false;
    }
}
