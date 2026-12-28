package com.samsung.android.aidrawing.scs;

import android.widget.Toast;
import com.samsung.android.aidrawing.application.AiDrawingAppInfo;
import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.base.p054sa.AiDrawingSamsungAnalyticsUtils;
import com.samsung.android.aidrawing.base.p054sa.Event;
import com.samsung.android.aidrawing.common.flow.FlowFactory;
import com.samsung.android.aidrawing.common.flow.share.FlowEvent;
import com.samsung.android.aidrawing.common.job.ImagenJobController;
import com.samsung.android.aidrawing.common.logging.Logger;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.imagen.prompt.StyleRepository;
import com.samsung.android.aidrawing.saccount.SAccountTokenManager;
import com.samsung.android.aidrawing.settings.AiDrawingSettingsProvider;
import com.samsung.android.aidrawing.view.rootview.LoadingViewDelegate;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.scs.base.tasks.Task;
import com.samsung.android.sdk.scs.p071ai.AiServices;
import com.samsung.android.sdk.scs.p071ai.visual.ImageEditorGenerator;
import com.samsung.android.sdk.scs.p071ai.visual.RequestType;
import com.samsung.android.sdk.scs.p071ai.visual.VisualAppInfo;
import com.samsung.android.sdk.scs.p071ai.visual.VisualErrorCode;
import com.samsung.android.sdk.scs.p071ai.visual.VisualResultErrorException;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import p021ay.AbstractC0878d0;
import p021ay.C0884f0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/scs/ScsService;", "", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ScsService {

    /* JADX INFO: renamed from: a */
    public final DrawingActivity f9414a;

    /* JADX INFO: renamed from: b */
    public final LoggerBase f9415b;

    /* JADX INFO: renamed from: c */
    public final AiDrawingSettingsProvider f9416c;

    /* JADX INFO: renamed from: d */
    public final StyleRepository f9417d;

    /* JADX INFO: renamed from: e */
    public final ImageEditorGenerator f9418e;

    /* JADX INFO: renamed from: f */
    public Task f9419f;

    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f9420a;

        static {
            int[] iArr = new int[VisualErrorCode.values().length];
            try {
                iArr[VisualErrorCode.SAFETY_FILTER_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VisualErrorCode.AUTH_SA_ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f9420a = iArr;
        }
    }

    public ScsService(DrawingActivity drawingActivity) {
        this.f9414a = drawingActivity;
        Logger.f8663a.getClass();
        this.f9415b = Logger.Companion.m4849a("ScsService");
        this.f9416c = new AiDrawingSettingsProvider(drawingActivity);
        this.f9417d = new StyleRepository(drawingActivity);
        this.f9418e = AiServices.getImageEditorGenerator(drawingActivity, 1, RequestType.CLOUD);
    }

    /* JADX INFO: renamed from: a */
    public static final void m5021a(ScsService scsService) {
        LoadingViewDelegate.f9753a.getClass();
        LoadingViewDelegate.m5096a();
        ImagenJobController.f8661a.getClass();
        ImagenJobController.f8662b.clear();
        FlowFactory.f8474a.getClass();
        FlowFactory.f8476c.f8552d.m4809a(FlowEvent.UpdateFooterViewVisibility.f8540a, "");
    }

    /* JADX INFO: renamed from: b */
    public static final void m5022b(ScsService scsService, Exception exc) {
        String string;
        LoggerBase loggerBase = scsService.f9415b;
        if (exc != null) {
            boolean z9 = exc instanceof VisualResultErrorException;
            if (z9) {
                if (((VisualResultErrorException) exc).getErrorCode() == VisualErrorCode.SAFETY_FILTER_ERROR) {
                    AiDrawingSamsungAnalyticsUtils aiDrawingSamsungAnalyticsUtils = AiDrawingSamsungAnalyticsUtils.f8400a;
                    aiDrawingSamsungAnalyticsUtils.getClass();
                    Event.f8423a.getClass();
                    String str = Event.f8412J.f8449a;
                    aiDrawingSamsungAnalyticsUtils.getClass();
                    AiDrawingSamsungAnalyticsUtils.m4794d(AiDrawingSamsungAnalyticsUtils.m4792b(str, AiDrawingSamsungAnalyticsUtils.m4793c()));
                } else {
                    AiDrawingSamsungAnalyticsUtils.f8400a.getClass();
                    Event.f8423a.getClass();
                    AiDrawingSamsungAnalyticsUtils.m4794d(AiDrawingSamsungAnalyticsUtils.m4792b(Event.f8411I.f8449a, AiDrawingSamsungAnalyticsUtils.m4793c()));
                }
            }
            DrawingActivity drawingActivity = scsService.f9414a;
            if (z9) {
                VisualErrorCode errorCode = ((VisualResultErrorException) exc).getErrorCode();
                loggerBase.m4853d("ErrorCode=" + errorCode, new Object[0]);
                int i11 = errorCode == null ? -1 : WhenMappings.f9420a[errorCode.ordinal()];
                if (i11 == 1) {
                    string = drawingActivity.getString(R.string.ai_drawing_cant_generate_with_this_content_toast);
                    AbstractC6405j.m14275c(string);
                } else if (i11 != 2) {
                    string = drawingActivity.getString(R.string.ai_drawing_couldnt_complete_toast);
                    AbstractC6405j.m14275c(string);
                } else {
                    SAccountTokenManager.f9392a.getClass();
                    SAccountTokenManager.m5014t();
                    string = drawingActivity.getString(R.string.ai_drawing_couldnt_complete_toast);
                    AbstractC6405j.m14275c(string);
                }
            } else {
                string = drawingActivity.getString(R.string.ai_drawing_couldnt_complete_toast);
                AbstractC6405j.m14277e(string, "getString(...)");
            }
            Toast.makeText(drawingActivity, string, 0).show();
            loggerBase.m4851b(exc, "sketchToImage failed!!!", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final VisualAppInfo m5023c(ScsService scsService) throws IOException {
        AiDrawingAppInfo.f8368a.getClass();
        String str = AiDrawingAppInfo.f8371d;
        if (str == null) {
            AbstractC6405j.m14283k("CLIENT_ID");
            throw null;
        }
        SAccountTokenManager.f9392a.getClass();
        String strM4998b = SAccountTokenManager.m4998b();
        String strM4999c = SAccountTokenManager.m4999c();
        String strM4786a = AiDrawingAppInfo.m4786a();
        String str2 = AiDrawingAppInfo.f8370c;
        if (str2 == null) {
            AbstractC6405j.m14283k("SIGNING_KEY");
            throw null;
        }
        LoggerBase loggerBase = scsService.f9415b;
        int length = strM4998b.length();
        int length2 = strM4999c.length();
        int length3 = str2.length();
        StringBuilder sbM8502s = AbstractC2834b.m8502s("buildAppInfo token:", " url:", " skey:", length, length2);
        sbM8502s.append(length3);
        loggerBase.m4853d(sbM8502s.toString(), new Object[0]);
        VisualAppInfo visualAppInfoBuild = new VisualAppInfo.Builder().setAppId(str).setPackageName("com.samsung.android.app.smartcapture").setAccessToken(strM4998b).setSigningKey(str2).setApiKey(strM4786a).setServerUrl(strM4999c).build();
        AbstractC6405j.m14277e(visualAppInfoBuild, "build(...)");
        return visualAppInfoBuild;
    }

    /* JADX INFO: renamed from: d */
    public final void m5024d(CoroutineScope scope, C0884f0 c0884f0) {
        AbstractC6405j.m14278f(scope, "scope");
        AbstractC0878d0.m2345C(scope, null, null, new ScsService$sketchToImage$1(this, c0884f0, null), 3);
    }

    /* JADX INFO: renamed from: e */
    public final void m5025e(CoroutineScope scope, C0884f0 c0884f0, String folderName) {
        AbstractC6405j.m14278f(scope, "scope");
        AbstractC6405j.m14278f(folderName, "folderName");
        AbstractC0878d0.m2345C(scope, null, null, new ScsService$sketchToImageForTest$1(this, c0884f0, folderName, null), 3);
    }
}
