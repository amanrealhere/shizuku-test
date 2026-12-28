package com.samsung.android.spen.pdf;

import android.graphics.Bitmap;
import com.samsung.android.app.routine.CaptureRoutineContract;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0013\u001a\u00020\u0012J\u000e\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0012J\u000e\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\bJ\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\bJ\u0018\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\b2\b\b\u0002\u0010\u001a\u001a\u00020\bJ\u0010\u0010\u001c\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001d\u001a\u00020\u0019J\u0018\u0010\u001c\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001fJ\"\u0010 \u001a\u0004\u0018\u00010\f2\u0006\u0010\u0017\u001a\u00020\b2\b\b\u0002\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u0019J\u001d\u0010!\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\"2\u0006\u0010\u001d\u001a\u00020\u0019¢\u0006\u0002\u0010#J\u001d\u0010$\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\"2\u0006\u0010\u001d\u001a\u00020\u0019¢\u0006\u0002\u0010#J \u0010%\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\b2\b\b\u0002\u0010\u001a\u001a\u00020\b2\u0006\u0010&\u001a\u00020'J\u001a\u0010(\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u00192\n\u0010)\u001a\u00060*j\u0002`+J\u0010\u0010,\u001a\u00020\u00102\b\u0010-\u001a\u0004\u0018\u00010.R\u0016\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b8F¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006/"}, m14256d2 = {"Lcom/samsung/android/spen/pdf/SpenPdfHelper;", "", "pdfViewProvider", "Lkotlin/Function0;", "Lcom/samsung/android/spen/pdf/ISpenPdfView;", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "selectedText", "", "getSelectedText", "()Ljava/lang/String;", "getSelectedImage", "Landroid/graphics/Bitmap;", "getGetSelectedImage", "()Landroid/graphics/Bitmap;", "clearSelection", "", "hasSelectedText", "", "hasSelectedImage", "setOCRTextEnable", CaptureRoutineContract.Tool.PARAM_ENABLED, "hasPassword", "filePath", "verifyPassword", "", "password", "getPageCount", "getPageImage", "pageIndex", "ratio", "", "capturePage", "getPageTextList", "", "(I)[Ljava/lang/String;", "getFontNameList", "getAccessPermission", "permission", "Lcom/samsung/android/spen/pdf/SpenPdfPermission;", "setOCRData", "data", "Lcom/samsung/android/spen/pdf/SpenPdfOcrData;", "Lcom/samsung/android/spen/pdf/SpenOcrData;", "setListener", "listener", "Lcom/samsung/android/spen/pdf/SpenPdfListener;", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class SpenPdfHelper {
    private final Function0 pdfViewProvider;

    public SpenPdfHelper(Function0 pdfViewProvider) {
        AbstractC6405j.m14278f(pdfViewProvider, "pdfViewProvider");
        this.pdfViewProvider = pdfViewProvider;
    }

    public static /* synthetic */ Bitmap capturePage$default(SpenPdfHelper spenPdfHelper, String str, String str2, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            str2 = "";
        }
        return spenPdfHelper.capturePage(str, str2, i11);
    }

    public static /* synthetic */ boolean getAccessPermission$default(SpenPdfHelper spenPdfHelper, String str, String str2, SpenPdfPermission spenPdfPermission, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = "";
        }
        return spenPdfHelper.getAccessPermission(str, str2, spenPdfPermission);
    }

    public static /* synthetic */ int getPageCount$default(SpenPdfHelper spenPdfHelper, String str, String str2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = "";
        }
        return spenPdfHelper.getPageCount(str, str2);
    }

    public final Bitmap capturePage(String filePath, String password, int pageIndex) {
        AbstractC6405j.m14278f(filePath, "filePath");
        AbstractC6405j.m14278f(password, "password");
        ISpenPdfView iSpenPdfView = (ISpenPdfView) this.pdfViewProvider.invoke();
        if (iSpenPdfView != null) {
            return iSpenPdfView.capturePage(filePath, password, pageIndex);
        }
        return null;
    }

    public final void clearSelection() {
        ISpenPdfView iSpenPdfView = (ISpenPdfView) this.pdfViewProvider.invoke();
        if (iSpenPdfView != null) {
            iSpenPdfView.clearSelection();
        }
    }

    public final boolean getAccessPermission(String filePath, String password, SpenPdfPermission permission) {
        AbstractC6405j.m14278f(filePath, "filePath");
        AbstractC6405j.m14278f(password, "password");
        AbstractC6405j.m14278f(permission, "permission");
        ISpenPdfView iSpenPdfView = (ISpenPdfView) this.pdfViewProvider.invoke();
        return iSpenPdfView != null && iSpenPdfView.getAccessPermission(filePath, password, permission);
    }

    public final String[] getFontNameList(int pageIndex) {
        String[] fontNameList;
        ISpenPdfView iSpenPdfView = (ISpenPdfView) this.pdfViewProvider.invoke();
        if (iSpenPdfView == null || (fontNameList = iSpenPdfView.getFontNameList(pageIndex)) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(fontNameList.length);
        for (String str : fontNameList) {
            arrayList.add(str);
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public final Bitmap getGetSelectedImage() {
        ISpenPdfView iSpenPdfView = (ISpenPdfView) this.pdfViewProvider.invoke();
        if (iSpenPdfView != null) {
            return iSpenPdfView.getSelectedImage();
        }
        return null;
    }

    public final int getPageCount(String filePath, String password) {
        AbstractC6405j.m14278f(filePath, "filePath");
        AbstractC6405j.m14278f(password, "password");
        ISpenPdfView iSpenPdfView = (ISpenPdfView) this.pdfViewProvider.invoke();
        if (iSpenPdfView != null) {
            return iSpenPdfView.getPageCount(filePath, password);
        }
        return 0;
    }

    public final Bitmap getPageImage(int pageIndex) {
        ISpenPdfView iSpenPdfView = (ISpenPdfView) this.pdfViewProvider.invoke();
        if (iSpenPdfView != null) {
            return iSpenPdfView.getPageImage(pageIndex);
        }
        return null;
    }

    public final String[] getPageTextList(int pageIndex) {
        String[] pageTextList;
        ISpenPdfView iSpenPdfView = (ISpenPdfView) this.pdfViewProvider.invoke();
        if (iSpenPdfView == null || (pageTextList = iSpenPdfView.getPageTextList(pageIndex)) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(pageTextList.length);
        for (String str : pageTextList) {
            arrayList.add(str);
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public final String getSelectedText() {
        ISpenPdfView iSpenPdfView = (ISpenPdfView) this.pdfViewProvider.invoke();
        if (iSpenPdfView != null) {
            return iSpenPdfView.getSelectedText();
        }
        return null;
    }

    public final boolean hasPassword(String filePath) {
        AbstractC6405j.m14278f(filePath, "filePath");
        ISpenPdfView iSpenPdfView = (ISpenPdfView) this.pdfViewProvider.invoke();
        return iSpenPdfView != null && iSpenPdfView.hasPassword(filePath);
    }

    public final boolean hasSelectedImage() {
        ISpenPdfView iSpenPdfView = (ISpenPdfView) this.pdfViewProvider.invoke();
        return iSpenPdfView != null && iSpenPdfView.hasSelectedImage();
    }

    public final boolean hasSelectedText() {
        ISpenPdfView iSpenPdfView = (ISpenPdfView) this.pdfViewProvider.invoke();
        return iSpenPdfView != null && iSpenPdfView.hasSelectedText();
    }

    public final void setListener(final SpenPdfListener listener) {
        SpenPdfPageListener spenPdfPageListener = listener != null ? new SpenPdfPageListener() { // from class: com.samsung.android.spen.pdf.SpenPdfHelper$setListener$pageListener$1$1
            @Override // com.samsung.android.spen.pdf.SpenPdfPageListener
            public void onLoadPdfPage(int pdfPageIndex) {
                listener.onLoadPdfPage(pdfPageIndex);
            }

            @Override // com.samsung.android.spen.pdf.SpenPdfPageListener
            public void onScreenPages(List<Integer> pages) {
                AbstractC6405j.m14278f(pages, "pages");
                listener.onScreenPages(pages);
            }

            @Override // com.samsung.android.spen.pdf.SpenPdfPageListener
            public void onUnLoadPdfPage(int pdfPageIndex) {
                listener.onUnLoadPdfPage(pdfPageIndex);
            }
        } : null;
        ISpenPdfView iSpenPdfView = (ISpenPdfView) this.pdfViewProvider.invoke();
        if (iSpenPdfView != null) {
            iSpenPdfView.setPdfPageListener(spenPdfPageListener);
        }
    }

    public final void setOCRData(int pageIndex, SpenPdfOcrData data) {
        AbstractC6405j.m14278f(data, "data");
        ISpenPdfView iSpenPdfView = (ISpenPdfView) this.pdfViewProvider.invoke();
        if (iSpenPdfView != null) {
            iSpenPdfView.setOcrData(pageIndex, data);
        }
    }

    public final void setOCRTextEnable(boolean enabled) {
        ISpenPdfView iSpenPdfView = (ISpenPdfView) this.pdfViewProvider.invoke();
        if (iSpenPdfView != null) {
            iSpenPdfView.setOcrTextEnabled(enabled);
        }
    }

    public final int verifyPassword(String filePath, String password) {
        AbstractC6405j.m14278f(filePath, "filePath");
        AbstractC6405j.m14278f(password, "password");
        ISpenPdfView iSpenPdfView = (ISpenPdfView) this.pdfViewProvider.invoke();
        if (iSpenPdfView != null) {
            return iSpenPdfView.verifyPassword(filePath, password);
        }
        return -1;
    }

    public final Bitmap getPageImage(int pageIndex, float ratio) {
        ISpenPdfView iSpenPdfView = (ISpenPdfView) this.pdfViewProvider.invoke();
        if (iSpenPdfView != null) {
            return iSpenPdfView.getPageImage(pageIndex, ratio);
        }
        return null;
    }
}
