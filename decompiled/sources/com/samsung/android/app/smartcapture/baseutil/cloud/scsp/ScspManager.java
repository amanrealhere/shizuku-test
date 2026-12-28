package com.samsung.android.app.smartcapture.baseutil.cloud.scsp;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.util.Pair;
import com.samsung.android.app.smartcapture.baseutil.cloud.scsp.control.ResourceDownloadState;
import com.samsung.android.app.smartcapture.baseutil.cloud.scsp.control.ScspRequest;
import com.samsung.android.app.smartcapture.baseutil.cloud.scsp.control.ScspResourceDownloadChecker;
import com.samsung.android.app.smartcapture.baseutil.cloud.scsp.control.ScspResourceUpdater;
import com.samsung.android.app.smartcapture.baseutil.cloud.scsp.remote.odm.dos.resource.ScspOdmDosResourceManager;
import com.samsung.android.app.smartcapture.baseutil.cloud.scsp.remote.pam.ScspPamManager;
import com.samsung.android.app.smartcapture.baseutil.cloud.scsp.utils.ScspFileUtil;
import com.samsung.android.app.smartcapture.baseutil.cloud.scsp.utils.ScspPreferences;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.lvmmanager.p065ai.direct.C2824b;
import com.samsung.android.scloud.lib.platform.api.ScpmApiContract;
import d30.C3849d;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.AbstractC6405j;
import mn.AbstractC7286a;
import p265kk.C6365a;
import p271kx.C6455o;
import p306m8.C7238b;
import p348on.AbstractC7883a;
import p348on.AbstractC7885c;
import p348on.C7884b;
import p348on.C7886d;
import p522w9.AbstractC11267qe;
import p545x9.AbstractC11864r6;
import p556xn.AbstractC12036b;
import p566xx.AbstractC12172v;
import p590yn.C12816b;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/cloud/scsp/ScspManager;", "", "<init>", "()V", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ScspManager {

    /* JADX INFO: renamed from: a */
    public static final ScspManager f12910a = new ScspManager();

    private ScspManager() {
    }

    /* JADX WARN: Code duplicated, block: B:25:0x009e  */
    /* JADX WARN: Code duplicated, block: B:78:0x0278  */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.String, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX INFO: renamed from: a */
    public static void m6255a(Context context, List list) {
        boolean z9;
        int i11;
        String strM6256a;
        float f11;
        Long lM21696q;
        AbstractC6405j.m14278f(context, "context");
        ScspResourceDownloadChecker scspResourceDownloadChecker = new ScspResourceDownloadChecker(context);
        if (list.isEmpty()) {
            return;
        }
        Object systemService = context.getSystemService("connectivity");
        AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
        int i12 = 1;
        ?? r11 = 0;
        if (networkCapabilities == null || !networkCapabilities.hasTransport(1)) {
            z9 = false;
        } else {
            ScspPreferences.f12924a.getClass();
            String strM6257a = ScspPreferences.m6257a(context, "key_last_scsp_service_request_time", null);
            long jLongValue = (strM6257a == null || (lM21696q = AbstractC12172v.m21696q(strM6257a)) == null) ? 0L : lM21696q.longValue();
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j11 = jCurrentTimeMillis < jLongValue ? Long.MAX_VALUE : jCurrentTimeMillis - jLongValue;
            boolean z11 = j11 < scspResourceDownloadChecker.f12918b;
            Log.m6504d("ScspResourceDownloadChecker", "isLastUpdateValid : " + z11 + ", elapsedTime : " + j11 + " ms");
            StringBuilder sb2 = new StringBuilder("isLastUpdateExpired : ");
            sb2.append(z11 ^ true);
            Log.m6504d("ScspResourceDownloadChecker", sb2.toString());
            if (z11) {
                z9 = false;
            } else {
                z9 = true;
            }
        }
        if (z9) {
            Log.m6502b("ScspResourceDownloadChecker", "can download resource");
        }
        if (z9) {
            Log.m6504d("ScspManager", "Resource can download: " + list);
            Log.m6504d("ScspManager", ScpmApiContract.Method.INITIALIZE);
            ScspPamManager.f12922a.getClass();
            Log.m6504d("ScspPamManager", "Start setUp ScspPam");
            C2824b c2824b = new C2824b(16);
            AbstractC7885c.f32797b.m2770e("setUp");
            synchronized (AbstractC7885c.f32796a) {
                Context applicationContext = context.getApplicationContext();
                C6455o c6455o = AbstractC7286a.f30820a;
                c6455o.f28243c = new C6365a(i12, applicationContext);
                c6455o.f28242b = new C6365a(i12, applicationContext);
                i11 = 80000000;
                if (AbstractC12036b.m21477d("rztysiq7d3")) {
                    throw new C7886d(80000000, "AccountInfoSupplier is null or empty");
                }
                C7238b c7238b = AbstractC7883a.f32789a;
                c7238b.f30697b = "rztysiq7d3";
                c7238b.f30698c = c2824b;
            }
            Log.m6504d("ScspPamManager", "End setUp ScspPam");
            Log.m6504d("ScspManager", "downloadResource: " + list);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ScspRequest scspRequestInfo = (ScspRequest) it.next();
                ScspOdmDosResourceManager.f12921a.getClass();
                AbstractC6405j.m14278f(scspRequestInfo, "scspRequestInfo");
                String str = scspRequestInfo.f12911a;
                try {
                    ScspPreferences scspPreferences = ScspPreferences.f12924a;
                    String str2 = scspRequestInfo.f12914d;
                    scspPreferences.getClass();
                    String strM6257a2 = ScspPreferences.m6257a(context, str2, r11);
                    if (strM6257a2 == null) {
                        strM6257a2 = "";
                    }
                    Log.m6504d("ScspOdmDosResourceManager", "download - ".concat(strM6257a2));
                    Log.m6504d("ScspOdmDosResourceManager", "ScspResource::list : " + str);
                    System.currentTimeMillis();
                    C12816b c12816b = new C12816b(new AbstractC11864r6[0]);
                    int i13 = C7886d.f32798c;
                    if (AbstractC12036b.m21477d(str)) {
                        throw new C7886d(i11, "contentKey is null or empty.");
                    }
                    Pair[] pairArr = {new Pair("contentKey", str)};
                    C7884b c7884b = c12816b.f36264a;
                    C3849d c3849d = new C3849d();
                    Object obj = c7884b.f32792c;
                    Pair pair = pairArr[0];
                    Object obj2 = pair.second;
                    if (obj2 == null) {
                        throw r11;
                    }
                    c3849d.put((String) pair.first, obj2);
                    throw r11;
                } catch (Throwable th2) {
                    Throwable thM14262a = Result.m14262a(AbstractC11267qe.m20541a(th2));
                    if (thM14262a != null) {
                        Log.m6502b("ScspOdmDosResourceManager", "Exception in download : " + thM14262a);
                    }
                    Log.m6504d("ScspManager", "updateResource");
                    ScspResourceUpdater.f12919a.getClass();
                    if (ScspResourceUpdater.f12920b != ResourceDownloadState.NOT_MODIFIED) {
                        String path = context.getFilesDir().getAbsolutePath() + File.separator + scspRequestInfo.f12912b + "/";
                        String str3 = scspRequestInfo.f12915e;
                        ScspFileUtil.f12923a.getClass();
                        AbstractC6405j.m14278f(path, "path");
                        File[] fileArrListFiles = new File(path).listFiles();
                        if (fileArrListFiles != null) {
                            ArrayList arrayList = new ArrayList();
                            for (File file : fileArrListFiles) {
                                if (file.isFile()) {
                                    String name = file.getName();
                                    AbstractC6405j.m14277e(name, "getName(...)");
                                    if (AbstractC12172v.m21686g(name, ".zip", false)) {
                                        arrayList.add(file);
                                    }
                                }
                            }
                            Iterator it2 = arrayList.iterator();
                            if (it2.hasNext()) {
                                String name2 = ((File) it2.next()).getName();
                                AbstractC6405j.m14277e(name2, "getName(...)");
                                strM6256a = ScspFileUtil.m6256a(name2);
                                while (it2.hasNext()) {
                                    String name3 = ((File) it2.next()).getName();
                                    AbstractC6405j.m14277e(name3, "getName(...)");
                                    String strM6256a2 = ScspFileUtil.m6256a(name3);
                                    if (strM6256a.compareTo(strM6256a2) < 0) {
                                        strM6256a = strM6256a2;
                                    }
                                }
                            } else {
                                strM6256a = null;
                            }
                            if (strM6256a == null) {
                                strM6256a = "0.0";
                            }
                        } else {
                            strM6256a = "0.0";
                        }
                        String str4 = scspRequestInfo.f12913c;
                        ScspPreferences.f12924a.getClass();
                        String strM6257a3 = ScspPreferences.m6257a(context, str3, str4);
                        if (strM6257a3 == null) {
                            strM6257a3 = "0";
                        }
                        Log.m6504d("ScspResourceUpdater", "updateResourceVer, version: ".concat(strM6256a));
                        float f12 = Float.parseFloat(str4);
                        float f13 = Float.parseFloat(strM6257a3);
                        if (f12 >= Float.parseFloat(strM6256a) || f13 >= Float.parseFloat(strM6256a)) {
                            float f14 = Float.parseFloat(str4);
                            Log.m6504d("ScspResourceUpdater", "localresource is update ".concat(str4));
                            f11 = f14;
                        } else {
                            f11 = Float.parseFloat(strM6256a);
                            Log.m6504d("ScspResourceUpdater", "resourceVer, update ".concat(strM6256a));
                        }
                        ScspPreferences.m6258b(context, str3, String.valueOf(f11));
                    }
                    ResourceDownloadState newState = ResourceDownloadState.NO_STATE;
                    AbstractC6405j.m14278f(newState, "newState");
                    ScspResourceUpdater.f12920b = newState;
                    r11 = 0;
                    i11 = 80000000;
                }
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            ScspPreferences scspPreferences2 = ScspPreferences.f12924a;
            Context context2 = scspResourceDownloadChecker.f12917a;
            String strValueOf = String.valueOf(jCurrentTimeMillis2);
            scspPreferences2.getClass();
            ScspPreferences.m6258b(context2, "key_last_scsp_service_request_time", strValueOf);
        }
    }
}
