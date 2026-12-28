package com.samsung.android.app.smartcapture.aiassist.controller.capsule;

import com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.AbstractCapsuleAdaptor;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor.EntityCapsuleAdaptor;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.Capsule;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.CapsuleType;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.EntityCapsule;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.ExternalSearchCapsule;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7336s;
import p545x9.AbstractC11726g0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/MoreCapsuleController;", "", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class MoreCapsuleController {

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ int f10849e = 0;

    /* JADX INFO: renamed from: a */
    public final ActionLayoutManager f10850a;

    /* JADX INFO: renamed from: b */
    public final LoggerBase f10851b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f10852c;

    /* JADX INFO: renamed from: d */
    public final ArrayList f10853d;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/MoreCapsuleController$Companion;", "", "<init>", "()V", "CAPSULE_SEPARATOR", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
    }

    public MoreCapsuleController(WeakReference weakReference, ActionLayoutManager actionLayoutManager) {
        this.f10850a = actionLayoutManager;
        Logger.f13199a.getClass();
        this.f10851b = Logger.Companion.m6513b("MoreCapsuleController");
        this.f10852c = new ArrayList();
        this.f10853d = new ArrayList();
    }

    /* JADX INFO: renamed from: a */
    public final void m5704a(Capsule capsule, AbstractCapsuleAdaptor abstractCapsuleAdaptor, boolean z9) {
        AbstractC6405j.m14278f(capsule, "capsule");
        if (capsule instanceof ExternalSearchCapsule) {
            Rune.f13043a.getClass();
            if (!((Boolean) Rune.f13038X0.getValue()).booleanValue() && ((ExternalSearchCapsule) capsule).f12043i == CapsuleType.EXTERNAL_SEARCH_BIXBY) {
                this.f10851b.mo6509a("wrong capsule to call bixby was detected, ignore it.", new Object[0]);
                return;
            }
        }
        Comparator comparator = new Comparator() { // from class: com.samsung.android.app.smartcapture.aiassist.controller.capsule.MoreCapsuleController$addMoreCapsuleInternal$$inlined$compareBy$1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                CapsulePriority.INSTANCE.getClass();
                return AbstractC11726g0.m21021b(CapsulePriority.Companion.m5686a((Capsule) obj), CapsulePriority.Companion.m5686a((Capsule) obj2));
            }
        };
        ArrayList<Capsule> arrayList = this.f10852c;
        for (Capsule capsule2 : arrayList) {
            if (Rune.f12992A0 && (capsule2 instanceof EntityCapsule) && (capsule instanceof EntityCapsule)) {
                EntityCapsule entityCapsule = (EntityCapsule) capsule2;
                EntityCapsule entityCapsule2 = (EntityCapsule) capsule;
                if (AbstractC6405j.m14274b(entityCapsule.f12032h, entityCapsule2.f12032h) && AbstractC6405j.m14274b(entityCapsule.f12029e, entityCapsule2.f12029e)) {
                    return;
                }
            } else if (AbstractC6405j.m14274b(capsule2.getF12039e(), capsule.getF12039e())) {
                return;
            }
        }
        if (Rune.f12992A0 && abstractCapsuleAdaptor != null && (abstractCapsuleAdaptor instanceof EntityCapsuleAdaptor)) {
            List listM15712B = AbstractC7332o.m15712B(((EntityCapsuleAdaptor) abstractCapsuleAdaptor).f10885q);
            if (listM15712B.isEmpty()) {
                listM15712B = null;
            }
            if (listM15712B != null) {
                Iterator it = listM15712B.iterator();
                while (it.hasNext()) {
                    arrayList.add((EntityCapsule) it.next());
                }
            } else {
                arrayList.add(capsule);
            }
        } else {
            arrayList.add(capsule);
        }
        if (arrayList.size() > 1) {
            AbstractC7336s.m15787q(arrayList, comparator);
        }
        if (z9) {
            this.f10853d.add(capsule);
        }
        if (arrayList.isEmpty()) {
            return;
        }
        this.f10850a.m5664e();
    }
}
