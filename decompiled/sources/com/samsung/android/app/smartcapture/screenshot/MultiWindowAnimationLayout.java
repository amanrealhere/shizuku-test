package com.samsung.android.app.smartcapture.screenshot;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\b\b&\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u000f\u001a\u00020\n8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0012\u001a\u00020\n8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u0011\u0010\u000eR\"\u0010\u001a\u001a\u00020\u00138\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R(\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010*\u001a\u00020\u001c8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010.\u001a\n +*\u0004\u0018\u00010\u001c0\u001c8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b,\u0010%\u001a\u0004\b-\u0010'R\"\u00102\u001a\u00020/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u0010=\u001a\u0002068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<¨\u0006>"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/screenshot/MultiWindowAnimationLayout;", "Landroid/view/ViewGroup;", "Landroid/view/View$OnClickListener;", "listener", "", "setOnCueClickListener", "(Landroid/view/View$OnClickListener;)V", "Landroid/view/View$OnLongClickListener;", "setOnCueLongClickListener", "(Landroid/view/View$OnLongClickListener;)V", "", "a", "I", "getScrollCaptureToolbarWidth", "()I", "scrollCaptureToolbarWidth", "b", "getScrollCaptureToolbarHeight", "scrollCaptureToolbarHeight", "Landroid/graphics/Bitmap;", "c", "Landroid/graphics/Bitmap;", "getMScreenshotBitmap", "()Landroid/graphics/Bitmap;", "setMScreenshotBitmap", "(Landroid/graphics/Bitmap;)V", "mScreenshotBitmap", "", "Landroid/graphics/Rect;", "d", "Ljava/util/List;", "getMMultiWindowRectList", "()Ljava/util/List;", "setMMultiWindowRectList", "(Ljava/util/List;)V", "mMultiWindowRectList", "e", "Landroid/graphics/Rect;", "getMGroupRect", "()Landroid/graphics/Rect;", "setMGroupRect", "(Landroid/graphics/Rect;)V", "mGroupRect", "kotlin.jvm.PlatformType", "s", "getMScreenSize", "mScreenSize", "", "H", "Z", "isThumbnailLocationLeft", "()Z", "setThumbnailLocationLeft", "(Z)V", "", "L", "Ljava/lang/String;", "getOriginalScreenshotFilePath", "()Ljava/lang/String;", "setOriginalScreenshotFilePath", "(Ljava/lang/String;)V", "originalScreenshotFilePath", "screenshot_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public abstract class MultiWindowAnimationLayout extends ViewGroup {

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public boolean isThumbnailLocationLeft;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public String originalScreenshotFilePath;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int scrollCaptureToolbarWidth;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int scrollCaptureToolbarHeight;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public Bitmap mScreenshotBitmap;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public List mMultiWindowRectList;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public Rect mGroupRect;

    /* JADX INFO: renamed from: f */
    public final ArrayList f14758f;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final Rect mScreenSize;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiWindowAnimationLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        AbstractC6405j.m14278f(context, "context");
        this.scrollCaptureToolbarWidth = context.getResources().getDimensionPixelSize(R.dimen.stand_alone_thumbnail_width);
        this.scrollCaptureToolbarHeight = context.getResources().getDimensionPixelSize(R.dimen.toolbar_height);
        this.f14758f = new ArrayList();
        this.mScreenSize = DeviceUtils.m6336r(context);
        this.originalScreenshotFilePath = "";
    }

    /* JADX INFO: renamed from: a */
    public static Rect m7325a(List windowRectList) {
        AbstractC6405j.m14278f(windowRectList, "windowRectList");
        Rect rect = new Rect();
        Iterator it = windowRectList.iterator();
        while (it.hasNext()) {
            rect.union((Rect) it.next());
        }
        return rect;
    }

    /* JADX INFO: renamed from: b */
    public abstract Bitmap mo7271b(View view);

    /* JADX INFO: renamed from: c */
    public abstract Rect mo7272c(View view);

    /* JADX INFO: renamed from: d */
    public void mo7273d(Bitmap screenshot, List multiWindowRectList) {
        AbstractC6405j.m14278f(screenshot, "screenshot");
        AbstractC6405j.m14278f(multiWindowRectList, "multiWindowRectList");
        setMScreenshotBitmap(screenshot);
        setMMultiWindowRectList(multiWindowRectList);
        setMGroupRect(m7325a(multiWindowRectList));
        if (DeviceUtils.m6300Y(getContext())) {
            int dimensionPixelSize = DeviceUtils.m6298W(getContext()) ? getResources().getDimensionPixelSize(R.dimen.split_divider_bar_width_fold) : getResources().getDimensionPixelSize(R.dimen.split_divider_bar_width);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int size = getMMultiWindowRectList().size();
            for (int i11 = 0; i11 < size; i11++) {
                if (getMGroupRect().height() != getMMultiWindowRectList().get(i11).height()) {
                    if (getMGroupRect().top == getMMultiWindowRectList().get(i11).top) {
                        arrayList.add(Integer.valueOf(i11));
                    } else {
                        arrayList2.add(Integer.valueOf(i11));
                    }
                }
            }
            if (arrayList.size() > 0 && arrayList2.size() > 0) {
                List<Rect> mMultiWindowRectList = getMMultiWindowRectList();
                Object obj = arrayList.get(0);
                AbstractC6405j.m14277e(obj, "get(...)");
                int i12 = mMultiWindowRectList.get(((Number) obj).intValue()).bottom;
                List<Rect> mMultiWindowRectList2 = getMMultiWindowRectList();
                Object obj2 = arrayList2.get(0);
                AbstractC6405j.m14277e(obj2, "get(...)");
                int i13 = i12 - mMultiWindowRectList2.get(((Number) obj2).intValue()).top;
                Iterator it = arrayList.iterator();
                AbstractC6405j.m14277e(it, "iterator(...)");
                while (it.hasNext()) {
                    Object next = it.next();
                    AbstractC6405j.m14277e(next, "next(...)");
                    getMMultiWindowRectList().get(((Number) next).intValue()).bottom -= i13 + dimensionPixelSize;
                }
                Iterator it2 = arrayList2.iterator();
                AbstractC6405j.m14277e(it2, "iterator(...)");
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    AbstractC6405j.m14277e(next2, "next(...)");
                    getMMultiWindowRectList().get(((Number) next2).intValue()).bottom += i13;
                }
            }
        }
        getMGroupRect().width();
        getMGroupRect().height();
    }

    public final Rect getMGroupRect() {
        Rect rect = this.mGroupRect;
        if (rect != null) {
            return rect;
        }
        AbstractC6405j.m14283k("mGroupRect");
        throw null;
    }

    public final List<Rect> getMMultiWindowRectList() {
        List<Rect> list = this.mMultiWindowRectList;
        if (list != null) {
            return list;
        }
        AbstractC6405j.m14283k("mMultiWindowRectList");
        throw null;
    }

    public final Rect getMScreenSize() {
        return this.mScreenSize;
    }

    public final Bitmap getMScreenshotBitmap() {
        Bitmap bitmap = this.mScreenshotBitmap;
        if (bitmap != null) {
            return bitmap;
        }
        AbstractC6405j.m14283k("mScreenshotBitmap");
        throw null;
    }

    public final String getOriginalScreenshotFilePath() {
        return this.originalScreenshotFilePath;
    }

    public final int getScrollCaptureToolbarHeight() {
        return this.scrollCaptureToolbarHeight;
    }

    public final int getScrollCaptureToolbarWidth() {
        return this.scrollCaptureToolbarWidth;
    }

    public final void setMGroupRect(Rect rect) {
        AbstractC6405j.m14278f(rect, "<set-?>");
        this.mGroupRect = rect;
    }

    public final void setMMultiWindowRectList(List<Rect> list) {
        AbstractC6405j.m14278f(list, "<set-?>");
        this.mMultiWindowRectList = list;
    }

    public final void setMScreenshotBitmap(Bitmap bitmap) {
        AbstractC6405j.m14278f(bitmap, "<set-?>");
        this.mScreenshotBitmap = bitmap;
    }

    public abstract void setOnCueClickListener(View.OnClickListener listener);

    public abstract void setOnCueLongClickListener(View.OnLongClickListener listener);

    public final void setOriginalScreenshotFilePath(String str) {
        AbstractC6405j.m14278f(str, "<set-?>");
        this.originalScreenshotFilePath = str;
    }

    public final void setThumbnailLocationLeft(boolean z9) {
        this.isThumbnailLocationLeft = z9;
    }

    public /* synthetic */ MultiWindowAnimationLayout(Context context, AttributeSet attributeSet, int i11, int i12) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, 0);
    }
}
