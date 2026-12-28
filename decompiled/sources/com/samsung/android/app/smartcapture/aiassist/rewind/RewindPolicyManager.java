package com.samsung.android.app.smartcapture.aiassist.rewind;

import android.content.Context;
import com.samsung.android.app.smartcapture.baseutil.cloud.scpm.SCPMPolicyRepositoryImpl;
import com.samsung.android.app.smartcapture.baseutil.cloud.scpm.policy.PolicyInfo;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import com.samsung.android.view.SemWindowManager;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7339v;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p522w9.AbstractC11267qe;
import p566xx.AbstractC12151a;
import p566xx.AbstractC12172v;
import p578y9.AbstractC12417gd;
import p578y9.AbstractC12453id;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/rewind/RewindPolicyManager;", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class RewindPolicyManager {

    /* JADX INFO: renamed from: a */
    public final Context f12201a;

    /* JADX INFO: renamed from: b */
    public final LoggerBase f12202b;

    /* JADX INFO: renamed from: c */
    public final RewindPolicy f12203c;

    /* JADX INFO: renamed from: d */
    public final RewindPolicy f12204d;

    /* JADX INFO: renamed from: e */
    public final ArrayList f12205e;

    public RewindPolicyManager(Context context) {
        RewindPolicy rewindPolicyM6027b;
        RewindPolicy rewindPolicyM6027b2;
        AbstractC6405j.m14278f(context, "context");
        this.f12201a = context;
        Logger.f13199a.getClass();
        LoggerBase loggerBaseM6513b = Logger.Companion.m6513b("RewindPolicyManager");
        this.f12202b = loggerBaseM6513b;
        SCPMPolicyRepositoryImpl.f12893b.getClass();
        try {
            rewindPolicyM6027b = m6027b(new SCPMPolicyRepositoryImpl(context).m6227a(PolicyInfo.REWIND_APP_ALLOWLIST));
            loggerBaseM6513b.mo6511c("rewind scpm allowlist version = " + rewindPolicyM6027b.f12199b, new Object[0]);
        } catch (Throwable th2) {
            if (Result.m14262a(AbstractC11267qe.m20541a(th2)) != null) {
                loggerBaseM6513b.mo6510b("rewind load SCPM allowlist - FAILED", new Object[0]);
            }
            rewindPolicyM6027b = null;
        }
        this.f12203c = rewindPolicyM6027b;
        LoggerBase loggerBase = this.f12202b;
        try {
            InputStream inputStreamOpen = this.f12201a.getAssets().open("rewind_app_allowlist.json");
            AbstractC6405j.m14277e(inputStreamOpen, "open(...)");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, AbstractC12151a.f46090a), SpenSettingSelectionInfo.FIND_TYPE_PAINTING);
            try {
                String strM21966a = AbstractC12453id.m21966a(bufferedReader);
                bufferedReader.close();
                rewindPolicyM6027b2 = m6027b(strM21966a);
                loggerBase.mo6511c("rewind local allowlist version = " + rewindPolicyM6027b2.f12199b, new Object[0]);
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    AbstractC12417gd.m21935a(bufferedReader, th3);
                    throw th4;
                }
            }
        } catch (Exception unused) {
            loggerBase.mo6510b("rewind load local allowlist - FAILED", new Object[0]);
            rewindPolicyM6027b2 = null;
        }
        this.f12204d = rewindPolicyM6027b2;
        ArrayList arrayList = new ArrayList();
        this.f12205e = arrayList;
        RewindPolicy rewindPolicy = this.f12203c;
        Collection collection = rewindPolicy != null ? rewindPolicy.f12200c : null;
        arrayList.addAll((collection == null || collection.isEmpty() || (rewindPolicyM6027b2 != null ? rewindPolicyM6027b2.f12199b : 0) > (rewindPolicy != null ? rewindPolicy.f12199b : 0)) ? rewindPolicyM6027b2 != null ? rewindPolicyM6027b2.f12200c : C7339v.f30921a : collection);
    }

    /* JADX INFO: renamed from: b */
    public static RewindPolicy m6027b(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        String string = jSONObject.getString("version");
        AbstractC6405j.m14275c(string);
        int i11 = Integer.parseInt(AbstractC12172v.m21691l(string, ".", "", false));
        JSONArray jSONArray = jSONObject.getJSONArray("allowList");
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i12 = 0; i12 < length; i12++) {
            String string2 = jSONArray.getString(i12);
            AbstractC6405j.m14277e(string2, "getString(...)");
            arrayList.add(string2);
        }
        return new RewindPolicy(arrayList, i11, string);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m6028a() {
        List<SemWindowManager.VisibleWindowInfo> visibleWindowInfoList;
        Rune.f13043a.getClass();
        if (Rune.f13014L0 && (visibleWindowInfoList = SemWindowManager.getInstance().getVisibleWindowInfoList()) != null && !visibleWindowInfoList.isEmpty()) {
            for (SemWindowManager.VisibleWindowInfo visibleWindowInfo : visibleWindowInfoList) {
                ArrayList arrayList = this.f12205e;
                AbstractC6405j.m14275c(arrayList);
                if (arrayList.contains(visibleWindowInfo.packageName)) {
                    return true;
                }
            }
        }
        return false;
    }
}
