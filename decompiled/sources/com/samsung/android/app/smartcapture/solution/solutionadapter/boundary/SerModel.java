package com.samsung.android.app.smartcapture.solution.solutionadapter.boundary;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.Log;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContext;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.solutionadapter.SolutionAdapter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import p014aj.C0265c;
import vn.C10764b;

/* JADX INFO: loaded from: classes.dex */
public abstract class SerModel implements SolutionAdapter {

    public static class PostProcess {
        /* JADX INFO: renamed from: a */
        public static void m8061a(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
            boolean z9;
            ArrayList arrayList4 = new ArrayList();
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                Rect rect = (Rect) it.next();
                Iterator it2 = arrayList.iterator();
                do {
                    if (!it2.hasNext()) {
                        arrayList4.add(new Rect(rect));
                        break;
                    }
                } while (!m8067g(rect, (Rect) it2.next()));
            }
            Iterator it3 = arrayList3.iterator();
            while (it3.hasNext()) {
                Rect rect2 = (Rect) it3.next();
                Iterator it4 = arrayList.iterator();
                do {
                    if (!it4.hasNext()) {
                        arrayList4.add(new Rect(rect2));
                        break;
                    }
                } while (!m8067g(rect2, (Rect) it4.next()));
            }
            while (!arrayList4.isEmpty()) {
                Rect rect3 = new Rect((Rect) arrayList4.remove(0));
                do {
                    Iterator it5 = arrayList4.iterator();
                    z9 = false;
                    while (it5.hasNext()) {
                        Rect rect4 = (Rect) it5.next();
                        if (!Rect.intersects(rect3, rect4)) {
                            int iMax = Math.max(0, Math.min(rect3.right, rect4.right) - Math.max(rect3.left, rect4.left));
                            int iMax2 = Math.max(0, Math.min(rect3.bottom, rect4.bottom) - Math.max(rect3.top, rect4.top));
                            int iMin = Math.min(rect3.width(), rect4.width());
                            int iMin2 = Math.min(rect3.height(), rect4.height());
                            float f11 = iMin > 0 ? iMax / iMin : 0.0f;
                            float f12 = iMin2 > 0 ? iMax2 / iMin2 : 0.0f;
                            int i11 = rect3.right;
                            int i12 = rect4.left;
                            int i13 = (i11 >= i12 && (i11 = rect4.right) >= (i12 = rect3.left)) ? 0 : i12 - i11;
                            int i14 = rect3.bottom;
                            int i15 = rect4.top;
                            boolean z11 = f11 >= 0.5f && ((i14 >= i15 && (i14 = rect4.bottom) >= (i15 = rect3.top)) ? 0 : i15 - i14) <= 40;
                            boolean z12 = f12 >= 0.5f && i13 <= 40;
                            if (z11 || z12) {
                            }
                        }
                        rect3.union(rect4);
                        it5.remove();
                        z9 = true;
                    }
                } while (z9);
                arrayList.add(rect3);
                Log.i("TablePostProcess", "Added missing table: " + rect3.toShortString());
            }
        }

        /* JADX INFO: renamed from: b */
        public static void m8062b(ArrayList arrayList, ArrayList arrayList2) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                Rect rect = (Rect) it.next();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Rect rect2 = (Rect) it2.next();
                    if (m8067g(rect, rect2)) {
                        if (Math.abs(rect.left - rect2.left) <= 40) {
                            rect.left = rect2.left;
                        }
                        if (Math.abs(rect.right - rect2.right) <= 40) {
                            rect.right = rect2.right;
                        }
                        if (Math.abs(rect.top - rect2.top) <= 40) {
                            rect.top = rect2.top;
                        }
                        if (Math.abs(rect.bottom - rect2.bottom) > 40) {
                            break;
                        }
                        rect.bottom = rect2.bottom;
                        break;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: c */
        public static void m8063c(ArrayList arrayList, ArrayList arrayList2) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                Rect rect = (Rect) it.next();
                Iterator it2 = arrayList.iterator();
                do {
                    if (!it2.hasNext()) {
                        it.remove();
                        break;
                    }
                } while (!m8067g(rect, (Rect) it2.next()));
            }
        }

        /* JADX INFO: renamed from: d */
        public static void m8064d(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
            try {
                m8061a(arrayList, arrayList2, arrayList3);
                m8068h(arrayList);
                m8063c(arrayList, arrayList2);
                m8063c(arrayList, arrayList3);
                m8062b(arrayList, arrayList2);
                m8065e(arrayList, arrayList3);
            } catch (Exception e2) {
                Log.e("SerModel", e2.toString());
            }
        }

        /* JADX INFO: renamed from: e */
        public static void m8065e(ArrayList arrayList, ArrayList arrayList2) {
            ArrayList arrayList3 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Rect rect = (Rect) it.next();
                ArrayList arrayList4 = new ArrayList();
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    Rect rect2 = (Rect) it2.next();
                    if (m8067g(rect2, rect)) {
                        arrayList4.add(rect2);
                    }
                }
                Collections.sort(arrayList4, new Comparator<Rect>() { // from class: com.samsung.android.app.smartcapture.solution.solutionadapter.boundary.SerModel.PostProcess.2
                    @Override // java.util.Comparator
                    public final int compare(Rect rect3, Rect rect4) {
                        return Integer.compare(rect3.left, rect4.left);
                    }
                });
                if (arrayList4.size() < 2) {
                    if (arrayList4.isEmpty()) {
                        arrayList3.add(new Rect(rect.left, rect.top, rect.right, rect.bottom));
                    } else {
                        Rect rect3 = (Rect) arrayList4.get(0);
                        arrayList3.add(rect3.centerX() < rect.centerX() ? new Rect(rect3.right, rect3.top, rect.right, rect3.bottom) : new Rect(rect.left, rect3.top, rect3.left, rect3.bottom));
                    }
                }
            }
            arrayList2.addAll(arrayList3);
        }

        /* JADX INFO: renamed from: f */
        public static long m8066f(Rect rect) {
            return ((long) Math.max(0, rect.width())) * ((long) Math.max(0, rect.height()));
        }

        /* JADX INFO: renamed from: g */
        public static boolean m8067g(Rect rect, Rect rect2) {
            Rect rect3 = new Rect(rect2.left - 5, rect2.top - 5, rect2.right + 5, rect2.bottom + 5);
            float fMax = Math.max(0, Math.min(rect.right, rect3.right) - Math.max(rect.left, rect3.left)) * Math.max(0, Math.min(rect.bottom, rect3.bottom) - Math.max(rect.top, rect3.top));
            float fHeight = rect.height() * rect.width();
            float fHeight2 = rect3.height() * rect3.width();
            return ((fHeight + fHeight2) - fMax != 0.0f ? (fMax / fHeight2) * 100.0f : 0.0f) >= 0.4f;
        }

        /* JADX INFO: renamed from: h */
        public static void m8068h(final ArrayList arrayList) {
            if (arrayList.size() < 2) {
                return;
            }
            ArrayList<Integer> arrayList2 = new ArrayList();
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                arrayList2.add(Integer.valueOf(i11));
            }
            Collections.sort(arrayList2, new Comparator<Integer>() { // from class: com.samsung.android.app.smartcapture.solution.solutionadapter.boundary.SerModel.PostProcess.1
                @Override // java.util.Comparator
                public final int compare(Integer num, Integer num2) {
                    Integer num3 = num;
                    Integer num4 = num2;
                    int iIntValue = num3.intValue();
                    ArrayList arrayList3 = arrayList;
                    Rect rect = (Rect) arrayList3.get(iIntValue);
                    int iCompare = Long.compare(PostProcess.m8066f((Rect) arrayList3.get(num4.intValue())), PostProcess.m8066f(rect));
                    return iCompare != 0 ? iCompare : Integer.compare(num3.intValue(), num4.intValue());
                }
            });
            ArrayList arrayList3 = new ArrayList();
            boolean[] zArr = new boolean[arrayList.size()];
            for (Integer num : arrayList2) {
                Rect rect = (Rect) arrayList.get(num.intValue());
                Iterator it = arrayList3.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        arrayList3.add(num);
                        break;
                    }
                    Rect rect2 = (Rect) arrayList.get(((Integer) it.next()).intValue());
                    if (Rect.intersects(rect, rect2)) {
                        long jMax = ((long) Math.max(0, Math.min(rect.right, rect2.right) - Math.max(rect.left, rect2.left))) * ((long) Math.max(0, Math.min(rect.bottom, rect2.bottom) - Math.max(rect.top, rect2.top)));
                        long jMin = Math.min(m8066f(rect), m8066f(rect2));
                        if (jMin > 0) {
                            float f11 = jMax / jMin;
                            Log.d("TablePostProcess", "Table intersection ratio: " + f11 + " table1=" + rect.toShortString() + " table2=" + rect2.toShortString());
                            if (f11 >= 0.6f) {
                                zArr[num.intValue()] = true;
                                Log.i("TablePostProcess", "Removing smaller intersecting table: " + rect.toShortString() + " because it sufficiently overlaps bigger table: " + rect2.toShortString());
                                break;
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (zArr[size]) {
                    arrayList.remove(size);
                }
            }
        }
    }

    public static class Result {

        /* JADX INFO: renamed from: a */
        public final ArrayList f16983a;

        /* JADX INFO: renamed from: b */
        public final ArrayList f16984b;

        /* JADX INFO: renamed from: c */
        public final ArrayList f16985c;

        /* JADX INFO: renamed from: d */
        public final ArrayList f16986d;

        /* JADX INFO: renamed from: e */
        public final ArrayList f16987e;

        public Result(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, ArrayList arrayList5) {
            this.f16983a = arrayList;
            this.f16984b = arrayList2;
            this.f16985c = arrayList3;
            this.f16986d = arrayList4;
            this.f16987e = arrayList5;
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m8058c(Bitmap bitmap, ArrayList arrayList) {
        Bitmap bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, true);
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.STROKE);
        Canvas canvas = new Canvas(bitmapCopy);
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            if (i11 == 0) {
                paint.setColor(-65536);
                paint.setStrokeWidth(5.0f);
            } else if (i11 == 1) {
                paint.setColor(-16776961);
            } else if (i11 == 2) {
                paint.setColor(-16711936);
            } else if (i11 == 3) {
                paint.setColor(-65281);
            } else if (i11 == 4) {
                paint.setColor(-256);
            } else if (i11 == 5) {
                paint.setColor(-7829368);
            } else {
                paint.setColor(-16711681);
            }
            List list = (List) arrayList.get(i11);
            for (int i12 = 0; i12 < list.size(); i12++) {
                canvas.drawRect((Rect) list.get(i12), paint);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static Rect m8059e(float[] fArr, Bitmap bitmap) {
        Rect rect = new Rect((int) Math.floor(fArr[0] * bitmap.getWidth()), (int) Math.floor(fArr[1] * bitmap.getHeight()), (int) Math.ceil(fArr[2] * bitmap.getWidth()), (int) Math.ceil(fArr[3] * bitmap.getHeight()));
        rect.left = Math.max(0, rect.left);
        rect.top = Math.max(0, rect.top);
        rect.right = Math.min(rect.right - 1, bitmap.getWidth());
        rect.bottom = Math.min(rect.bottom - 1, bitmap.getHeight());
        return rect;
    }

    /* JADX INFO: renamed from: h */
    public static float[] m8060h(Bitmap bitmap, Rect rect) {
        return new float[]{rect.left / bitmap.getWidth(), rect.top / bitmap.getHeight(), rect.right / bitmap.getWidth(), rect.bottom / bitmap.getHeight()};
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.SolutionAdapter
    /* JADX INFO: renamed from: a */
    public final void mo8046a(Context context) {
        mo8055d();
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.SolutionAdapter
    /* JADX INFO: renamed from: b */
    public final List mo8047b(Context context, Bitmap bitmap, List list, ScreenAiOption screenAiOption, ScreenAiContext screenAiContext) {
        Result resultMo8056f = mo8056f(bitmap);
        return (List) Stream.concat(Stream.concat(Stream.concat(Stream.concat(resultMo8056f.f16983a.stream().map(new C10764b(1)), resultMo8056f.f16984b.stream().map(new C10764b(2))), resultMo8056f.f16985c.stream().map(new C10764b(3))), resultMo8056f.f16986d.stream().map(new C10764b(4))), resultMo8056f.f16987e.stream().map(new C10764b(5))).filter(new C0265c(16)).collect(Collectors.toList());
    }

    /* JADX INFO: renamed from: d */
    public abstract void mo8055d();

    /* JADX INFO: renamed from: f */
    public abstract Result mo8056f(Bitmap bitmap);

    /* JADX INFO: renamed from: g */
    public abstract void mo8057g(Context context);

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.SolutionAdapter
    public final void initialize(Context context) {
        mo8057g(context);
    }
}
