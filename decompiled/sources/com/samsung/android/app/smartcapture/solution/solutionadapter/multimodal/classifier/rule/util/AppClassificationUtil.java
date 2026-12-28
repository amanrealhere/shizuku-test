package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.util;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.util.Base64;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContext;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenMetaData;
import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.AppClassificationInfo;
import com.samsung.android.media.SemExtendedFormat;
import com.samsung.android.ocr.AbstractC2834b;
import java.io.File;
import java.net.URL;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6864m;
import mu.AbstractC7332o;
import mu.C7339v;
import org.json.JSONObject;
import p004a3.AbstractC0073a;
import p474u9.AbstractC10177l0;
import p522w9.AbstractC11267qe;
import p566xx.AbstractC12151a;
import p566xx.AbstractC12165o;
import p578y9.AbstractC12417gd;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/rule/util/AppClassificationUtil;", "", "<init>", "()V", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class AppClassificationUtil {

    /* JADX INFO: renamed from: a */
    public static final AppClassificationUtil f17471a = new AppClassificationUtil();

    /* JADX INFO: renamed from: b */
    public static final LoggerBase f17472b;

    /* JADX INFO: renamed from: c */
    public static final Uri f17473c;

    static {
        Logger.f13199a.getClass();
        f17472b = Logger.Companion.m6513b("AppClassificationUtil");
        f17473c = Uri.parse("content://secmedia/media");
    }

    private AppClassificationUtil() {
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0081 A[Catch: all -> 0x000d, TryCatch #0 {all -> 0x000d, blocks: (B:3:0x0005, B:5:0x000a, B:10:0x0013, B:12:0x0017, B:14:0x0021, B:17:0x002b, B:19:0x002f, B:46:0x0081, B:49:0x008b, B:50:0x008d, B:53:0x0094, B:22:0x0036, B:23:0x003a, B:25:0x0040, B:27:0x004e, B:31:0x0057, B:33:0x005d, B:36:0x0069, B:39:0x0070, B:41:0x0076), top: B:60:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0089 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x008b A[Catch: all -> 0x000d, TryCatch #0 {all -> 0x000d, blocks: (B:3:0x0005, B:5:0x000a, B:10:0x0013, B:12:0x0017, B:14:0x0021, B:17:0x002b, B:19:0x002f, B:46:0x0081, B:49:0x008b, B:50:0x008d, B:53:0x0094, B:22:0x0036, B:23:0x003a, B:25:0x0040, B:27:0x004e, B:31:0x0057, B:33:0x005d, B:36:0x0069, B:39:0x0070, B:41:0x0076), top: B:60:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0093 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:53:0x0094 A[Catch: all -> 0x000d, TRY_LEAVE, TryCatch #0 {all -> 0x000d, blocks: (B:3:0x0005, B:5:0x000a, B:10:0x0013, B:12:0x0017, B:14:0x0021, B:17:0x002b, B:19:0x002f, B:46:0x0081, B:49:0x008b, B:50:0x008d, B:53:0x0094, B:22:0x0036, B:23:0x003a, B:25:0x0040, B:27:0x004e, B:31:0x0057, B:33:0x005d, B:36:0x0069, B:39:0x0070, B:41:0x0076), top: B:60:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x00a1  */
    /* JADX INFO: renamed from: a */
    public static boolean m8218a(ScreenAiContext screenAiContext, List list) {
        Object objM20541a;
        Throwable thM14262a;
        String host;
        boolean z9;
        String path;
        LoggerBase loggerBase = f17472b;
        ScreenMetaData screenMetaData = screenAiContext.f16481d;
        try {
            AppClassificationUtil appClassificationUtil = f17471a;
            String str = screenMetaData != null ? screenMetaData.f16492a : null;
            String str2 = screenMetaData != null ? screenMetaData.f16493b : null;
            appClassificationUtil.getClass();
            if (m8222e(str, str2, list)) {
                loggerBase.mo6511c("Package found in policy", new Object[0]);
                return true;
            }
            URL url = screenMetaData != null ? screenMetaData.f16495d : null;
            if (!list.isEmpty()) {
                Iterator it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        AppClassificationInfo appClassificationInfo = (AppClassificationInfo) it.next();
                        String urlHost = appClassificationInfo.getUrlHost();
                        String str3 = appClassificationInfo.f16777e;
                        if (urlHost != null) {
                            if (urlHost.length() != 0) {
                                if (url == null || (host = url.getHost()) == null || !AbstractC12165o.m21672s(host, appClassificationInfo.getUrlHost(), false) || (str3 != null && str3.length() != 0 && ((path = url.getPath()) == null || !AbstractC12165o.m21672s(path, str3, false)))) {
                                }
                                z9 = true;
                            }
                        }
                    }
                    if (z9) {
                        loggerBase.mo6511c("Url found in policy", new Object[0]);
                        return true;
                    }
                    if (m8221d(screenMetaData != null ? screenMetaData.f16494c : null, list)) {
                        return true;
                    }
                    objM20541a = Unit.f28134a;
                    thM14262a = Result.m14262a(objM20541a);
                    if (thM14262a != null) {
                        loggerBase.mo6510b(AbstractC0073a.m163o("checkDataInAllowlist() failed ", thM14262a.getCause()), new Object[0]);
                    }
                    return false;
                }
            }
            z9 = false;
            if (z9) {
                loggerBase.mo6511c("Url found in policy", new Object[0]);
                return true;
            }
            if (m8221d(screenMetaData != null ? screenMetaData.f16494c : null, list)) {
                return true;
            }
            objM20541a = Unit.f28134a;
            thM14262a = Result.m14262a(objM20541a);
            if (thM14262a != null) {
                loggerBase.mo6510b(AbstractC0073a.m163o("checkDataInAllowlist() failed ", thM14262a.getCause()), new Object[0]);
            }
            return false;
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static List m8219b(Context context, Uri imageUri) {
        Exception exc;
        String string;
        byte[] data;
        Object objM20541a;
        Object objM20541a2;
        Throwable th2;
        String str;
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(imageUri, "imageUri");
        LoggerBase loggerBase = f17472b;
        try {
            Cursor cursorQuery = context.getContentResolver().query(imageUri, new String[]{"_data"}, null, null, null);
            if (cursorQuery != null) {
                try {
                    string = cursorQuery.moveToNext() ? cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data")) : null;
                    try {
                        loggerBase.m6514d("Media path for uri ", new Object[0]);
                        try {
                            cursorQuery.close();
                        } catch (Exception e2) {
                            exc = e2;
                            loggerBase.mo6510b(AbstractC0073a.m163o("cannot fetch media information from SecMp : ", exc.getCause()), new Object[0]);
                        }
                    } catch (Throwable th3) {
                        str = string;
                        th2 = th3;
                        try {
                            throw th2;
                        } catch (Throwable th4) {
                            try {
                                AbstractC12417gd.m21935a(cursorQuery, th2);
                                throw th4;
                            } catch (Exception e11) {
                                exc = e11;
                                string = str;
                                loggerBase.mo6510b(AbstractC0073a.m163o("cannot fetch media information from SecMp : ", exc.getCause()), new Object[0]);
                                return string == null ? null : null;
                            }
                        }
                    }
                } catch (Throwable th5) {
                    th2 = th5;
                    str = null;
                }
            } else {
                string = null;
            }
        } catch (Exception e12) {
            exc = e12;
            string = null;
        }
        if (string == null && (data = SemExtendedFormat.getData(new File(string), "Captured_App_Info")) != null) {
            try {
                objM20541a = Base64.decode(data, 2);
            } catch (Throwable th6) {
                objM20541a = AbstractC11267qe.m20541a(th6);
            }
            Throwable thM14262a = Result.m14262a(objM20541a);
            if (thM14262a != null) {
                loggerBase.mo6510b(String.valueOf(thM14262a.getMessage()), new Object[0]);
            }
            Object obj = data;
            if (!(objM20541a instanceof C6864m)) {
                obj = objM20541a;
            }
            byte[] bArr = (byte[]) obj;
            try {
                AbstractC6405j.m14275c(bArr);
                String string2 = new JSONObject(new String(bArr, AbstractC12151a.f46090a)).getString("comp");
                loggerBase.mo6511c("getComponentInfoFromUri: " + string2, new Object[0]);
                AbstractC6405j.m14275c(string2);
                objM20541a2 = AbstractC12165o.m21661P(string2, new String[]{"/"}, 6);
            } catch (Throwable th7) {
                objM20541a2 = AbstractC11267qe.m20541a(th7);
            }
            Throwable thM14262a2 = Result.m14262a(objM20541a2);
            if (thM14262a2 != null) {
                loggerBase.mo6510b(String.valueOf(thM14262a2.getMessage()), new Object[0]);
            }
            if (objM20541a2 instanceof C6864m) {
                objM20541a2 = C7339v.f30921a;
            }
            return (List) objM20541a2;
        }
    }

    /* JADX INFO: renamed from: c */
    public static Long m8220c(Context context, Uri imageUri) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(imageUri, "imageUri");
        Long lValueOf = null;
        try {
            Cursor cursorQuery = context.getContentResolver().query(imageUri, new String[]{"_id"}, null, null, null);
            if (cursorQuery == null) {
                return null;
            }
            try {
                if (cursorQuery.moveToNext()) {
                    lValueOf = Long.valueOf(cursorQuery.getLong(cursorQuery.getColumnIndex("_id")));
                }
                cursorQuery.close();
                return lValueOf;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    AbstractC12417gd.m21935a(cursorQuery, th2);
                    throw th3;
                }
            }
        } catch (Exception e2) {
            f17472b.mo6510b(AbstractC10177l0.m19440f(e2, "cannot fetch media id information from SecMp : "), new Object[0]);
            return lValueOf;
        }
    }

    /* JADX INFO: renamed from: d */
    public static boolean m8221d(String str, List list) {
        boolean zIsEmpty = list.isEmpty();
        LoggerBase loggerBase = f17472b;
        if (!zIsEmpty) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                List appName = ((AppClassificationInfo) it.next()).getAppName();
                if (appName != null && AbstractC7332o.m15710A(appName, str)) {
                    loggerBase.mo6511c(AbstractC2834b.m8493j("App name [", str, "] found in policy"), new Object[0]);
                    return true;
                }
            }
        }
        loggerBase.mo6511c(AbstractC2834b.m8493j("App name [", str, "] not found in policy"), new Object[0]);
        return false;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m8222e(String str, String str2, List list) {
        Object objM20541a;
        Object next;
        AppClassificationInfo appClassificationInfo;
        boolean zM14274b;
        LoggerBase loggerBase = f17472b;
        Object obj = null;
        if (str != null) {
            try {
                Iterator it = list.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!AbstractC6405j.m14274b(((AppClassificationInfo) next).getCom.samsung.android.scloud.lib.platform.api.ScpmApiContract.Key.PACKAGE_NAME java.lang.String(), str));
                appClassificationInfo = (AppClassificationInfo) next;
            } catch (Throwable th2) {
                objM20541a = AbstractC11267qe.m20541a(th2);
            }
        } else {
            appClassificationInfo = null;
        }
        if (appClassificationInfo != null) {
            if (str2 != null) {
                List blockedComponents = appClassificationInfo.getBlockedComponents();
                zM14274b = AbstractC6405j.m14274b(blockedComponents != null ? Boolean.valueOf(blockedComponents.contains(str2)) : null, Boolean.TRUE);
            } else {
                zM14274b = false;
            }
            if (!zM14274b) {
                loggerBase.mo6511c("Package found in policy", new Object[0]);
                return true;
            }
            obj = Unit.f28134a;
        }
        objM20541a = obj;
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a != null) {
            loggerBase.mo6510b(AbstractC2834b.m8492i("isPackageMatched failed ", thM14262a.getMessage()), new Object[0]);
        }
        return false;
    }
}
