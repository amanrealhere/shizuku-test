package com.samsung.android.aidrawing.sketchedit;

import android.graphics.Bitmap;
import bf.C1130a;
import com.samsung.android.aidrawing.application.AiDrawingAppInfo;
import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.base.Component;
import com.samsung.android.aidrawing.common.AILogRequester;
import com.samsung.android.aidrawing.common.logging.Logger;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.saccount.SAccountTokenManager;
import com.samsung.android.aidrawing.sketchedit.connect.LVMClientInfo;
import com.samsung.android.app.smartcapture.baseutil.kotlin.CoroutineSwitcher;
import com.samsung.android.lib.episode.EternalContract;
import com.samsung.android.lvmmanager.LvmManager;
import com.samsung.android.lvmmanager.p065ai.AIDelegate;
import com.samsung.android.lvmmanager.p065ai.direct.SCSConfiguration;
import com.samsung.android.lvmmanager.p065ai.type.ClientInfo;
import com.samsung.android.lvmmanager.utils.LvmCommonValues;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p021ay.C0915p1;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/sketchedit/SGEComponent;", "Lcom/samsung/android/aidrawing/base/Component;", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class SGEComponent extends Component {

    /* JADX INFO: renamed from: d */
    public final LoggerBase f9485d;

    /* JADX INFO: renamed from: e */
    public ClientInfo f9486e;

    /* JADX INFO: renamed from: f */
    public final LvmManager f9487f;

    /* JADX INFO: renamed from: g */
    public final int f9488g;

    /* JADX INFO: renamed from: h */
    public final int f9489h;

    /* JADX INFO: renamed from: i */
    public final int f9490i;

    /* JADX INFO: renamed from: j */
    public final int f9491j;

    /* JADX INFO: renamed from: k */
    public final String f9492k;

    /* JADX INFO: renamed from: l */
    public C0915p1 f9493l;

    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f9494a;

        static {
            int[] iArr = new int[AIDelegate.ERROR_TYPE.values().length];
            try {
                iArr[AIDelegate.ERROR_TYPE.ERROR_UNKNOWN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AIDelegate.ERROR_TYPE.ERROR_WRONG_RESPONSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AIDelegate.ERROR_TYPE.ERROR_TIMEOUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AIDelegate.ERROR_TYPE.ERROR_AUTH_FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AIDelegate.ERROR_TYPE.ERROR_SAFETY_FILTER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AIDelegate.ERROR_TYPE.ERROR_SAFETY_FILTER_UNKNOWN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[AIDelegate.ERROR_TYPE.ERROR_SKETCH_SAFETY_FILTER.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[AIDelegate.ERROR_TYPE.ERROR_SKETCH_SAFETY_FILTER_UNKNOWN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[AIDelegate.ERROR_TYPE.ERROR_LOGO_FILTER.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[AIDelegate.ERROR_TYPE.ERROR_FACE_DETECTION_FILTER.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[AIDelegate.ERROR_TYPE.ERROR_SKETCH_CHARACTER_FILTER.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[AIDelegate.ERROR_TYPE.ERROR_SKETCH_LOGO_FILTER.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            f9494a = iArr;
        }
    }

    public SGEComponent(DrawingActivity drawingActivity) {
        super(drawingActivity);
        Logger.f8663a.getClass();
        this.f9485d = Logger.Companion.m4849a("SGEComponent");
        this.f9487f = new LvmManager();
        this.f9488g = 4;
        this.f9489h = LvmCommonValues.INPUT_MAJOR_LENGTH;
        this.f9490i = EternalContract.ONEUI_7_0_0;
        this.f9491j = 4;
        this.f9492k = SCSConfiguration.CONFIG_SERVER_ENDPOINT_PRD;
    }

    @Override // com.samsung.android.aidrawing.base.Component
    /* JADX INFO: renamed from: a */
    public final void mo4789a() {
        C0915p1 c0915p1 = this.f9493l;
        if (c0915p1 != null) {
            c0915p1.mo2419e(null);
        }
        this.f9493l = null;
        this.f9487f.release();
    }

    @Override // com.samsung.android.aidrawing.base.Component
    /* JADX INFO: renamed from: b */
    public final void mo4790b() {
        this.f9493l = CoroutineSwitcher.Chain.m6489e(CoroutineSwitcher.m6487a(CoroutineSwitcher.f13150a).m6492d(new SGEComponent$loadEventFlow$1(this, null)), null, new C1130a(this, 0), 7);
    }

    /* JADX INFO: renamed from: c */
    public final Bitmap m5042c(Bitmap bitmap, boolean z9) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        LoggerBase loggerBase = this.f9485d;
        loggerBase.m4853d(AbstractC6317a.m14163g(bitmap.getWidth(), bitmap.getHeight(), "resizeBitmap Bitmap : ", "x"), new Object[0]);
        int i11 = this.f9489h;
        if (width > i11 || height > i11) {
            if (width >= height) {
                height = (height * i11) / width;
                width = i11;
            } else {
                width = (width * i11) / height;
                height = i11;
            }
            bitmap = Bitmap.createScaledBitmap(bitmap, width, height, z9);
            AbstractC6405j.m14277e(bitmap, "createScaledBitmap(...)");
        }
        loggerBase.m4853d(AbstractC6317a.m14163g(width, height, "getResizedBitmap resized Bitmap : ", "x"), new Object[0]);
        return bitmap;
    }

    /* JADX INFO: renamed from: d */
    public final void m5043d() {
        new LVMClientInfo();
        AiDrawingAppInfo.f8368a.getClass();
        String strM4786a = AiDrawingAppInfo.m4786a();
        String str = AiDrawingAppInfo.f8370c;
        if (str == null) {
            AbstractC6405j.m14283k("SIGNING_KEY");
            throw null;
        }
        SAccountTokenManager.f9392a.getClass();
        this.f9486e = new ClientInfo("voeocpsgfr", strM4786a, "com.samsung.android.app.smartcapture", str, SAccountTokenManager.m4998b(), SAccountTokenManager.m4999c());
        CoroutineSwitcher.Chain.m6489e(CoroutineSwitcher.m6487a(CoroutineSwitcher.f13150a).m6490b(new SGEComponent$initConnection$1(this, null)), null, new C1130a(this, 1), 7);
    }

    /* JADX INFO: renamed from: e */
    public final void m5044e(long j11, long j12, int i11, String str) {
        AILogRequester aILogRequester = AILogRequester.f8452a;
        DrawingActivity drawingActivity = this.f8397a;
        String packageName = drawingActivity.getPackageName();
        AbstractC6405j.m14277e(packageName, "getPackageName(...)");
        aILogRequester.getClass();
        AILogRequester.m4800b(i11, j11, j12, drawingActivity, packageName, str);
    }
}
