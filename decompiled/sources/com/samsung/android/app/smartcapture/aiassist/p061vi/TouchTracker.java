package com.samsung.android.app.smartcapture.aiassist.p061vi;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.MotionEvent;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.logging.PathData;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/vi/TouchTracker;", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class TouchTracker {

    /* JADX INFO: renamed from: a */
    public final WeakReference f12528a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f12529b = new ArrayList();

    /* JADX INFO: renamed from: c */
    public final ArrayList f12530c = new ArrayList();

    /* JADX INFO: renamed from: d */
    public final RectF f12531d = new RectF();

    public TouchTracker(Context context) {
        this.f12528a = new WeakReference(context);
    }

    /* JADX INFO: renamed from: a */
    public final void m6118a(MotionEvent event) {
        Resources resources;
        AbstractC6405j.m14278f(event, "event");
        int action = event.getAction();
        ArrayList arrayList = this.f12530c;
        ArrayList arrayList2 = this.f12529b;
        if (action == 0) {
            arrayList2.clear();
            arrayList2.add(new PointF(event.getX(), event.getY()));
            arrayList.clear();
            arrayList.add(new PathData(event.getX(), event.getY(), event.getAction(), event.getEventTime()));
            return;
        }
        if (action != 1) {
            if (action != 2) {
                return;
            }
            int historySize = event.getHistorySize();
            Integer numValueOf = Integer.valueOf(historySize);
            if (historySize <= 0) {
                numValueOf = null;
            }
            if (numValueOf == null) {
                arrayList2.add(new PointF(event.getX(), event.getY()));
                arrayList.add(new PathData(event.getX(), event.getY(), event.getAction(), event.getEventTime()));
                return;
            }
            int iIntValue = numValueOf.intValue();
            for (int i11 = 0; i11 < iIntValue; i11++) {
                float historicalX = event.getHistoricalX(i11);
                float historicalY = event.getHistoricalY(i11);
                arrayList2.add(new PointF(historicalX, historicalY));
                arrayList.add(new PathData(historicalX, historicalY, event.getAction(), event.getHistoricalEventTime(i11)));
            }
            return;
        }
        arrayList.add(new PathData(event.getX(), event.getY(), event.getAction(), event.getEventTime()));
        if (arrayList2.isEmpty()) {
            return;
        }
        ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(Float.valueOf(((PointF) it.next()).x));
        }
        ArrayList arrayList4 = new ArrayList(AbstractC7333p.m15774d(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList4.add(Float.valueOf(((PointF) it2.next()).y));
        }
        float fM15737Y = AbstractC7332o.m15737Y(arrayList3);
        float fM15733U = AbstractC7332o.m15733U(arrayList3);
        float fM15737Y2 = AbstractC7332o.m15737Y(arrayList4);
        float fM15733U2 = AbstractC7332o.m15733U(arrayList4);
        Context context = (Context) this.f12528a.get();
        float dimension = (context == null || (resources = context.getResources()) == null) ? 0.0f : resources.getDimension(R.dimen.ai_select_handler_dimen_min_size);
        if (fM15733U - fM15737Y < dimension) {
            float f11 = dimension / 2;
            fM15737Y -= f11;
            fM15733U += f11;
        }
        if (fM15733U2 - fM15737Y2 < dimension) {
            float f12 = dimension / 2;
            fM15737Y2 -= f12;
            fM15733U2 += f12;
        }
        this.f12531d.set(fM15737Y, fM15737Y2, fM15733U, fM15733U2);
        arrayList2.clear();
    }
}
