package com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import com.samsung.android.app.sdk.deepsky.textextraction.result.TextData;
import com.samsung.android.app.smartcapture.aiassist.controller.ObjectCaptureViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.ScreenAiViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleUiViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.command.BasicCapsuleCommand;
import com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewModel;
import com.samsung.android.app.smartcapture.aiassist.model.selectiontype.SelectedDataType;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/creator/AiFeatureCapsuleCreator;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/creator/AbstractCapsuleCreator;", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class AiFeatureCapsuleCreator extends AbstractCapsuleCreator {

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ int f10914m = 0;

    /* JADX INFO: renamed from: j */
    public final Function0 f10915j;

    /* JADX INFO: renamed from: k */
    public final LoggerBase f10916k;

    /* JADX INFO: renamed from: l */
    public final BasicCapsuleCommand f10917l;

    @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/creator/AiFeatureCapsuleCreator$Companion;", "", "<init>", "()V", "SKETCH_BOOK_PACKAGE_NAME", "", "SKETCH_BOOK_APP_NAME", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiFeatureCapsuleCreator(Context context, Bitmap screenshot, RectF boundaryRect, ArrayList includedDataList, Function1 closingCallback, TextData textData, ScreenAiViewModel screenAiViewModel, TextExtractionViewModel textExtractionViewModel, ObjectCaptureViewModel objectCaptureViewModel, SelectedDataType selectedDataType, CapsuleUiViewModel capsuleUiViewModel, Function0 forceShowStatusBarCallback) {
        super(context, screenshot, boundaryRect, includedDataList, closingCallback, textData, screenAiViewModel, textExtractionViewModel, objectCaptureViewModel, selectedDataType, capsuleUiViewModel);
        AbstractC6405j.m14278f(screenshot, "screenshot");
        AbstractC6405j.m14278f(boundaryRect, "boundaryRect");
        AbstractC6405j.m14278f(includedDataList, "includedDataList");
        AbstractC6405j.m14278f(closingCallback, "closingCallback");
        AbstractC6405j.m14278f(screenAiViewModel, "screenAiViewModel");
        AbstractC6405j.m14278f(textExtractionViewModel, "textExtractionViewModel");
        AbstractC6405j.m14278f(objectCaptureViewModel, "objectCaptureViewModel");
        AbstractC6405j.m14278f(selectedDataType, "selectedDataType");
        AbstractC6405j.m14278f(forceShowStatusBarCallback, "forceShowStatusBarCallback");
        this.f10915j = forceShowStatusBarCallback;
        Logger.f13199a.getClass();
        this.f10916k = Logger.Companion.m6513b("AiFeatureCapsuleCreator");
        BasicCapsuleCommand.Builder builder = new BasicCapsuleCommand.Builder();
        builder.f10999c = context;
        builder.f11000d = textExtractionViewModel;
        builder.f11001e = closingCallback;
        builder.f10998b = textData;
        builder.f10997a = selectedDataType;
        builder.f11003g = screenshot;
        builder.f11002f = capsuleUiViewModel;
        builder.f11004h = boundaryRect;
        this.f10917l = builder.m5752a();
    }
}
