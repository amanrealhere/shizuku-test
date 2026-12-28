package com.samsung.android.app.smartcapture.solution.solutionadapter.mlkit;

import android.content.Context;
import ca.AbstractC1611i;
import ca.C1615m;
import ca.ExecutorC1614l;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.FeatureUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.AbstractC6405j;
import p116e9.C4213e;
import p116e9.InterfaceC4210b;
import p116e9.InterfaceC4218j;
import p143f9.C4679l;
import p238j9.InterfaceC6117a;
import p259k9.C6337j;
import p434ry.C9275a1;
import p522w9.AbstractC11267qe;
import p546xa.C11991n0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/mlkit/MlkitModelDownloadRequester;", "", "<init>", "()V", "ModuleInstallProgressListener", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class MlkitModelDownloadRequester {

    /* JADX INFO: renamed from: a */
    public final LoggerBase f17064a;

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/mlkit/MlkitModelDownloadRequester$ModuleInstallProgressListener;", "Lj9/a;", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public final class ModuleInstallProgressListener implements InterfaceC6117a {

        /* JADX INFO: renamed from: a */
        public final C6337j f17065a;

        public ModuleInstallProgressListener(C6337j c6337j) {
            this.f17065a = c6337j;
        }
    }

    public MlkitModelDownloadRequester() {
        Logger.f13199a.getClass();
        this.f17064a = Logger.Companion.m6513b("MlkitModelDownloadRequester");
    }

    /* JADX INFO: renamed from: a */
    public final void m8103a(Context context, List list) {
        Object objM20541a;
        AbstractC6405j.m14278f(context, "context");
        HashMap map = DeviceUtils.f12964a;
        boolean zM6379c = FeatureUtils.m6379c();
        LoggerBase loggerBase = this.f17064a;
        if (zM6379c) {
            loggerBase.mo6509a("The model from Google Play Services is not supported in china products", new Object[0]);
            return;
        }
        if (list.isEmpty()) {
            loggerBase.mo6509a("No optional module APIs provided for download", new Object[0]);
            return;
        }
        loggerBase.mo6511c("Options: " + list, new Object[0]);
        try {
            C6337j c6337j = new C6337j(context, C6337j.f27963j, InterfaceC4210b.f21325a, C4213e.f21327c);
            ModuleInstallProgressListener moduleInstallProgressListener = new ModuleInstallProgressListener(c6337j);
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add((InterfaceC4218j) it.next());
            }
            C1615m c1615mM14189e = c6337j.m14189e(new C4679l(arrayList, moduleInstallProgressListener));
            C11991n0 c11991n0 = new C11991n0(7, new C9275a1(12, this));
            c1615mM14189e.getClass();
            ExecutorC1614l executorC1614l = AbstractC1611i.f6536a;
            c1615mM14189e.m3457b(executorC1614l, c11991n0);
            c1615mM14189e.m3456a(executorC1614l, new C11991n0(8, this));
            objM20541a = c1615mM14189e;
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a != null) {
            loggerBase.mo6510b(AbstractC2834b.m8492i("failed to prepare: ", thM14262a.getMessage()), new Object[0]);
        }
    }
}
