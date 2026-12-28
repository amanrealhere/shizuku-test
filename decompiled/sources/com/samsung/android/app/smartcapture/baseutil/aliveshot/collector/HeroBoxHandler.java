package com.samsung.android.app.smartcapture.baseutil.aliveshot.collector;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import com.samsung.android.app.smartcapture.baseutil.aliveshot.constants.AliveShotConstants;
import com.samsung.android.app.smartcapture.baseutil.aliveshot.logHelper.AliveShotDebugLog;
import com.samsung.android.app.smartcapture.baseutil.aliveshot.utils.AliveShotImageUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.ocr.AbstractC2834b;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes.dex */
public class HeroBoxHandler {

    /* JADX INFO: renamed from: e */
    public static final Rect f12827e = new Rect(-1, -1, -1, -1);

    /* JADX INFO: renamed from: a */
    public final Bitmap f12828a;

    /* JADX INFO: renamed from: b */
    public List f12829b;

    /* JADX INFO: renamed from: c */
    public int f12830c;

    /* JADX INFO: renamed from: d */
    public int f12831d;

    public HeroBoxHandler(Bitmap bitmap, ArrayList arrayList) {
        this.f12829b = arrayList;
        this.f12828a = bitmap;
    }

    /* JADX INFO: renamed from: a */
    public final void m6184a() {
        File file = new File(AliveShotConstants.f12832a);
        if (!file.exists() && !file.mkdirs()) {
            Log.m6502b("HeroBoxHandler", "Failed to create temp folder");
        }
        List list = this.f12829b;
        AliveShotDebugLog.m6189a("HeroBoxHandler", "doInBackground: DEBUG_FLAG=true");
        Bitmap bitmap = this.f12828a;
        Bitmap bitmapCopy = bitmap.copy(bitmap.getConfig(), true);
        Canvas canvas = new Canvas(bitmapCopy);
        for (int i11 = 0; i11 < list.size(); i11++) {
            AliveShotImageUtils.m6191b(canvas, (Rect) list.get(i11), 1);
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(AbstractC0073a.m167s(new StringBuilder(), AliveShotConstants.f12832a, "engine_result.png")));
            try {
                bitmapCopy.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                AliveShotDebugLog.m6189a("HeroBoxHandler", "doInBackground: File Saved, Closed");
                fileOutputStream.close();
            } catch (Throwable th2) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (IOException e2) {
            AliveShotDebugLog.m6189a("HeroBoxHandler", "IOException " + e2.getMessage());
        }
        List list2 = this.f12829b;
        AliveShotDebugLog.m6189a("HeroBoxHandler", "doInBackground: DEBUG_FLAG=true");
        Bitmap bitmapCopy2 = bitmap.copy(bitmap.getConfig(), true);
        Canvas canvas2 = new Canvas(bitmapCopy2);
        for (int i12 = 0; i12 < list2.size(); i12++) {
            AliveShotImageUtils.m6191b(canvas2, (Rect) list2.get(i12), 11);
        }
        try {
            FileOutputStream fileOutputStream2 = new FileOutputStream(new File(AliveShotConstants.f12834c));
            try {
                bitmapCopy2.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream2);
                AliveShotDebugLog.m6189a("HeroBoxHandler", "doInBackground: File Saved, Closed");
                fileOutputStream2.close();
            } catch (Throwable th4) {
                try {
                    fileOutputStream2.close();
                } catch (Throwable th5) {
                    th4.addSuppressed(th5);
                }
                throw th4;
            }
        } catch (IOException e11) {
            AliveShotDebugLog.m6189a("HeroBoxHandler", "IOException " + e11.getMessage());
        }
    }

    /* JADX INFO: renamed from: b */
    public final Rect m6185b() {
        int i11;
        Rect rect;
        Bitmap bitmap = this.f12828a;
        this.f12830c = bitmap.getHeight();
        this.f12831d = bitmap.getWidth();
        List list = this.f12829b;
        ArrayList<Rect> arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            i11 = 0;
            if (!it.hasNext()) {
                break;
            }
            Rect rect2 = (Rect) it.next();
            int i12 = rect2.bottom;
            int i13 = this.f12830c;
            if (i12 >= i13) {
                rect2.bottom = i13 - 1;
            }
            int i14 = rect2.right;
            int i15 = this.f12831d;
            if (i14 >= i15) {
                rect2.right = i15 - 1;
            }
            if (rect2.left < 0) {
                rect2.left = 0;
            }
            if (rect2.top < 0) {
                rect2.top = 0;
            }
            arrayList.add(rect2);
        }
        this.f12829b = arrayList;
        int i16 = this.f12831d;
        int i17 = this.f12830c;
        int iWidth = 0;
        for (Rect rect3 : arrayList) {
            if (rect3.height() * rect3.width() > iWidth) {
                iWidth = rect3.width() * rect3.height();
            }
        }
        double d11 = iWidth;
        double d12 = 0.08d * ((double) i16) * ((double) i17);
        Rect rect4 = f12827e;
        if (d11 < d12) {
            StringBuilder sbM8502s = AbstractC2834b.m8502s("AliveShot, largestArea block : ", " screenWidth : ", " screenHeight : ", iWidth, i16);
            sbM8502s.append(i17);
            sbM8502s.append(" areaRatioThreshLargestBlock : 0.08");
            Log.m6504d("HeroBoxHandler", sbM8502s.toString());
            rect = rect4;
        } else {
            ArrayList arrayList2 = new ArrayList();
            for (Rect rect5 : arrayList) {
                if (rect5.height() * rect5.width() == iWidth) {
                    arrayList2.add(rect5);
                }
            }
            if (arrayList2.size() == 1) {
                rect = (Rect) arrayList2.get(0);
            } else {
                Rect rect6 = (Rect) arrayList2.get(0);
                float f11 = i17 / 2.0f;
                float fAbs = Math.abs(((rect6.top + rect6.bottom) / 2.0f) - f11);
                for (int i18 = 1; i18 < arrayList2.size(); i18++) {
                    Rect rect7 = (Rect) arrayList2.get(i18);
                    float fAbs2 = Math.abs(((rect7.top + rect7.bottom) / 2.0f) - f11);
                    if (fAbs2 < fAbs) {
                        i11 = i18;
                        fAbs = fAbs2;
                    }
                }
                rect = (Rect) arrayList2.get(i11);
            }
        }
        if (rect4.equals(rect)) {
            return null;
        }
        return rect;
    }
}
