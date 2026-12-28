package com.samsung.android.app.smartcapture.screenshot;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.CornerPathEffect;
import android.graphics.Insets;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.WindowInsets;
import android.widget.ImageView;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.image.ImageUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import mu.AbstractC7333p;
import p083d4.C3905q0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u001c\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/screenshot/SplitAnimationLayout;", "Lcom/samsung/android/app/smartcapture/screenshot/MultiWindowAnimationLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "getFullThumbnailWidth", "()I", "", "getLeftValues", "()Ljava/util/List;", "Landroid/view/View$OnClickListener;", "listener", "", "setOnCueClickListener", "(Landroid/view/View$OnClickListener;)V", "Landroid/view/View$OnLongClickListener;", "setOnCueLongClickListener", "(Landroid/view/View$OnLongClickListener;)V", "Lcom/samsung/android/app/smartcapture/baseutil/log/Logger;", "M", "Lcom/samsung/android/app/smartcapture/baseutil/log/Logger;", "getLog", "()Lcom/samsung/android/app/smartcapture/baseutil/log/Logger;", "log", "screenshot_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class SplitAnimationLayout extends MultiWindowAnimationLayout {

    /* JADX INFO: renamed from: k2 */
    public static final /* synthetic */ int f14832k2 = 0;

    /* JADX INFO: renamed from: M */
    public final LoggerBase f14833M;

    /* JADX INFO: renamed from: Q */
    public final int f14834Q;

    /* JADX INFO: renamed from: V1 */
    public final int f14835V1;

    /* JADX INFO: renamed from: h2 */
    public final boolean f14836h2;

    /* JADX INFO: renamed from: i2 */
    public final ArrayList f14837i2;

    /* JADX INFO: renamed from: j2 */
    public final ArrayList f14838j2;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SplitAnimationLayout(Context context) {
        this(context, null, 0, 6, null);
        AbstractC6405j.m14278f(context, "context");
    }

    private final int getFullThumbnailWidth() {
        boolean zM6298W = DeviceUtils.m6298W(getContext());
        boolean z9 = this.f14836h2;
        if (!zM6298W) {
            return z9 ? getContext().getResources().getDimensionPixelSize(R.dimen.split_thumbnail_bartype_landscape_width) : getContext().getResources().getDimensionPixelSize(R.dimen.split_thumbnail_bartype_portrait_width);
        }
        if (getMMultiWindowRectList().size() == 3) {
            int i11 = getMMultiWindowRectList().get(0).left;
            int i12 = getMMultiWindowRectList().get(0).right;
            List<Rect> mMultiWindowRectList = getMMultiWindowRectList();
            if (mMultiWindowRectList == null || !mMultiWindowRectList.isEmpty()) {
                for (Rect rect : mMultiWindowRectList) {
                    if (rect.left != i11 || rect.right != i12) {
                    }
                }
            }
            return getContext().getResources().getDimensionPixelSize(R.dimen.split_thumbnail_big_size_foldable_width_in_three_split_window_vertical);
        }
        return z9 ? getContext().getResources().getDimensionPixelSize(R.dimen.split_thumbnail_big_size_foldable_landscape_width) : getContext().getResources().getDimensionPixelSize(R.dimen.split_thumbnail_big_size_foldable_portrait_width);
    }

    private final List<Integer> getLeftValues() {
        int iWidth = 0;
        Insets insetsM6284I = DeviceUtils.m6284I(getContext(), WindowInsets.Type.displayCutout() | WindowInsets.Type.navigationBars(), false);
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.two_split_thumbnail_gap);
        ArrayList arrayList = this.f14758f;
        int size = arrayList.size();
        int i11 = (insetsM6284I.left + insetsM6284I.right) / 2;
        Object parent = getParent();
        AbstractC6405j.m14276d(parent, "null cannot be cast to non-null type android.view.View");
        int paddingLeft = ((View) parent).getPaddingLeft() + i11;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            iWidth += ((Rect) it.next()).width();
        }
        int iWidth2 = ((getMScreenSize().width() / 2) - ((((size - 1) * dimensionPixelSize) + iWidth) / 2)) - paddingLeft;
        if (!this.isThumbnailLocationLeft) {
            int fullThumbnailWidth = (dimensionPixelSize * 3) + getFullThumbnailWidth();
            if (iWidth2 < fullThumbnailWidth) {
                iWidth2 = fullThumbnailWidth;
            }
        }
        ArrayList arrayListM15782l = AbstractC7333p.m15782l(Integer.valueOf(iWidth2));
        for (int i12 = 1; i12 < size; i12++) {
            iWidth2 += ((Rect) arrayList.get(i12 - 1)).width() + dimensionPixelSize;
            arrayListM15782l.add(Integer.valueOf(iWidth2));
        }
        return arrayListM15782l;
    }

    @Override // com.samsung.android.app.smartcapture.screenshot.MultiWindowAnimationLayout
    /* JADX INFO: renamed from: b */
    public final Bitmap mo7271b(View view) {
        Rect rectMo7272c = mo7272c(view);
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(getOriginalScreenshotFilePath());
        if (bitmapDecodeFile == null) {
            bitmapDecodeFile = getMScreenshotBitmap();
        }
        return ImageUtils.m6470g(bitmapDecodeFile, rectMo7272c, new Rect(0, 0, rectMo7272c.width(), rectMo7272c.height()));
    }

    @Override // com.samsung.android.app.smartcapture.screenshot.MultiWindowAnimationLayout
    /* JADX INFO: renamed from: c */
    public final Rect mo7272c(View view) {
        AbstractC6405j.m14278f(view, "view");
        List<Rect> mMultiWindowRectList = getMMultiWindowRectList();
        Object tag = view.getTag();
        AbstractC6405j.m14276d(tag, "null cannot be cast to non-null type kotlin.Pair<*, *>");
        Object obj = ((Pair) tag).f28131a;
        AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type kotlin.Int");
        return mMultiWindowRectList.get(((Integer) obj).intValue());
    }

    @Override // com.samsung.android.app.smartcapture.screenshot.MultiWindowAnimationLayout
    /* JADX INFO: renamed from: d */
    public final void mo7273d(Bitmap bitmap, List multiWindowRectList) {
        Rect rectM6336r;
        ArrayList arrayList;
        AbstractC6405j.m14278f(multiWindowRectList, "multiWindowRectList");
        int i11 = 0;
        if (DeviceUtils.m6299X(getContext())) {
            Context context = getContext();
            Rect rectM6336r2 = DeviceUtils.m6336r(context);
            rectM6336r = DeviceUtils.m6328n(context, rectM6336r2.width(), rectM6336r2.height(), true, false);
        } else {
            rectM6336r = DeviceUtils.m6336r(getContext());
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int iWidth = rectM6336r.width();
        int iHeight = rectM6336r.height();
        StringBuilder sbM8502s = AbstractC2834b.m8502s("maybeUpscaleScreenshotBitmap (", ArcCommonLog.TAG_COMMA, ") (", width, height);
        sbM8502s.append(iWidth);
        sbM8502s.append(ArcCommonLog.TAG_COMMA);
        sbM8502s.append(iHeight);
        sbM8502s.append(")");
        LoggerBase loggerBase = this.f14833M;
        loggerBase.mo6511c(sbM8502s.toString(), new Object[0]);
        super.mo7273d((width < iWidth || height < iHeight) ? Bitmap.createScaledBitmap(bitmap, iWidth, iHeight, false) : bitmap, multiWindowRectList);
        getScrollCaptureToolbarWidth();
        getMScreenSize().width();
        getScrollCaptureToolbarHeight();
        getMScreenSize().height();
        int size = getMMultiWindowRectList().size();
        int i12 = 0;
        while (true) {
            arrayList = this.f14758f;
            if (i12 >= size) {
                break;
            }
            int iWidth2 = (getMMultiWindowRectList().get(i12).width() * getFullThumbnailWidth()) / getMScreenSize().width();
            int iHeight2 = (getMMultiWindowRectList().get(i12).height() * iWidth2) / getMMultiWindowRectList().get(i12).width();
            int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.split_thumbnail_min_height);
            if (iHeight2 < dimensionPixelSize) {
                iHeight2 = dimensionPixelSize;
            }
            Rect rect = new Rect(0, 0, iWidth2, iHeight2);
            loggerBase.mo6511c("scaled rect[" + i12 + ", partial] size = " + rect, new Object[0]);
            arrayList.add(rect);
            i12++;
        }
        setMGroupRect(MultiWindowAnimationLayout.m7325a(arrayList));
        List<Integer> leftValues = getLeftValues();
        int size2 = arrayList.size();
        int i13 = 0;
        while (i13 < size2) {
            Rect rect2 = (Rect) arrayList.get(i13);
            Bitmap bitmapM6469f = ImageUtils.m6469f(ImageUtils.m6470g(getMScreenshotBitmap(), getMMultiWindowRectList().get(i13), rect2), rect2.width(), rect2.height(), 0.0f, 0, getContext().getResources().getDimensionPixelSize(R.dimen.screen_capture_thumbnail_radius));
            Rect rect3 = new Rect();
            rect3.left = leftValues.get(i13).intValue();
            int iHeight3 = getMGroupRect().height() * 2;
            int i14 = this.f14835V1;
            rect3.bottom = iHeight3 - i14;
            rect3.top = ((getMGroupRect().height() * 2) - rect2.height()) - i14;
            rect3.right = rect2.width() + leftValues.get(i13).intValue();
            this.f14837i2.add(rect3);
            ImageView imageView = new ImageView(getContext());
            imageView.setImageBitmap(bitmapM6469f);
            imageView.setTag(new Pair(Integer.valueOf(i13), "Image"));
            imageView.setVisibility(8);
            addView(imageView);
            Rect rect4 = new Rect();
            int i15 = rect3.left;
            int i16 = this.f14834Q;
            rect4.left = i15 - i16;
            rect4.top = rect3.top - i16;
            rect4.right = rect3.right + i16;
            rect4.bottom = rect3.bottom + i16;
            this.f14838j2.add(rect4);
            Context context2 = getContext();
            AbstractC6405j.m14277e(context2, "getContext(...)");
            ThumbnailBorder thumbnailBorder = new ThumbnailBorder(context2, null, i11);
            thumbnailBorder.f14841a = 4.0f;
            thumbnailBorder.f14842b = new Path();
            thumbnailBorder.f14843c = new int[]{context2.getColor(R.color.thumbnail_border_color_a), context2.getColor(R.color.thumbnail_border_color_b), context2.getColor(R.color.thumbnail_border_color_c)};
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            paint.setStrokeWidth(4.0f);
            paint.setStyle(Paint.Style.STROKE);
            paint.setPathEffect(new CornerPathEffect(context2.getResources().getDimension(R.dimen.screen_capture_thumbnail_background_radius)));
            thumbnailBorder.f14844d = paint;
            thumbnailBorder.setTag(new Pair(Integer.valueOf(i13), "Border"));
            thumbnailBorder.setVisibility(8);
            addView(thumbnailBorder);
            rect2.width();
            loggerBase.mo6511c(rect2 + " " + rect3, new Object[0]);
            i13++;
            i11 = 0;
        }
        requestLayout();
    }

    public final Logger getLog() {
        return this.f14833M;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z9, int i11, int i12, int i13, int i14) {
        Rect rect;
        int i15 = 0;
        while (true) {
            if (!(i15 < getChildCount())) {
                return;
            }
            int i16 = i15 + 1;
            View childAt = getChildAt(i15);
            if (childAt == null) {
                throw new IndexOutOfBoundsException();
            }
            Object tag = childAt.getTag();
            AbstractC6405j.m14276d(tag, "null cannot be cast to non-null type kotlin.Pair<*, *>");
            Pair pair = (Pair) tag;
            Object obj = pair.f28131a;
            if (AbstractC6405j.m14274b(pair.f28132b, "Image")) {
                AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type kotlin.Int");
                rect = (Rect) this.f14837i2.get(((Integer) obj).intValue());
            } else {
                AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type kotlin.Int");
                rect = (Rect) this.f14838j2.get(((Integer) obj).intValue());
            }
            if (DeviceUtils.m6311e0(getContext())) {
                childAt.layout(getMeasuredWidth() - rect.right, rect.top, getMeasuredWidth() - rect.left, rect.bottom);
            } else {
                childAt.layout(rect.left, rect.top, rect.right, rect.bottom);
            }
            i15 = i16;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i11, int i12) {
        Rect rect;
        int i13 = 0;
        int i14 = 0;
        while (i14 < getChildCount()) {
            int i15 = i14 + 1;
            View childAt = getChildAt(i14);
            if (childAt == null) {
                throw new IndexOutOfBoundsException();
            }
            Object tag = childAt.getTag();
            AbstractC6405j.m14276d(tag, "null cannot be cast to non-null type kotlin.Pair<*, *>");
            Pair pair = (Pair) tag;
            if (AbstractC6405j.m14274b(pair.f28132b, "Image")) {
                Object obj = pair.f28131a;
                AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type kotlin.Int");
                rect = (Rect) this.f14837i2.get(((Integer) obj).intValue());
            } else {
                rect = new Rect();
            }
            int i16 = rect.right;
            if (i16 >= i13) {
                i13 = i16;
            }
            i14 = i15;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((this.f14834Q * 2) + i13, 1073741824), View.MeasureSpec.makeMeasureSpec(getMGroupRect().height() * 2, 1073741824));
    }

    @Override // com.samsung.android.app.smartcapture.screenshot.MultiWindowAnimationLayout
    public void setOnCueClickListener(View.OnClickListener listener) {
        AbstractC6405j.m14278f(listener, "listener");
        C3905q0 c3905q0 = new C3905q0(0, this);
        while (c3905q0.hasNext()) {
            View view = (View) c3905q0.next();
            Object tag = view.getTag();
            AbstractC6405j.m14276d(tag, "null cannot be cast to non-null type kotlin.Pair<*, *>");
            if ("Image".equals(((Pair) tag).f28132b)) {
                view.setOnClickListener(listener);
            }
        }
    }

    @Override // com.samsung.android.app.smartcapture.screenshot.MultiWindowAnimationLayout
    public void setOnCueLongClickListener(View.OnLongClickListener listener) {
        AbstractC6405j.m14278f(listener, "listener");
        C3905q0 c3905q0 = new C3905q0(0, this);
        while (c3905q0.hasNext()) {
            View view = (View) c3905q0.next();
            Object tag = view.getTag();
            AbstractC6405j.m14276d(tag, "null cannot be cast to non-null type kotlin.Pair<*, *>");
            if ("Image".equals(((Pair) tag).f28132b)) {
                view.setOnLongClickListener(listener);
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SplitAnimationLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        AbstractC6405j.m14278f(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplitAnimationLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        AbstractC6405j.m14278f(context, "context");
        Logger.f13199a.getClass();
        this.f14833M = Logger.Companion.m6513b("SplitAnimationLayout");
        this.f14834Q = 5;
        this.f14835V1 = context.getResources().getDimensionPixelSize(R.dimen.split_thumbnail_bottom_padding);
        this.f14836h2 = context.getResources().getConfiguration().orientation == 2;
        this.f14837i2 = new ArrayList();
        this.f14838j2 = new ArrayList();
    }

    public /* synthetic */ SplitAnimationLayout(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
