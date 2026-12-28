package com.samsung.android.spen.pdf;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0016\u0010\t\u001a\u00020\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u000bH\u0016¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/spen/pdf/SpenPdfListener;", "", "<init>", "()V", "onLoadPdfPage", "", "pdfPageIndex", "", "onUnLoadPdfPage", "onScreenPages", "pages", "", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public abstract class SpenPdfListener {
    public void onLoadPdfPage(int pdfPageIndex) {
    }

    public void onScreenPages(List<Integer> pages) {
        AbstractC6405j.m14278f(pages, "pages");
    }

    public void onUnLoadPdfPage(int pdfPageIndex) {
    }
}
