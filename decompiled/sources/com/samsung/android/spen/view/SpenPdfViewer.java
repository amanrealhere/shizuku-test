package com.samsung.android.spen.view;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.fragment.app.C0436e0;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.WiggleAnimationConfig;
import com.samsung.android.spen.SpenLoader;
import com.samsung.android.spen.pdf.ISpenPdfView;
import com.samsung.android.spen.pdf.SpenPdfContextMenuListener;
import com.samsung.android.spen.pdf.SpenPdfHelper;
import com.samsung.android.spen.pdf.SpenPdfResultType;
import com.samsung.android.spen.pen.view.contextmenu.SpenContextMenuListener;
import java.security.NoSuchAlgorithmException;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p008a7.C0153r;
import p545x9.AbstractC11664aa;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001AB'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u001b\u001a\u00020\rJ\u0018\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020\u001fJ\u0006\u0010!\u001a\u00020\"J\u000e\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u0007J\u001e\u0010%\u001a\u00020\"2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020'J\u0006\u0010*\u001a\u00020'J\u0016\u0010+\u001a\u00020\"2\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020'J\u000e\u0010+\u001a\u00020\"2\u0006\u0010,\u001a\u00020\u0018J\u0010\u0010-\u001a\u00020\"2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\u000e\u0010.\u001a\u00020\u00072\u0006\u0010)\u001a\u00020'J\u0006\u0010/\u001a\u00020\u0007J\u0010\u00100\u001a\u00020\"2\b\u00101\u001a\u0004\u0018\u000102J\u0010\u00103\u001a\u00020\"2\b\u00101\u001a\u0004\u0018\u000104J\u000e\u00105\u001a\u00020\u00072\u0006\u00106\u001a\u00020\u001fJ\u0006\u00107\u001a\u00020\"J\u0006\u00108\u001a\u00020\"J\u0006\u00109\u001a\u00020\u0007J\u0006\u0010:\u001a\u00020\u0007J\u0006\u0010;\u001a\u00020\"J\u0010\u0010<\u001a\u00020\"2\u0006\u0010=\u001a\u00020>H\u0002J\f\u0010?\u001a\u00020\u001d*\u00020@H\u0002R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R(\u0010\u0013\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u00188F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006B"}, m14256d2 = {"Lcom/samsung/android/spen/view/SpenPdfViewer;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "corePdfView", "Lcom/samsung/android/spen/pdf/ISpenPdfView;", "pdfHelper", "Lcom/samsung/android/spen/pdf/SpenPdfHelper;", "contentRectInView", "Landroid/graphics/RectF;", "getContentRectInView", "()Landroid/graphics/RectF;", "value", "contentMargin", "getContentMargin", "setContentMargin", "(Landroid/graphics/RectF;)V", "pan", "Landroid/graphics/PointF;", "getPan", "()Landroid/graphics/PointF;", "getPdfHelper", "attachFile", "Lcom/samsung/android/spen/view/SpenPdfViewer$ResultType;", "filePath", "", "password", "reset", "", "goToPage", "pageIndex", "setZoomScale", WiggleAnimationConfig.KEY_SCALE, "", "pointX", "pointY", "getZoomScale", "setPan", "point", "scrollToContentRect", "getPageIndexClosedByY", "getContentHeight", "setContextMenuListener", "listener", "Lcom/samsung/android/spen/pen/view/contextmenu/SpenContextMenuListener;", "setPdfActionListener", "Lcom/samsung/android/spen/view/SpenPdfActionListener;", "searchText", "text", "cancelSearch", "clearSearch", "searchFocusNext", "searchFocusPrev", ExtensionConst.VALUE_SCS_OP_CLOSE, "attachHostedView", "view", "Landroid/view/View;", "toCompat", "Lcom/samsung/android/spen/pdf/SpenPdfResultType;", "ResultType", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class SpenPdfViewer extends FrameLayout {
    private final ISpenPdfView corePdfView;
    private final SpenPdfHelper pdfHelper;

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, m14256d2 = {"Lcom/samsung/android/spen/view/SpenPdfViewer$ResultType;", "", "<init>", "(Ljava/lang/String;I)V", "RESULT_TYPE_SUCCESS", "RESULT_TYPE_ERROR_IO", "RESULT_TYPE_ERROR_PASSWORD", "RESULT_TYPE_ERROR_FORMAT", "RESULT_TYPE_ERROR_MEMORY", "RESULT_TYPE_ERROR_OUT_OF_RANGE", "RESULT_TYPE_ERROR_PROTECTED", "RESULT_TYPE_ERROR_UNSUPPORTED_NOTE_VERSION", "RESULT_TYPE_CANCEL", "RESULT_TYPE_ERROR_UNKNOWN", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public enum ResultType {
        RESULT_TYPE_SUCCESS,
        RESULT_TYPE_ERROR_IO,
        RESULT_TYPE_ERROR_PASSWORD,
        RESULT_TYPE_ERROR_FORMAT,
        RESULT_TYPE_ERROR_MEMORY,
        RESULT_TYPE_ERROR_OUT_OF_RANGE,
        RESULT_TYPE_ERROR_PROTECTED,
        RESULT_TYPE_ERROR_UNSUPPORTED_NOTE_VERSION,
        RESULT_TYPE_CANCEL,
        RESULT_TYPE_ERROR_UNKNOWN;

        private static final /* synthetic */ EnumEntries $ENTRIES = AbstractC11664aa.m20951a(values());

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SpenPdfResultType.values().length];
            try {
                iArr[SpenPdfResultType.RESULT_TYPE_SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SpenPdfResultType.RESULT_TYPE_ERROR_IO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SpenPdfResultType.RESULT_TYPE_ERROR_PASSWORD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SpenPdfResultType.RESULT_TYPE_ERROR_FORMAT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[SpenPdfResultType.RESULT_TYPE_ERROR_MEMORY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[SpenPdfResultType.RESULT_TYPE_ERROR_OUT_OF_RANGE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[SpenPdfResultType.RESULT_TYPE_ERROR_PROTECTED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[SpenPdfResultType.RESULT_TYPE_ERROR_UNSUPPORTED_NOTE_VERSION.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[SpenPdfResultType.RESULT_TYPE_CANCEL.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[SpenPdfResultType.RESULT_TYPE_ERROR_UNKNOWN.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SpenPdfViewer(Context context) {
        this(context, null, 0, 6, null);
        AbstractC6405j.m14278f(context, "context");
    }

    public static /* synthetic */ ResultType attachFile$default(SpenPdfViewer spenPdfViewer, String str, String str2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = "";
        }
        return spenPdfViewer.attachFile(str, str2);
    }

    private final void attachHostedView(View view) {
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        addView(view, new FrameLayout.LayoutParams(-1, -1));
    }

    private final ResultType toCompat(SpenPdfResultType spenPdfResultType) {
        switch (WhenMappings.$EnumSwitchMapping$0[spenPdfResultType.ordinal()]) {
            case 1:
                return ResultType.RESULT_TYPE_SUCCESS;
            case 2:
                return ResultType.RESULT_TYPE_ERROR_IO;
            case 3:
                return ResultType.RESULT_TYPE_ERROR_PASSWORD;
            case 4:
                return ResultType.RESULT_TYPE_ERROR_FORMAT;
            case 5:
                return ResultType.RESULT_TYPE_ERROR_MEMORY;
            case 6:
                return ResultType.RESULT_TYPE_ERROR_OUT_OF_RANGE;
            case 7:
                return ResultType.RESULT_TYPE_ERROR_PROTECTED;
            case 8:
                return ResultType.RESULT_TYPE_ERROR_UNSUPPORTED_NOTE_VERSION;
            case 9:
                return ResultType.RESULT_TYPE_CANCEL;
            case 10:
                return ResultType.RESULT_TYPE_ERROR_UNKNOWN;
            default:
                throw new C0436e0(7);
        }
    }

    public final ResultType attachFile(String filePath, String password) {
        SpenPdfResultType spenPdfResultTypeAttachFileWithResult;
        ResultType compat;
        AbstractC6405j.m14278f(filePath, "filePath");
        AbstractC6405j.m14278f(password, "password");
        ISpenPdfView iSpenPdfView = this.corePdfView;
        return (iSpenPdfView == null || (spenPdfResultTypeAttachFileWithResult = iSpenPdfView.attachFileWithResult(filePath, password)) == null || (compat = toCompat(spenPdfResultTypeAttachFileWithResult)) == null) ? ResultType.RESULT_TYPE_ERROR_UNKNOWN : compat;
    }

    public final void cancelSearch() {
        ISpenPdfView iSpenPdfView = this.corePdfView;
        if (iSpenPdfView != null) {
            iSpenPdfView.cancelSearch();
        }
    }

    public final void clearSearch() {
        ISpenPdfView iSpenPdfView = this.corePdfView;
        if (iSpenPdfView != null) {
            iSpenPdfView.clearSearch();
        }
    }

    public final void close() {
        ISpenPdfView iSpenPdfView = this.corePdfView;
        if (iSpenPdfView != null) {
            iSpenPdfView.release();
        }
    }

    public final int getContentHeight() {
        ISpenPdfView iSpenPdfView = this.corePdfView;
        if (iSpenPdfView != null) {
            return iSpenPdfView.getContentHeight();
        }
        return 0;
    }

    public final RectF getContentMargin() {
        ISpenPdfView iSpenPdfView = this.corePdfView;
        if (iSpenPdfView != null) {
            return iSpenPdfView.getContentMargin();
        }
        return null;
    }

    public final RectF getContentRectInView() {
        ISpenPdfView iSpenPdfView = this.corePdfView;
        if (iSpenPdfView != null) {
            return iSpenPdfView.getContentRectInView();
        }
        return null;
    }

    public final int getPageIndexClosedByY(float pointY) {
        ISpenPdfView iSpenPdfView = this.corePdfView;
        if (iSpenPdfView != null) {
            return iSpenPdfView.getPageIndexClosedByY(pointY);
        }
        return -1;
    }

    public final PointF getPan() {
        ISpenPdfView iSpenPdfView = this.corePdfView;
        if (iSpenPdfView != null) {
            return iSpenPdfView.getPan();
        }
        return null;
    }

    public final SpenPdfHelper getPdfHelper() {
        return this.pdfHelper;
    }

    public final float getZoomScale() {
        ISpenPdfView iSpenPdfView = this.corePdfView;
        if (iSpenPdfView != null) {
            return iSpenPdfView.getZoomScale();
        }
        return 1.0f;
    }

    public final void goToPage(int pageIndex) {
        ISpenPdfView iSpenPdfView = this.corePdfView;
        if (iSpenPdfView != null) {
            iSpenPdfView.goToPage(pageIndex);
        }
    }

    public final void reset() {
        ISpenPdfView iSpenPdfView = this.corePdfView;
        if (iSpenPdfView != null) {
            iSpenPdfView.reset();
        }
    }

    public final void scrollToContentRect(RectF contentRectInView) {
        ISpenPdfView iSpenPdfView = this.corePdfView;
        if (iSpenPdfView != null) {
            iSpenPdfView.scrollToContentRect(contentRectInView);
        }
    }

    public final int searchFocusNext() {
        ISpenPdfView iSpenPdfView = this.corePdfView;
        if (iSpenPdfView != null) {
            return iSpenPdfView.searchFocusNext();
        }
        return -1;
    }

    public final int searchFocusPrev() {
        ISpenPdfView iSpenPdfView = this.corePdfView;
        if (iSpenPdfView != null) {
            return iSpenPdfView.searchFocusPrev();
        }
        return -1;
    }

    public final int searchText(String text) {
        AbstractC6405j.m14278f(text, "text");
        ISpenPdfView iSpenPdfView = this.corePdfView;
        if (iSpenPdfView != null) {
            return iSpenPdfView.searchText(text);
        }
        return 0;
    }

    public final void setContentMargin(RectF rectF) {
        ISpenPdfView iSpenPdfView = this.corePdfView;
        if (iSpenPdfView != null) {
            iSpenPdfView.setContentMargin(rectF);
        }
    }

    public final void setContextMenuListener(final SpenContextMenuListener listener) {
        SpenPdfContextMenuListener spenPdfContextMenuListener = listener != null ? new SpenPdfContextMenuListener() { // from class: com.samsung.android.spen.view.SpenPdfViewer$setContextMenuListener$compatListener$1$1
            @Override // com.samsung.android.spen.pdf.SpenPdfContextMenuListener
            public boolean onActionItemClicked(MenuItem item) {
                return listener.onActionItemClicked(null, item);
            }

            @Override // com.samsung.android.spen.pdf.SpenPdfContextMenuListener
            public boolean onCreateActionMode(Menu menu) {
                return listener.onCreateActionMode(null, menu);
            }
        } : null;
        ISpenPdfView iSpenPdfView = this.corePdfView;
        if (iSpenPdfView != null) {
            iSpenPdfView.setContextMenuListener(spenPdfContextMenuListener);
        }
    }

    public final void setPan(float pointX, float pointY) {
        ISpenPdfView iSpenPdfView = this.corePdfView;
        if (iSpenPdfView != null) {
            iSpenPdfView.setPan(pointX, pointY);
        }
    }

    public final void setPdfActionListener(SpenPdfActionListener listener) {
        ISpenPdfView iSpenPdfView = this.corePdfView;
        if (iSpenPdfView != null) {
            iSpenPdfView.setPdfActionListener(listener);
        }
    }

    public final void setZoomScale(float scale, float pointX, float pointY) {
        ISpenPdfView iSpenPdfView = this.corePdfView;
        if (iSpenPdfView != null) {
            iSpenPdfView.setZoomScale(scale, pointX, pointY);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SpenPdfViewer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        AbstractC6405j.m14278f(context, "context");
    }

    public final void setPan(PointF point) {
        AbstractC6405j.m14278f(point, "point");
        setPan(point.x, point.y);
    }

    public /* synthetic */ SpenPdfViewer(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpenPdfViewer(Context context, AttributeSet attributeSet, int i11) throws NoSuchAlgorithmException {
        View view;
        super(context, attributeSet, i11);
        AbstractC6405j.m14278f(context, "context");
        ISpenPdfView iSpenPdfViewCreateSpenPdfView = SpenLoader.INSTANCE.createSpenPdfView(context);
        this.corePdfView = iSpenPdfViewCreateSpenPdfView;
        this.pdfHelper = new SpenPdfHelper(new C0153r(12, this));
        if (iSpenPdfViewCreateSpenPdfView == null || (view = iSpenPdfViewCreateSpenPdfView.getView()) == null) {
            return;
        }
        attachHostedView(view);
    }
}
