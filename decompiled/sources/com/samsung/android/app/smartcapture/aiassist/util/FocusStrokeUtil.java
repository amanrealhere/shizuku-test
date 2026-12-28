package com.samsung.android.app.smartcapture.aiassist.util;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableContainer;
import android.graphics.drawable.DrawableWrapper;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.oneui.graphics.drawable.SeslStrokeDrawable;
import com.samsung.android.app.smartcapture.aiassist.util.FocusStrokeUtil;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6864m;
import mu.AbstractC7333p;
import mu.AbstractC7337t;
import mu.C7339v;
import p083d4.C3905q0;
import p200hv.C5478g;
import p200hv.C5479h;
import p522w9.AbstractC11267qe;
import p522w9.AbstractC11346v1;
import p545x9.AbstractC11726g0;
import p573y3.C12263a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/util/FocusStrokeUtil;", "", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class FocusStrokeUtil {

    /* JADX INFO: renamed from: a */
    public static final FocusStrokeUtil f12431a = new FocusStrokeUtil();

    /* JADX INFO: renamed from: b */
    public static final WeakHashMap f12432b = new WeakHashMap();

    private FocusStrokeUtil() {
    }

    /* JADX INFO: renamed from: a */
    public static void m6087a(final View view, final boolean z9) {
        AbstractC6405j.m14278f(view, "view");
        if (DeviceUtils.m6291P()) {
            WeakHashMap weakHashMap = f12432b;
            if (weakHashMap.containsKey(view)) {
                return;
            }
            weakHashMap.put(view, null);
            view.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: fi.a
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view2, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
                    FocusStrokeUtil.f12431a.getClass();
                    FocusStrokeUtil.m6091e(view, z9);
                }
            });
            if (view.isLaidOut()) {
                m6091e(view, z9);
            } else {
                C12263a.m21795a(view);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m6088b(FocusStrokeUtil focusStrokeUtil, View view) {
        focusStrokeUtil.getClass();
        m6087a(view, false);
    }

    /* JADX INFO: renamed from: c */
    public static StrokeDrawableCorners m6089c(Drawable drawable, int i11, int i12) {
        Object objM20541a;
        Object objM20541a2;
        if (drawable == null) {
            return new StrokeDrawableCorners(0.0f, 0.0f, 0.0f, 0.0f);
        }
        Object obj = null;
        if (drawable instanceof GradientDrawable) {
            GradientDrawable gradientDrawable = (GradientDrawable) drawable;
            if (gradientDrawable.getShape() == 1) {
                float fMin = Math.min(i11, i12) / 2.0f;
                return new StrokeDrawableCorners(fMin, fMin, fMin, fMin);
            }
            try {
                objM20541a = gradientDrawable.getCornerRadii();
            } catch (Throwable th2) {
                objM20541a = AbstractC11267qe.m20541a(th2);
            }
            float[] fArr = (float[]) (objM20541a instanceof C6864m ? null : objM20541a);
            if (fArr != null && fArr.length >= 8) {
                return new StrokeDrawableCorners(fArr[0], fArr[2], fArr[6], fArr[4]);
            }
            try {
                objM20541a2 = Float.valueOf(gradientDrawable.getCornerRadius());
            } catch (Throwable th3) {
                objM20541a2 = AbstractC11267qe.m20541a(th3);
            }
            Object objValueOf = Float.valueOf(0.0f);
            if (objM20541a2 instanceof C6864m) {
                objM20541a2 = objValueOf;
            }
            float fFloatValue = ((Number) objM20541a2).floatValue();
            float f11 = fFloatValue >= 0.0f ? fFloatValue : 0.0f;
            return new StrokeDrawableCorners(f11, f11, f11, f11);
        }
        if (drawable instanceof ShapeDrawable) {
            if (!(((ShapeDrawable) drawable).getShape() instanceof OvalShape)) {
                return m6090d(drawable);
            }
            float fMin2 = Math.min(i11, i12) / 2.0f;
            return new StrokeDrawableCorners(fMin2, fMin2, fMin2, fMin2);
        }
        if (!(drawable instanceof LayerDrawable)) {
            if (drawable instanceof DrawableWrapper) {
                return m6089c(((DrawableWrapper) drawable).getDrawable(), i11, i12);
            }
            return drawable instanceof DrawableContainer ? m6089c(((DrawableContainer) drawable).getCurrent(), i11, i12) : m6090d(drawable);
        }
        LayerDrawable layerDrawable = (LayerDrawable) drawable;
        C5479h c5479hM20600g = AbstractC11346v1.m20600g(0, layerDrawable.getNumberOfLayers());
        ArrayList arrayList = new ArrayList();
        C5478g it = c5479hM20600g.iterator();
        while (it.f25227c) {
            Object next = it.next();
            if (layerDrawable.getId(((Number) next).intValue()) != 16908334) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Drawable drawable2 = layerDrawable.getDrawable(((Number) it2.next()).intValue());
            f12431a.getClass();
            arrayList2.add(m6089c(drawable2, i11, i12));
        }
        for (Object obj2 : arrayList2) {
            StrokeDrawableCorners strokeDrawableCorners = (StrokeDrawableCorners) obj2;
            if (AbstractC11726g0.m21022c(strokeDrawableCorners.f12454a, strokeDrawableCorners.f12455b, strokeDrawableCorners.f12456c, strokeDrawableCorners.f12457d) > 0.0f) {
                obj = obj2;
                break;
            }
        }
        StrokeDrawableCorners strokeDrawableCorners2 = (StrokeDrawableCorners) obj;
        return strokeDrawableCorners2 == null ? m6090d(drawable) : strokeDrawableCorners2;
    }

    /* JADX INFO: renamed from: d */
    public static StrokeDrawableCorners m6090d(Drawable drawable) {
        float fMax = Math.max(0.0f, SeslStrokeDrawable.m820a(drawable, 0));
        float f11 = fMax >= 0.0f ? fMax : 0.0f;
        return new StrokeDrawableCorners(f11, f11, f11, f11);
    }

    /* JADX INFO: renamed from: e */
    public static void m6091e(View view, boolean z9) {
        View view2;
        StrokeDrawableCorners strokeDrawableCorners;
        Rect rect;
        List listM15779i;
        Object next;
        List listM15779i2;
        SeslStrokeDrawable seslStrokeDrawableM21798d;
        if (view.getWidth() == 0 || view.getHeight() == 0) {
            return;
        }
        if (z9) {
            int iMin = Math.min(view.getWidth(), view.getHeight());
            int width = (view.getWidth() - iMin) / 2;
            int height = (view.getHeight() - iMin) / 2;
            rect = new Rect(width, height, width + iMin, height + iMin);
            float f11 = iMin / 2.0f;
            strokeDrawableCorners = new StrokeDrawableCorners(f11, f11, f11, f11);
        } else {
            if (view.getBackground() != null || !(view instanceof ViewGroup)) {
                view2 = view;
                break;
            }
            C3905q0 c3905q0 = new C3905q0(0, (ViewGroup) view);
            boolean zHasNext = c3905q0.hasNext();
            C7339v c7339v = C7339v.f30921a;
            if (zHasNext) {
                Object next2 = c3905q0.next();
                if (c3905q0.hasNext()) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(next2);
                    while (c3905q0.hasNext()) {
                        arrayList.add(c3905q0.next());
                    }
                    listM15779i = arrayList;
                } else {
                    listM15779i = AbstractC7333p.m15779i(next2);
                }
            } else {
                listM15779i = c7339v;
            }
            while (true) {
                if (listM15779i.isEmpty()) {
                    view2 = view;
                    break;
                }
                Iterator it = listM15779i.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    View view3 = (View) next;
                    f12431a.getClass();
                    if (view3.getBackground() != null && view3.getVisibility() == 0 && ((long) view3.getWidth()) * ((long) view3.getHeight()) * ((long) 4) >= ((long) view.getWidth()) * ((long) view.getHeight())) {
                        break;
                    }
                }
                view2 = (View) next;
                if (view2 != null) {
                    break;
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : listM15779i) {
                    if (obj instanceof ViewGroup) {
                        arrayList2.add(obj);
                    }
                }
                listM15779i = new ArrayList();
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    C3905q0 c3905q1 = new C3905q0(0, (ViewGroup) it2.next());
                    if (c3905q1.hasNext()) {
                        Object next3 = c3905q1.next();
                        if (c3905q1.hasNext()) {
                            ArrayList arrayList3 = new ArrayList();
                            arrayList3.add(next3);
                            while (c3905q1.hasNext()) {
                                arrayList3.add(c3905q1.next());
                            }
                            listM15779i2 = arrayList3;
                        } else {
                            listM15779i2 = AbstractC7333p.m15779i(next3);
                        }
                    } else {
                        listM15779i2 = c7339v;
                    }
                    AbstractC7337t.m15788r(listM15779i, listM15779i2);
                }
            }
            Rect rect2 = new Rect(0, 0, view2.getWidth(), view2.getHeight());
            if (view2 != view) {
                ((ViewGroup) view).offsetDescendantRectToMyCoords(view2, rect2);
            }
            StrokeDrawableCorners strokeDrawableCornersM6089c = m6089c(view2.getBackground(), rect2.width(), rect2.height());
            float fMin = Math.min(rect2.width(), rect2.height()) / 2.0f;
            strokeDrawableCorners = new StrokeDrawableCorners(Math.min(strokeDrawableCornersM6089c.f12454a, fMin), Math.min(strokeDrawableCornersM6089c.f12455b, fMin), Math.min(strokeDrawableCornersM6089c.f12456c, fMin), Math.min(strokeDrawableCornersM6089c.f12457d, fMin));
            rect = rect2;
        }
        int i11 = rect.left;
        int i12 = rect.top;
        int width2 = view.getWidth() - rect.right;
        int height2 = view.getHeight() - rect.bottom;
        StrokeGeometryData strokeGeometryData = new StrokeGeometryData(i11, i12, width2, height2, strokeDrawableCorners);
        WeakHashMap weakHashMap = f12432b;
        if (AbstractC6405j.m14274b(weakHashMap.get(view), strokeGeometryData)) {
            return;
        }
        weakHashMap.put(view, strokeGeometryData);
        C12263a.m21801g(view);
        float f12 = strokeDrawableCorners.f12455b;
        float f13 = strokeDrawableCorners.f12456c;
        float f14 = strokeDrawableCorners.f12457d;
        float f15 = strokeDrawableCorners.f12454a;
        C12263a.m21797c(view, AbstractC11726g0.m21022c(f15, f12, f13, f14), i11, i12, width2, height2);
        if ((f15 == f12 && f15 == f13 && f15 == f14) || (seslStrokeDrawableM21798d = C12263a.m21798d(view)) == null) {
            return;
        }
        seslStrokeDrawableM21798d.m837o(f15, f12, f13, f14);
    }
}
