package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.postclassifier;

import android.content.Context;
import android.graphics.Rect;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.solution.model.TextEntity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7337t;
import mu.C7339v;
import p257k3.AbstractC6317a;
import p566xx.AbstractC12165o;
import p566xx.C12163m;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/postclassifier/MessageScreenDetector;", "", "<init>", "()V", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class MessageScreenDetector {

    /* JADX INFO: renamed from: a */
    public static final MessageScreenDetector f17514a = new MessageScreenDetector();

    /* JADX INFO: renamed from: b */
    public static final LoggerBase f17515b;

    /* JADX INFO: renamed from: c */
    public static final C12163m f17516c;

    /* JADX INFO: renamed from: d */
    public static final C12163m f17517d;

    static {
        Logger.f13199a.getClass();
        f17515b = Logger.Companion.m6513b("MessageScreenDetector");
        f17516c = new C12163m("((\\d{4}\\s*년\\s*)?\\d{1,2}\\s*월\\s*\\d{1,2}\\s*일|\\d{4}\\s*[-./]\\s*\\d{1,2}\\s*[-./]\\s*\\d{1,2}\\.?)");
        f17517d = new C12163m("\\s*((\\d{4}\\s*년\\s*)?\\d{1,2}\\s*월\\s*\\d{1,2}\\s*일|\\d{4}\\s*[-./]\\s*\\d{1,2}\\s*[-./]\\s*\\d{1,2}\\.?)(\\s*\\(?[월화수목금토일]\\)?(요일)?)?\\s*");
    }

    private MessageScreenDetector() {
    }

    /* JADX INFO: renamed from: a */
    public static boolean m8237a(Context context, List collectedOnScreenEntityList) {
        OcrData ocrData;
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(collectedOnScreenEntityList, "collectedOnScreenEntityList");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectedOnScreenEntityList) {
            if (obj instanceof TextEntity) {
                arrayList.add(obj);
            }
        }
        TextEntity textEntity = (TextEntity) AbstractC7332o.m15722J(arrayList);
        List<OcrData.BlockInfo> blockList = (textEntity == null || (ocrData = textEntity.f16755b) == null) ? null : ocrData.getBlockList();
        if (blockList == null) {
            blockList = C7339v.f30921a;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = blockList.iterator();
        while (it.hasNext()) {
            AbstractC7337t.m15788r(arrayList2, ((OcrData.BlockInfo) it.next()).getLineList());
        }
        if (!arrayList2.isEmpty()) {
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                if (AbstractC12165o.m21672s(((OcrData.LineInfo) it2.next()).toString(), "(광고)", false)) {
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj2 : arrayList2) {
                        if (f17516c.m21640a(((OcrData.LineInfo) obj2).toString())) {
                            arrayList3.add(obj2);
                        }
                    }
                    if (arrayList3.isEmpty()) {
                        break;
                    }
                    Rect rectM6348x = DeviceUtils.m6348x(context);
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj3 : arrayList3) {
                        OcrData.LineInfo lineInfo = (OcrData.LineInfo) obj3;
                        f17514a.getClass();
                        if (f17517d.m21642d(lineInfo.toString()) && Math.abs(lineInfo.getRect().centerX() - rectM6348x.centerX()) <= rectM6348x.width() * 0.1f) {
                            arrayList4.add(obj3);
                        }
                    }
                    f17515b.mo6511c(AbstractC6317a.m14163g(arrayList3.size(), arrayList4.size(), "dateLines: ", ", separatorLines: "), new Object[0]);
                    if (arrayList4.isEmpty() || arrayList4.size() != arrayList3.size()) {
                        break;
                    }
                    return true;
                }
            }
        }
        return false;
    }
}
