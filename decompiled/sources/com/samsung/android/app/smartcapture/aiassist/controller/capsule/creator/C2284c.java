package com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Rect;
import android.net.Uri;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.smartcapture.aiassist.music.MusicHelper;
import com.samsung.android.app.smartcapture.aiassist.music.spotify.SpotifyApi;
import com.samsung.android.app.smartcapture.baseutil.analytics.intelligentanalytics.IntelligentAnalyticsHelperWrapper;
import com.samsung.android.app.smartcapture.baseutil.analytics.intelligentanalytics.UserInteractionIAManager;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.jobs.CancellableJobsUtils;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.solution.model.MultimodalEntity;
import com.samsung.android.app.smartcapture.solution.model.TextEntity;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.p064ia.support.IaLog;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import p021ay.AbstractC0878d0;
import p021ay.C0915p1;
import p405qu.C8703g;

/* JADX INFO: renamed from: com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2284c implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BasicCapsuleCreator f10986a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MultimodalEntity f10987b;

    public /* synthetic */ C2284c(BasicCapsuleCreator basicCapsuleCreator, MultimodalEntity multimodalEntity) {
        this.f10986a = basicCapsuleCreator;
        this.f10987b = multimodalEntity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Throwable {
        String query;
        boolean z9;
        C0915p1 c0915p1M6009d;
        BasicCapsuleCreator basicCapsuleCreator = this.f10986a;
        MultimodalEntity multimodalEntity = this.f10987b;
        LocalTime localTime = BasicCapsuleCreator.f10918l;
        UserInteractionIAManager.Companion companion = UserInteractionIAManager.f12865g;
        Context context = basicCapsuleCreator.f10905a;
        companion.getClass();
        UserInteractionIAManager userInteractionIAManagerM6210a = UserInteractionIAManager.Companion.m6210a(context);
        Context context2 = userInteractionIAManagerM6210a.f12855a;
        if (context2 == null) {
            AbstractC6405j.m14283k("context");
            throw null;
        }
        ComponentName componentNameM6278C = DeviceUtils.m6278C(context2);
        String packageName = componentNameM6278C != null ? componentNameM6278C.getPackageName() : null;
        IntelligentAnalyticsHelperWrapper intelligentAnalyticsHelperWrapperM6206a = userInteractionIAManagerM6210a.m6206a();
        IaLog iaLogBuild = new IaLog.Builder("screen_ai_ui_recommend_music").putLog("top_activity_music_capsule_recommended", packageName).build();
        AbstractC6405j.m14277e(iaLogBuild, "build(...)");
        intelligentAnalyticsHelperWrapperM6206a.mo6205b(iaLogBuild);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = basicCapsuleCreator.f10908d;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayList2) {
            if (obj2 instanceof TextEntity) {
                arrayList3.add(obj2);
            }
        }
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            for (OcrData.LineInfo lineInfo : ((TextEntity) it.next()).f16756c.getLineList()) {
                if (Rect.intersects(multimodalEntity.f16686a, lineInfo.getRect())) {
                    arrayList.add(lineInfo.toString());
                }
            }
        }
        if (arrayList.isEmpty()) {
            basicCapsuleCreator.f10919j.m6514d("media: empty", new Object[0]);
            ArrayList arrayList4 = basicCapsuleCreator.f10908d;
            ArrayList arrayList5 = new ArrayList();
            for (Object obj3 : arrayList4) {
                if (obj3 instanceof TextEntity) {
                    arrayList5.add(obj3);
                }
            }
            TextEntity textEntity = (TextEntity) AbstractC7332o.m15722J(arrayList5);
            query = String.valueOf(textEntity != null ? textEntity.f16756c : null);
        } else {
            query = AbstractC7332o.m15727O(arrayList, " ", null, null, null, 62);
        }
        basicCapsuleCreator.f10919j.m6514d(AbstractC2834b.m8492i("media: ", query), new Object[0]);
        Context applicationContext = basicCapsuleCreator.f10905a.getApplicationContext();
        AbstractC6405j.m14277e(applicationContext, "getApplicationContext(...)");
        LoggerBase loggerBase = new MusicHelper(applicationContext).f12092a;
        AbstractC6405j.m14278f(query, "query");
        SpotifyApi spotifyApi = new SpotifyApi(applicationContext);
        LoggerBase loggerBase2 = spotifyApi.f12101b;
        try {
            PackageInfo packageInfo = applicationContext.getPackageManager().getPackageInfo("com.spotify.music", PackageManager.PackageInfoFlags.of(1L));
            AbstractC6405j.m14277e(packageInfo, "getPackageInfo(...)");
            ApplicationInfo applicationInfo = packageInfo.applicationInfo;
            z9 = applicationInfo != null ? applicationInfo.enabled : false;
            loggerBase2.m6514d("package enabled : " + z9, new Object[0]);
        } catch (Exception unused) {
            loggerBase2.mo6509a("package not installed", new Object[0]);
            z9 = false;
        }
        if (z9) {
            loggerBase.m6514d("start search and play", new Object[0]);
            c0915p1M6009d = spotifyApi.m6009d(query);
        } else {
            loggerBase.mo6510b("musicApi is not available", new Object[0]);
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/details?id=com.spotify.music"));
            intent.addFlags(268435456);
            spotifyApi.f12100a.startActivity(intent);
            c0915p1M6009d = null;
        }
        boolean zIsCancelled = true;
        if (c0915p1M6009d != null) {
            CancellableJobsUtils.f13147a.getClass();
            ArrayList arrayList6 = CancellableJobsUtils.f13149c;
            synchronized (arrayList6) {
                arrayList6.add(c0915p1M6009d);
            }
            AbstractC0878d0.m2349G(C8703g.f36530a, new BasicCapsuleCreator$searchAndPlay$1$1(c0915p1M6009d, null));
            synchronized (arrayList6) {
                arrayList6.remove(c0915p1M6009d);
                if (c0915p1M6009d.mo2415a()) {
                    c0915p1M6009d.mo2419e(null);
                }
            }
            UserInteractionIAManager.Companion companion2 = UserInteractionIAManager.f12865g;
            Context context3 = basicCapsuleCreator.f10905a;
            companion2.getClass();
            UserInteractionIAManager userInteractionIAManagerM6210a2 = UserInteractionIAManager.Companion.m6210a(context3);
            Context context4 = userInteractionIAManagerM6210a2.f12855a;
            if (context4 == null) {
                AbstractC6405j.m14283k("context");
                throw null;
            }
            ComponentName componentNameM6278C2 = DeviceUtils.m6278C(context4);
            String packageName2 = componentNameM6278C2 != null ? componentNameM6278C2.getPackageName() : null;
            IntelligentAnalyticsHelperWrapper intelligentAnalyticsHelperWrapperM6206a2 = userInteractionIAManagerM6210a2.m6206a();
            IaLog iaLogBuild2 = new IaLog.Builder("screen_ai_ui_select_music").putLog("top_activity_user_selected_music", packageName2).build();
            AbstractC6405j.m14277e(iaLogBuild2, "build(...)");
            intelligentAnalyticsHelperWrapperM6206a2.mo6205b(iaLogBuild2);
            zIsCancelled = true ^ c0915p1M6009d.isCancelled();
        }
        return Boolean.valueOf(zIsCancelled);
    }
}
