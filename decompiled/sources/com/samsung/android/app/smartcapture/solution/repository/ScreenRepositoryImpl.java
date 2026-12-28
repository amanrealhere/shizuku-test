package com.samsung.android.app.smartcapture.solution.repository;

import android.content.Context;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.solution.model.BarcodeEntity;
import com.samsung.android.app.smartcapture.solution.model.MultimodalEntity;
import com.samsung.android.app.smartcapture.solution.model.OnScreenEntity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/repository/ScreenRepositoryImpl;", "", "Companion", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ScreenRepositoryImpl {

    /* JADX INFO: renamed from: c */
    public static final SecMpRepository f16935c;

    /* JADX INFO: renamed from: a */
    public final Context f16936a;

    /* JADX INFO: renamed from: b */
    public final LoggerBase f16937b;

    @Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/repository/ScreenRepositoryImpl$Companion;", "", "<init>", "()V", "TAG", "", "secMpRepository", "Lcom/samsung/android/app/smartcapture/solution/repository/SecMpRepository;", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
        Rune.f13043a.getClass();
        f16935c = Rune.m6396o() ? new SecMpMediaSearchDataSource() : new SecMpDataSource();
    }

    public ScreenRepositoryImpl(Context context) {
        AbstractC6405j.m14278f(context, "context");
        this.f16936a = context;
        Logger.f13199a.getClass();
        this.f16937b = Logger.Companion.m6513b("ScreenRepositoryImpl");
    }

    /* JADX INFO: renamed from: a */
    public final void m8023a(List list, Long l11) {
        Context context;
        SecMpRepository secMpRepository;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            this.f16937b.m6514d("insert: " + ((OnScreenEntity) it.next()), new Object[0]);
        }
        if (l11 != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof MultimodalEntity) {
                    arrayList.add(obj);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (true) {
                boolean zHasNext = it2.hasNext();
                context = this.f16936a;
                secMpRepository = f16935c;
                if (!zHasNext) {
                    break;
                } else {
                    secMpRepository.mo8028b(context, (MultimodalEntity) it2.next(), l11.longValue());
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list) {
                if (obj2 instanceof BarcodeEntity) {
                    arrayList2.add(obj2);
                }
            }
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                secMpRepository.mo8027a(context, (BarcodeEntity) it3.next(), l11.longValue());
            }
        }
    }
}
