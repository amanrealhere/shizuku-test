package com.samsung.android.spen.pdf;

import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.View;
import com.samsung.android.app.routine.CaptureRoutineContract;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.WiggleAnimationConfig;
import com.samsung.android.spen.view.SpenPdfActionListener;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\u001a\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u0005H&J\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u0005H&J\b\u0010\u000e\u001a\u00020\u0007H&J\u0010\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011H&J \u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H&J\b\u0010\u0017\u001a\u00020\u0014H&J\u0018\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H&J\n\u0010\u0019\u001a\u0004\u0018\u00010\u001aH&J\n\u0010\u001b\u001a\u0004\u0018\u00010\u001cH&J\n\u0010\u001d\u001a\u0004\u0018\u00010\u001cH&J\u0012\u0010\u001e\u001a\u00020\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010\u001cH&J\u0012\u0010 \u001a\u00020\u00072\b\u0010!\u001a\u0004\u0018\u00010\u001cH&J\u0010\u0010\"\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0014H&J\b\u0010#\u001a\u00020\u0011H&J\b\u0010$\u001a\u00020\u0011H&J\b\u0010%\u001a\u00020\u0011H&J\u0012\u0010&\u001a\u00020\u00072\b\u0010'\u001a\u0004\u0018\u00010(H&J\u0012\u0010)\u001a\u00020\u00072\b\u0010'\u001a\u0004\u0018\u00010*H&J\u0012\u0010+\u001a\u00020\u00072\b\u0010'\u001a\u0004\u0018\u00010,H&J\b\u0010-\u001a\u00020\u0007H&J\b\u0010.\u001a\u00020\tH&J\n\u0010/\u001a\u0004\u0018\u00010\u0005H&J\b\u00100\u001a\u00020\tH&J\n\u00101\u001a\u0004\u0018\u000102H&J\u0010\u00103\u001a\u00020\u00072\u0006\u00104\u001a\u00020\tH&J\u0010\u00105\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H&J\u0018\u00106\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005H&J\u001a\u00107\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u0005H&J\u0012\u00108\u001a\u0004\u0018\u0001022\u0006\u0010\u0010\u001a\u00020\u0011H&J\u001a\u00108\u001a\u0004\u0018\u0001022\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u00109\u001a\u00020\u0014H&J$\u0010:\u001a\u0004\u0018\u0001022\u0006\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0011H&J\u001d\u0010;\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010<2\u0006\u0010\u0010\u001a\u00020\u0011H&¢\u0006\u0002\u0010=J\u001d\u0010>\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010<2\u0006\u0010\u0010\u001a\u00020\u0011H&¢\u0006\u0002\u0010=J\"\u0010?\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\u0006\u0010@\u001a\u00020AH&J\u0018\u0010B\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010C\u001a\u00020DH&J\u0010\u0010E\u001a\u00020\u00112\u0006\u0010F\u001a\u00020\u0005H&J\b\u0010G\u001a\u00020\u0007H&J\b\u0010H\u001a\u00020\u0007H&J\b\u0010I\u001a\u00020\u0011H&J\b\u0010J\u001a\u00020\u0011H&¨\u0006K"}, m14256d2 = {"Lcom/samsung/android/spen/pdf/ISpenPdfView;", "", "getView", "Landroid/view/View;", "getVersion", "", "release", "", "attachFile", "", "filePath", "password", "attachFileWithResult", "Lcom/samsung/android/spen/pdf/SpenPdfResultType;", "reset", "goToPage", "pageIndex", "", "setZoomScale", WiggleAnimationConfig.KEY_SCALE, "", "pointX", "pointY", "getZoomScale", "setPan", "getPan", "Landroid/graphics/PointF;", "getContentRectInView", "Landroid/graphics/RectF;", "getContentMargin", "setContentMargin", "contentMargin", "scrollToContentRect", "contentRectInView", "getPageIndexClosedByY", "getContentHeight", "getWidthPx", "getHeightPx", "setPdfActionListener", "listener", "Lcom/samsung/android/spen/view/SpenPdfActionListener;", "setPdfPageListener", "Lcom/samsung/android/spen/pdf/SpenPdfPageListener;", "setContextMenuListener", "Lcom/samsung/android/spen/pdf/SpenPdfContextMenuListener;", "clearSelection", "hasSelectedText", "getSelectedText", "hasSelectedImage", "getSelectedImage", "Landroid/graphics/Bitmap;", "setOcrTextEnabled", CaptureRoutineContract.Tool.PARAM_ENABLED, "hasPassword", "verifyPassword", "getPageCount", "getPageImage", "ratio", "capturePage", "getPageTextList", "", "(I)[Ljava/lang/String;", "getFontNameList", "getAccessPermission", "permission", "Lcom/samsung/android/spen/pdf/SpenPdfPermission;", "setOcrData", "data", "Lcom/samsung/android/spen/pdf/SpenPdfOcrData;", "searchText", "text", "cancelSearch", "clearSearch", "searchFocusNext", "searchFocusPrev", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public interface ISpenPdfView {

    @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ boolean attachFile$default(ISpenPdfView iSpenPdfView, String str, String str2, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: attachFile");
            }
            if ((i11 & 2) != 0) {
                str2 = "";
            }
            return iSpenPdfView.attachFile(str, str2);
        }

        public static /* synthetic */ SpenPdfResultType attachFileWithResult$default(ISpenPdfView iSpenPdfView, String str, String str2, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: attachFileWithResult");
            }
            if ((i11 & 2) != 0) {
                str2 = "";
            }
            return iSpenPdfView.attachFileWithResult(str, str2);
        }

        public static /* synthetic */ Bitmap capturePage$default(ISpenPdfView iSpenPdfView, String str, String str2, int i11, int i12, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: capturePage");
            }
            if ((i12 & 2) != 0) {
                str2 = "";
            }
            return iSpenPdfView.capturePage(str, str2, i11);
        }

        public static /* synthetic */ boolean getAccessPermission$default(ISpenPdfView iSpenPdfView, String str, String str2, SpenPdfPermission spenPdfPermission, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getAccessPermission");
            }
            if ((i11 & 2) != 0) {
                str2 = "";
            }
            return iSpenPdfView.getAccessPermission(str, str2, spenPdfPermission);
        }

        public static /* synthetic */ int getPageCount$default(ISpenPdfView iSpenPdfView, String str, String str2, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPageCount");
            }
            if ((i11 & 2) != 0) {
                str2 = "";
            }
            return iSpenPdfView.getPageCount(str, str2);
        }
    }

    boolean attachFile(String filePath, String password);

    SpenPdfResultType attachFileWithResult(String filePath, String password);

    void cancelSearch();

    Bitmap capturePage(String filePath, String password, int pageIndex);

    void clearSearch();

    void clearSelection();

    boolean getAccessPermission(String filePath, String password, SpenPdfPermission permission);

    int getContentHeight();

    RectF getContentMargin();

    RectF getContentRectInView();

    String[] getFontNameList(int pageIndex);

    int getHeightPx();

    int getPageCount(String filePath, String password);

    Bitmap getPageImage(int pageIndex);

    Bitmap getPageImage(int pageIndex, float ratio);

    int getPageIndexClosedByY(float pointY);

    String[] getPageTextList(int pageIndex);

    PointF getPan();

    Bitmap getSelectedImage();

    String getSelectedText();

    String getVersion();

    View getView();

    int getWidthPx();

    float getZoomScale();

    void goToPage(int pageIndex);

    boolean hasPassword(String filePath);

    boolean hasSelectedImage();

    boolean hasSelectedText();

    void release();

    void reset();

    void scrollToContentRect(RectF contentRectInView);

    int searchFocusNext();

    int searchFocusPrev();

    int searchText(String text);

    void setContentMargin(RectF contentMargin);

    void setContextMenuListener(SpenPdfContextMenuListener listener);

    void setOcrData(int pageIndex, SpenPdfOcrData data);

    void setOcrTextEnabled(boolean enabled);

    void setPan(float pointX, float pointY);

    void setPdfActionListener(SpenPdfActionListener listener);

    void setPdfPageListener(SpenPdfPageListener listener);

    void setZoomScale(float scale, float pointX, float pointY);

    int verifyPassword(String filePath, String password);
}
