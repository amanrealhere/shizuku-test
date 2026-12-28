package com.samsung.android.app.smartcapture.baseutil.developermenu;

import androidx.lifecycle.C0548l0;
import com.samsung.android.app.SmartCaptureApplication;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC6405j;
import md.C7247b;
import mu.AbstractC7333p;
import mu.C7339v;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p021ay.C0921r1;
import p195hi.C5422b;
import p203hy.C5518c;
import p233j4.C6043b0;
import p233j4.C6078q0;
import p233j4.C6093y;
import p233j4.InterfaceC6057g;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p545x9.AbstractC11960z6;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/developermenu/ConfigurationDataStore;", "", "<init>", "()V", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ConfigurationDataStore {

    /* JADX INFO: renamed from: a */
    public static final ConfigurationDataStore f12928a = new ConfigurationDataStore();

    /* JADX INFO: renamed from: b */
    public static C6093y f12929b;

    private ConfigurationDataStore() {
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC6057g m6263a(SmartCaptureApplication smartCaptureApplication) {
        C6093y c6093y = f12929b;
        if (c6093y != null) {
            return c6093y;
        }
        ConfigurationSerializer serializer = ConfigurationSerializer.f12961a;
        C6078q0 c6078q0 = new C6078q0(11, smartCaptureApplication);
        C6237f c6237f = AbstractC0899k0.f3948a;
        ExecutorC6236e executorC6236e = ExecutorC6236e.f27668c;
        C0921r1 c0921r1M2363e = AbstractC0878d0.m2363e();
        executorC6236e.getClass();
        C5518c c5518cM2361c = AbstractC0878d0.m2361c(AbstractC11960z6.m21366c(c0921r1M2363e, executorC6236e));
        AbstractC6405j.m14278f(serializer, "serializer");
        C6093y c6093y2 = new C6093y(new C6043b0(serializer, new C5422b(5, c5518cM2361c), c6078q0), AbstractC7333p.m15779i(new C0548l0(C7339v.f30921a, (Continuation) null, 24)), new C7247b(9), c5518cM2361c);
        f12929b = c6093y2;
        return c6093y2;
    }
}
