package com.sec.spac.core.data.local.p075db.dao;

import android.graphics.RectF;
import androidx.sqlite.SQLiteConnection;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleUiViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropBoundaryHolder;
import com.samsung.android.app.smartcapture.aiassist.controller.selectiontype.SelectionMethod;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.Capsule;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.CapsuleType;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.EntityCapsule;
import com.samsung.android.app.smartcapture.aiassist.util.RectSelectionUtils;
import com.samsung.android.app.smartcapture.solution.model.TextEntity;
import com.samsung.android.p064ia.support.C2740a;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p484uq.C10397c;
import p566xx.AbstractC12165o;

/* JADX INFO: renamed from: com.sec.spac.core.data.local.db.dao.u */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3360u implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18916a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f18917b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Serializable f18918c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f18919d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Serializable f18920e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object f18921f;

    public /* synthetic */ C3360u(long j11, String str, Integer num, String str2, String str3) {
        this.f18917b = j11;
        this.f18918c = str;
        this.f18921f = num;
        this.f18919d = str2;
        this.f18920e = str3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i11 = this.f18916a;
        Object obj2 = this.f18921f;
        Serializable serializable = this.f18920e;
        Object obj3 = this.f18919d;
        Serializable serializable2 = this.f18918c;
        switch (i11) {
            case 0:
                return SpacTransparencyReportDao_Impl.lambda$markFailed$8(this.f18917b, (String) serializable2, (Integer) obj2, (String) obj3, (String) serializable, (SQLiteConnection) obj);
            default:
                ArrayList arrayList = (ArrayList) serializable2;
                CapsuleUiViewModel capsuleUiViewModel = (CapsuleUiViewModel) obj3;
                ArrayList arrayList2 = (ArrayList) serializable;
                SelectionMethod selectionMethod = (SelectionMethod) obj2;
                List entityCapsuleList = (List) obj;
                int i12 = CapsuleUiViewModel.f10813V1;
                AbstractC6405j.m14278f(entityCapsuleList, "entityCapsuleList");
                arrayList.addAll(entityCapsuleList);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((Capsule) it.next()).f12027d = this.f18917b;
                }
                if (!arrayList.isEmpty()) {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        if (((Capsule) it2.next()).getF12055f() == CapsuleType.WRITING_ASSIST) {
                            ArrayList arrayList3 = new ArrayList();
                            for (Object obj4 : arrayList) {
                                if (obj4 instanceof EntityCapsule) {
                                    arrayList3.add(obj4);
                                }
                            }
                            ArrayList arrayList4 = new ArrayList(AbstractC7333p.m15774d(arrayList3, 10));
                            Iterator it3 = arrayList3.iterator();
                            while (it3.hasNext()) {
                                arrayList4.add(AbstractC12165o.m21669X(((EntityCapsule) it3.next()).f12034j).toString());
                            }
                            Iterator it4 = AbstractC7332o.m15712B(arrayList4).iterator();
                            int length = 0;
                            while (it4.hasNext()) {
                                length += ((String) it4.next()).length();
                            }
                            ArrayList arrayList5 = new ArrayList();
                            for (Object obj5 : arrayList2) {
                                if (obj5 instanceof TextEntity) {
                                    arrayList5.add(obj5);
                                }
                            }
                            CropBoundaryHolder cropBoundaryHolder = capsuleUiViewModel.f10816M;
                            if (cropBoundaryHolder == null) {
                                AbstractC6405j.m14283k("cropBoundaryHolder");
                                throw null;
                            }
                            RectF rectF = cropBoundaryHolder.f11653b;
                            RectSelectionUtils.f12450a.getClass();
                            if (RectSelectionUtils.m6105a(rectF, arrayList5) - length < 5) {
                                arrayList.removeIf(new C2740a(23, new C10397c(27)));
                            }
                        }
                    }
                }
                capsuleUiViewModel.m5692j().m5936f(arrayList, selectionMethod != SelectionMethod.SELECTION_METHOD_DELAYED_CAPSULE);
                return Unit.f28134a;
        }
    }

    public /* synthetic */ C3360u(ArrayList arrayList, CapsuleUiViewModel capsuleUiViewModel, ArrayList arrayList2, SelectionMethod selectionMethod, long j11) {
        this.f18918c = arrayList;
        this.f18919d = capsuleUiViewModel;
        this.f18920e = arrayList2;
        this.f18921f = selectionMethod;
        this.f18917b = j11;
    }
}
