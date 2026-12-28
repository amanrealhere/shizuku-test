package com.samsung.android.app.smartcapture.solution.solutionadapter.live;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/live/OverlappedAreaDetector;", "", "Companion", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class OverlappedAreaDetector {

    /* JADX INFO: renamed from: c */
    public static final Companion f17059c = new Companion(0);

    /* JADX INFO: renamed from: d */
    public static final C7339v f17060d = C7339v.f30921a;

    /* JADX INFO: renamed from: e */
    public static final List f17061e = AbstractC7333p.m15780j("com.samsung.android.messaging", "kr.co.ticketlink.cne", "com.nhn.android.blog", "com.sec.android.app.shealth");

    /* JADX INFO: renamed from: a */
    public final String f17062a;

    /* JADX INFO: renamed from: b */
    public final AnimationDetector f17063b;

    @Metadata(m14255d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u000e¨\u0006\u0010"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/live/OverlappedAreaDetector$Companion;", "", "<init>", "()V", "", "FIND_OVERLAP_RESULT_UNKNOWN", "I", "FIND_OVERLAP_RESULT_SUCCESS", "FIND_OVERLAP_RESULT_NO_OVERLAPPED_AREA", "FIND_OVERLAP_RESULT_SAME_IMAGE", "FIND_OVERLAP_RESULT_BITMAP_SIZE_MISMATCH", "", "", "useOldPathTargets", "Ljava/util/List;", "pixelMatchTargets", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    public OverlappedAreaDetector(Context context) {
        AbstractC6405j.m14278f(context, "context");
        String packageName = DeviceUtils.m6277B(context).getPackageName();
        packageName = packageName == null ? "" : packageName;
        this.f17062a = packageName;
        f17059c.getClass();
        this.f17063b = new AnimationDetector(AbstractC7332o.m15710A(f17060d, packageName));
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ int m8101b(OverlappedAreaDetector overlappedAreaDetector, Bitmap bitmap, Bitmap bitmap2, Rect rect, Rect rect2, Rect rect3, int i11, float f11, int i12, int i13, int i14) {
        boolean z9 = (i14 & 128) == 0;
        if ((i14 & 256) != 0) {
            i12 = 0;
        }
        return overlappedAreaDetector.m8102a(bitmap, bitmap2, rect, rect2, rect3, i11, f11, z9, i12, (i14 & 512) != 0 ? 0 : i13);
    }

    /* JADX INFO: renamed from: a */
    public final int m8102a(Bitmap image1, Bitmap bitmap, Rect rect, Rect resultRectOfImage1, Rect resultRectOfImage2, int i11, float f11, boolean z9, int i12, int i13) {
        AbstractC6405j.m14278f(image1, "image1");
        AbstractC6405j.m14278f(resultRectOfImage1, "resultRectOfImage1");
        AbstractC6405j.m14278f(resultRectOfImage2, "resultRectOfImage2");
        return this.f17063b.m8099a(image1, bitmap, rect, resultRectOfImage1, resultRectOfImage2, i11, f11, z9, f17061e.contains(this.f17062a), i12, i13);
    }
}
