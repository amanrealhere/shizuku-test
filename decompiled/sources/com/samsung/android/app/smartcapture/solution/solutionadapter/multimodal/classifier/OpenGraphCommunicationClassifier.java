package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier;

import android.content.Context;
import android.graphics.Bitmap;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.FeatureUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContext;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenMetaData;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.model.Classification;
import com.samsung.android.app.smartcapture.solution.model.MultimodalEntity;
import com.samsung.android.app.smartcapture.solution.model.OpenGraphCommunication;
import com.samsung.android.sdk.scs.p071ai.visual.c2pa.C2paManifestList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7313b0;
import mu.AbstractC7333p;
import mu.C7339v;
import p545x9.AbstractC11664aa;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/OpenGraphCommunicationClassifier;", "Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/Classifier;", "Companion", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class OpenGraphCommunicationClassifier implements Classifier {

    /* JADX INFO: renamed from: a */
    public static final Object f17222a = null;

    /* JADX INFO: renamed from: b */
    public static final Object f17223b = null;

    /* JADX INFO: renamed from: c */
    public static final Object f17224c;

    @Metadata(m14255d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u000bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/OpenGraphCommunicationClassifier$Companion;", "", "<init>", "()V", "TAG", "", "globalAppMap", "", "Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/OpenGraphCommunicationClassifier$Companion$GlobalBrandName;", "chineseAppMap", "allowedAppMap", "GlobalBrandName", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {

        /* JADX WARN: Enum visitor error
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.OpenGraphCommunicationClassifier$Companion$GlobalBrandName[], still in use, count: 1, list:
          (r0v1 com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.OpenGraphCommunicationClassifier$Companion$GlobalBrandName[]) from 0x0064: INVOKE 
          (r0v1 com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.OpenGraphCommunicationClassifier$Companion$GlobalBrandName[])
         STATIC call: x9.aa.a(java.lang.Enum[]):tu.a A[MD:(java.lang.Enum[]):tu.a (m), WRAPPED]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
        	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
        	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
         */
        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        @Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/OpenGraphCommunicationClassifier$Companion$GlobalBrandName;", "", "", "brandName", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "UNKNOWN", "KAKAO", "WHATSAPP", "GOOGLE_MESSAGE", "SNAPCHAT", "SAMSUNG_MESSAGE", "WE_CHAT", "QQ", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
        public static final class GlobalBrandName {
            UNKNOWN(C2paManifestList.UNKNOWN_VALUE),
            KAKAO("KakaoTalk"),
            WHATSAPP("WhatsApp"),
            GOOGLE_MESSAGE("Google Message"),
            SNAPCHAT("Snapchat"),
            SAMSUNG_MESSAGE("Samsung Message"),
            WE_CHAT("WeChat"),
            QQ("QQ");

            private static final /* synthetic */ EnumEntries $ENTRIES;
            private final String brandName;

            static {
                $ENTRIES = AbstractC11664aa.m20951a(globalBrandNameArr);
            }

            public GlobalBrandName(String str) {
                super(str, i);
                this.brandName = str;
            }

            public static GlobalBrandName valueOf(String str) {
                return (GlobalBrandName) Enum.valueOf(GlobalBrandName.class, str);
            }

            public static GlobalBrandName[] values() {
                return (GlobalBrandName[]) $VALUES.clone();
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getBrandName() {
                return this.brandName;
            }
        }

        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
        Map mapM15640g = AbstractC7313b0.m15640g(new Pair("com.kakao.talk", Companion.GlobalBrandName.KAKAO), new Pair("com.whatsapp", Companion.GlobalBrandName.WHATSAPP), new Pair("com.google.android.apps.messaging", Companion.GlobalBrandName.GOOGLE_MESSAGE), new Pair("com.snapchat.android", Companion.GlobalBrandName.SNAPCHAT), new Pair("com.samsung.android.messaging", Companion.GlobalBrandName.SAMSUNG_MESSAGE));
        Map mapM15640g2 = AbstractC7313b0.m15640g(new Pair("com.tencent.mm", Companion.GlobalBrandName.WE_CHAT), new Pair("com.tencent.mobileqq", Companion.GlobalBrandName.QQ));
        HashMap map = DeviceUtils.f12964a;
        if (FeatureUtils.m6379c()) {
            mapM15640g = AbstractC7313b0.m15641h(mapM15640g, mapM15640g2);
        }
        f17224c = mapM15640g;
    }

    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Object, java.util.Map] */
    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.Classifier
    /* JADX INFO: renamed from: a */
    public final List mo8109a(Context context, Bitmap bitmap, List collectedOnScreenEntityList, ScreenAiOption screenAiOption, ScreenAiContext screenAiContext) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(collectedOnScreenEntityList, "collectedOnScreenEntityList");
        ScreenMetaData screenMetaData = screenAiContext.f16481d;
        String str = screenMetaData != null ? screenMetaData.f16492a : null;
        C7339v c7339v = C7339v.f30921a;
        if (str == null) {
            Log.m6501a("CommunicationClassifier", "packageName == null");
            return c7339v;
        }
        ?? r11 = f17224c;
        if (!r11.keySet().contains(str)) {
            return c7339v;
        }
        Companion.GlobalBrandName globalBrandName = (Companion.GlobalBrandName) r11.get(str);
        if (globalBrandName == null) {
            globalBrandName = Companion.GlobalBrandName.UNKNOWN;
        }
        return AbstractC7333p.m15779i(new MultimodalEntity(DeviceUtils.m6348x(context), 0.0f, Classification.OPEN_GRAPH_COMMUNICATION, false, null, new OpenGraphCommunication(str, globalBrandName.getBrandName()), 442));
    }
}
