package il;

import ai.C0261d;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.screenshot.textextraction.ScreenAiDelegate;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContextBuilder;
import com.samsung.android.app.smartcapture.solution.model.Classification;
import com.samsung.android.app.smartcapture.solution.model.Event;
import com.samsung.android.app.smartcapture.solution.model.Reservation;
import com.samsung.android.app.smartcapture.solution.model.TextEntity;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.extractor.EventExtractor;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.extractor.JsonLineBuffer;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.extractor.ReservationExtractor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import mu.AbstractC7337t;

/* JADX INFO: renamed from: il.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5684a implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f25828a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f25829b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f25830c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f25831d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f25832e;

    public /* synthetic */ C5684a(Object obj, Object obj2, Object obj3, Object obj4, int i11) {
        this.f25828a = i11;
        this.f25829b = obj;
        this.f25830c = obj2;
        this.f25832e = obj3;
        this.f25831d = obj4;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        int i11 = this.f25828a;
        Unit unit = Unit.f28134a;
        Object obj2 = this.f25831d;
        Object obj3 = this.f25832e;
        Object obj4 = this.f25830c;
        Object obj5 = this.f25829b;
        switch (i11) {
            case 0:
                ArrayList arrayList = (ArrayList) obj5;
                EventExtractor eventExtractor = (EventExtractor) obj3;
                C0261d c0261d = (C0261d) obj2;
                String chunk = (String) obj;
                AbstractC6405j.m14278f(chunk, "chunk");
                ArrayList arrayListM8227a = ((JsonLineBuffer) obj4).m8227a(chunk);
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayListM8227a.iterator();
                while (it.hasNext()) {
                    Event eventM8225b = eventExtractor.m8225b((String) it.next());
                    if (eventM8225b != null) {
                        arrayList2.add(eventM8225b);
                    }
                }
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    c0261d.invoke(AbstractC7333p.m15779i((Event) it2.next()));
                }
                AbstractC7337t.m15788r(arrayList, arrayList2);
                break;
            case 1:
                ArrayList arrayList3 = (ArrayList) obj5;
                ReservationExtractor reservationExtractor = (ReservationExtractor) obj3;
                C0261d c0261d2 = (C0261d) obj2;
                String chunk2 = (String) obj;
                AbstractC6405j.m14278f(chunk2, "chunk");
                ArrayList arrayListM8227a2 = ((JsonLineBuffer) obj4).m8227a(chunk2);
                ArrayList arrayList4 = new ArrayList();
                Iterator it3 = arrayListM8227a2.iterator();
                while (it3.hasNext()) {
                    Reservation reservationM8228b = reservationExtractor.m8228b((String) it3.next());
                    if (reservationM8228b != null) {
                        arrayList4.add(reservationM8228b);
                    }
                }
                Iterator it4 = arrayList4.iterator();
                while (it4.hasNext()) {
                    c0261d2.invoke(AbstractC7333p.m15779i((Reservation) it4.next()));
                }
                AbstractC7337t.m15788r(arrayList3, arrayList4);
                break;
            default:
                Bitmap bitmap = (Bitmap) obj5;
                Uri uri = (Uri) obj4;
                OcrData ocrData = (OcrData) obj3;
                ScreenAiDelegate screenAiDelegate = (ScreenAiDelegate) obj2;
                ScreenAiContextBuilder screenAiContext = (ScreenAiContextBuilder) obj;
                int i12 = ScreenAiDelegate.f15107h;
                AbstractC6405j.m14278f(screenAiContext, "$this$screenAiContext");
                boolean z9 = screenAiDelegate.f15110c;
                Context context = screenAiDelegate.f15108a;
                Rect rectM6348x = (!z9 || DeviceUtils.m6299X(context)) ? DeviceUtils.m6348x(context) : DeviceUtils.m6328n(context, bitmap.getWidth(), bitmap.getHeight(), true, false);
                Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
                rect.intersect(rectM6348x);
                screenAiContext.f16485a = rect;
                screenAiContext.f16486b = uri;
                EnumEntries enumEntriesM7871a = Classification.m7871a();
                ArrayList arrayList5 = new ArrayList();
                for (Object obj6 : enumEntriesM7871a) {
                    if (((Boolean) ((Classification) obj6).getSupportScreenshot().invoke()).booleanValue()) {
                        arrayList5.add(obj6);
                    }
                }
                screenAiContext.m7840b(arrayList5);
                if (ocrData != null) {
                    List<OcrData.BlockInfo> blockList = ocrData.getBlockList();
                    ArrayList arrayList6 = new ArrayList(AbstractC7333p.m15774d(blockList, 10));
                    Iterator<T> it5 = blockList.iterator();
                    while (it5.hasNext()) {
                        arrayList6.add(new TextEntity(ocrData, (OcrData.BlockInfo) it5.next()));
                    }
                    screenAiContext.f16487c = arrayList6;
                }
                break;
        }
        return unit;
    }
}
