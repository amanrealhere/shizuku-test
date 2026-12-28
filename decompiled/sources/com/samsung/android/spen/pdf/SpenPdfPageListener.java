package com.samsung.android.spen.pdf;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0016\u0010\u0007\u001a\u00020\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\tH\u0016¨\u0006\n"}, m14256d2 = {"Lcom/samsung/android/spen/pdf/SpenPdfPageListener;", "", "onLoadPdfPage", "", "pdfPageIndex", "", "onUnLoadPdfPage", "onScreenPages", "pages", "", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public interface SpenPdfPageListener {

    @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class DefaultImpls {
        public static void onLoadPdfPage(SpenPdfPageListener spenPdfPageListener, int i11) {
        }

        public static void onScreenPages(SpenPdfPageListener spenPdfPageListener, List<Integer> pages) {
            AbstractC6405j.m14278f(pages, "pages");
        }

        public static void onUnLoadPdfPage(SpenPdfPageListener spenPdfPageListener, int i11) {
        }
    }

    void onLoadPdfPage(int pdfPageIndex);

    void onScreenPages(List<Integer> pages);

    void onUnLoadPdfPage(int pdfPageIndex);
}
