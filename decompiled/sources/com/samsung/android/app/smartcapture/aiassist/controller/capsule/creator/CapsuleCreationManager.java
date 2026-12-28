package com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator;

import android.content.Context;
import android.graphics.Bitmap;
import com.samsung.android.app.smartcapture.aiassist.controller.ObjectCaptureViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.ScreenAiViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleUiViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropBoundaryHolder;
import com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewModel;
import com.samsung.android.app.smartcapture.aiassist.model.ScreenBoundaryInfo;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/creator/CapsuleCreationManager;", "", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class CapsuleCreationManager {

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ int f10936l = 0;

    /* JADX INFO: renamed from: a */
    public final Context f10937a;

    /* JADX INFO: renamed from: b */
    public Bitmap f10938b;

    /* JADX INFO: renamed from: c */
    public final ScreenAiViewModel f10939c;

    /* JADX INFO: renamed from: d */
    public final TextExtractionViewModel f10940d;

    /* JADX INFO: renamed from: e */
    public final ObjectCaptureViewModel f10941e;

    /* JADX INFO: renamed from: f */
    public final CropBoundaryHolder f10942f;

    /* JADX INFO: renamed from: g */
    public final Function1 f10943g;

    /* JADX INFO: renamed from: h */
    public final CapsuleUiViewModel f10944h;

    /* JADX INFO: renamed from: i */
    public final Function0 f10945i;

    /* JADX INFO: renamed from: j */
    public final LoggerBase f10946j;

    /* JADX INFO: renamed from: k */
    public final ScreenBoundaryInfo f10947k;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/creator/CapsuleCreationManager$Companion;", "", "<init>", "()V", "WALLPAPER_QUALITY_LIMIT", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    public CapsuleCreationManager(Context context, Bitmap bitmap, ScreenAiViewModel screenAiViewModel, TextExtractionViewModel textExtractionViewModel, ObjectCaptureViewModel objectCaptureViewModel, CropBoundaryHolder cropBoundaryHolder, Function1 closingServiceCallback, CapsuleUiViewModel capsuleUiViewModel, Function0 forceShowStatusBarCallback) {
        AbstractC6405j.m14278f(screenAiViewModel, "screenAiViewModel");
        AbstractC6405j.m14278f(textExtractionViewModel, "textExtractionViewModel");
        AbstractC6405j.m14278f(objectCaptureViewModel, "objectCaptureViewModel");
        AbstractC6405j.m14278f(cropBoundaryHolder, "cropBoundaryHolder");
        AbstractC6405j.m14278f(closingServiceCallback, "closingServiceCallback");
        AbstractC6405j.m14278f(forceShowStatusBarCallback, "forceShowStatusBarCallback");
        this.f10937a = context;
        this.f10938b = bitmap;
        this.f10939c = screenAiViewModel;
        this.f10940d = textExtractionViewModel;
        this.f10941e = objectCaptureViewModel;
        this.f10942f = cropBoundaryHolder;
        this.f10943g = closingServiceCallback;
        this.f10944h = capsuleUiViewModel;
        this.f10945i = forceShowStatusBarCallback;
        Logger.f13199a.getClass();
        this.f10946j = Logger.Companion.m6513b("CapsuleCreationManager");
        this.f10947k = ScreenBoundaryInfo.Companion.m5981a(ScreenBoundaryInfo.f11993o, context);
    }
}
