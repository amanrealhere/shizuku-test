package com.samsung.android.app.smartcapture.solution.solutionadapter.barcode;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import com.samsung.android.app.sdk.deepsky.barcode.action.abstraction.Action;
import com.samsung.android.app.sdk.deepsky.barcode.result.ActionUIResource;
import com.samsung.android.app.sdk.deepsky.barcode.result.Barcode;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContext;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.model.BarcodeAction;
import com.samsung.android.app.smartcapture.solution.model.BarcodeEntity;
import com.samsung.android.app.smartcapture.solution.model.BarcodeType;
import com.samsung.android.app.smartcapture.solution.model.BarcodeUiResource;
import com.samsung.android.app.smartcapture.solution.solutionadapter.SolutionAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6864m;
import mu.AbstractC7329l;
import mu.AbstractC7333p;
import p434ry.C9275a1;
import p522w9.AbstractC11267qe;
import p566xx.AbstractC12165o;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/barcode/DeepSkyBarcodeSolutionAdapter;", "Lcom/samsung/android/app/smartcapture/solution/solutionadapter/SolutionAdapter;", "<init>", "()V", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class DeepSkyBarcodeSolutionAdapter implements SolutionAdapter {

    /* JADX INFO: renamed from: a */
    public static final DeepSkyBarcodeSolutionAdapter f16972a = new DeepSkyBarcodeSolutionAdapter();

    private DeepSkyBarcodeSolutionAdapter() {
    }

    /* JADX INFO: renamed from: c */
    public static BarcodeType m8049c(String str) {
        Object objM20541a;
        Object next;
        try {
            String str2 = (String) AbstractC12165o.m21661P(str, new String[]{":"}, 6).get(0);
            Log.m6501a("DeepSkyBarcodeSolutionAdapter", "BarcodeFormat: " + str2);
            Iterator<E> it = BarcodeType.m7869a().iterator();
            do {
                if (!it.hasNext()) {
                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                }
                next = it.next();
            } while (!AbstractC6405j.m14274b(((BarcodeType) next).getType(), str2));
            objM20541a = (BarcodeType) next;
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Object obj = BarcodeType.UNKNOWN;
        if (objM20541a instanceof C6864m) {
            objM20541a = obj;
        }
        return (BarcodeType) objM20541a;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.SolutionAdapter
    /* JADX INFO: renamed from: b */
    public final List mo8047b(Context context, Bitmap bitmap, List collectedOnScreenEntityList, ScreenAiOption screenAiOption, ScreenAiContext screenAiContext) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(collectedOnScreenEntityList, "collectedOnScreenEntityList");
        BarcodeProviderWrapper.f16970a.getClass();
        List<Barcode> listM8048a = BarcodeProviderWrapper.m8048a(context, bitmap, 5);
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(listM8048a, 10));
        for (Barcode barcode : listM8048a) {
            Rect rect = barcode.getRect();
            List listM15681O = AbstractC7329l.m15681O(barcode.getPoly());
            String rawData = barcode.getRawData();
            String strM21664S = AbstractC12165o.m21664S(rawData, ":", rawData);
            String rawData2 = barcode.getRawData();
            f16972a.getClass();
            if (m8049c(rawData2) == BarcodeType.UNKNOWN) {
                strM21664S = null;
            }
            if (strM21664S == null) {
                strM21664S = barcode.getRawData();
            }
            String str = strM21664S;
            BarcodeType barcodeTypeM8049c = m8049c(barcode.getRawData());
            ActionUIResource uiResource = barcode.getUiResource();
            List<Action> actions = uiResource.getActions();
            ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(actions, 10));
            for (Action action : actions) {
                arrayList2.add(new BarcodeAction(new C9275a1(4, action), action.getIntent(), action.getActionId(), action.getTag(), action.getTitleId()));
            }
            arrayList.add(new BarcodeEntity(rect, listM15681O, str, barcodeTypeM8049c, new BarcodeUiResource(uiResource.getTitle(), uiResource.getBody(), uiResource.getBodyTts(), arrayList2, uiResource.getSnackBarTitle()), 98));
        }
        return arrayList;
    }
}
