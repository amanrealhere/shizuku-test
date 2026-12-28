package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.voteresolver;

import com.samsung.android.app.smartcapture.solution.model.BarcodeEntity;
import com.samsung.android.app.smartcapture.solution.model.Classification;
import com.samsung.android.app.smartcapture.solution.model.MultimodalEntity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/voteresolver/VisionTextBasedVoteResolver;", "Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/voteresolver/VoteResolver;", "<init>", "()V", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class VisionTextBasedVoteResolver implements VoteResolver {

    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f17520a;

        static {
            int[] iArr = new int[Classification.values().length];
            try {
                iArr[Classification.COUPON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Classification.RESERVATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Classification.EVENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f17520a = iArr;
        }
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.voteresolver.VoteResolver
    /* JADX INFO: renamed from: a */
    public final List mo8238a(List collectedOnScreenEntityList, ArrayList arrayList, List list) {
        float f11;
        AbstractC6405j.m14278f(collectedOnScreenEntityList, "collectedOnScreenEntityList");
        if (!arrayList.isEmpty() && !list.isEmpty()) {
            int i11 = WhenMappings.f17520a[((MultimodalEntity) AbstractC7332o.m15720H(list)).f16688c.ordinal()];
            float f12 = i11 != 1 ? i11 != 2 ? 0.5f : 0.66f : 0.56f;
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (((MultimodalEntity) it.next()).f16687b > 0.75f) {
                        ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(list, 10));
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(Float.valueOf(((MultimodalEntity) it2.next()).f16687b));
                        }
                        float fM15767y = (float) AbstractC7332o.m15767y(arrayList2);
                        Iterator it3 = arrayList.iterator();
                        while (it3.hasNext()) {
                            MultimodalEntity multimodalEntity = (MultimodalEntity) it3.next();
                            float f13 = multimodalEntity.f16687b;
                            if (f13 < fM15767y) {
                                f13 = fM15767y;
                            }
                            multimodalEntity.f16687b = f13;
                        }
                        return arrayList;
                    }
                }
            }
            if (!list.isEmpty()) {
                Iterator it4 = list.iterator();
                while (it4.hasNext()) {
                    if (((MultimodalEntity) it4.next()).f16687b > f12) {
                        Iterator it5 = list.iterator();
                        while (it5.hasNext()) {
                            MultimodalEntity multimodalEntity2 = (MultimodalEntity) it5.next();
                            float f14 = multimodalEntity2.f16687b;
                            if (f14 < 0.75f) {
                                f14 = 0.75f;
                            }
                            multimodalEntity2.f16687b = f14;
                        }
                    }
                }
            }
            return list;
        }
        if (!arrayList.isEmpty() && !arrayList.isEmpty()) {
            Iterator it6 = arrayList.iterator();
            while (it6.hasNext()) {
                if (((MultimodalEntity) it6.next()).f16687b > 0.75f) {
                    return arrayList;
                }
            }
        }
        if (!list.isEmpty()) {
            int i12 = WhenMappings.f17520a[((MultimodalEntity) AbstractC7332o.m15720H(list)).f16688c.ordinal()];
            if (i12 != 1) {
                f11 = i12 != 3 ? 0.68f : 0.65f;
            } else {
                ArrayList arrayList3 = new ArrayList();
                for (Object obj : collectedOnScreenEntityList) {
                    if (obj instanceof BarcodeEntity) {
                        arrayList3.add(obj);
                    }
                }
                f11 = !arrayList3.isEmpty() ? 0.64f : 0.81f;
            }
            if (!list.isEmpty()) {
                Iterator it7 = list.iterator();
                while (it7.hasNext()) {
                    if (((MultimodalEntity) it7.next()).f16687b > f11) {
                        Iterator it8 = list.iterator();
                        while (it8.hasNext()) {
                            MultimodalEntity multimodalEntity3 = (MultimodalEntity) it8.next();
                            float f15 = multimodalEntity3.f16687b;
                            if (f15 < 0.75f) {
                                f15 = 0.75f;
                            }
                            multimodalEntity3.f16687b = f15;
                        }
                        return list;
                    }
                }
            }
        }
        return C7339v.f30921a;
    }
}
