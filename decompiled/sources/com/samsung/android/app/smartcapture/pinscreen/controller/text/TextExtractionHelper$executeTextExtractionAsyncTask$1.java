package com.samsung.android.app.smartcapture.pinscreen.controller.text;

import android.view.View;
import com.samsung.android.app.smartcapture.R;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"com/samsung/android/app/smartcapture/pinscreen/controller/text/TextExtractionHelper$executeTextExtractionAsyncTask$1", "Lcom/samsung/android/app/smartcapture/pinscreen/controller/text/ExtractionListener;", "pinscreen_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class TextExtractionHelper$executeTextExtractionAsyncTask$1 implements ExtractionListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ TextExtractionHelper f13738a;

    public TextExtractionHelper$executeTextExtractionAsyncTask$1(TextExtractionHelper textExtractionHelper) {
        this.f13738a = textExtractionHelper;
    }

    /* JADX INFO: renamed from: a */
    public final void m6985a() {
        TextExtractionHelper textExtractionHelper = this.f13738a;
        View view = textExtractionHelper.f13730n;
        FloatingWindowTextExtractionDelegate floatingWindowTextExtractionDelegate = textExtractionHelper.f13728l;
        AbstractC6405j.m14275c(floatingWindowTextExtractionDelegate);
        if (floatingWindowTextExtractionDelegate.m6980a()) {
            return;
        }
        textExtractionHelper.f13722f.mo6511c("TextExtraction failed after text was detected", new Object[0]);
        textExtractionHelper.f13733q = false;
        view.setVisibility(8);
        textExtractionHelper.f13723g.setVisibility(8);
        view.setOnClickListener(null);
        if (textExtractionHelper.f13732p) {
            textExtractionHelper.f13732p = false;
            textExtractionHelper.f13719c.findViewById(R.id.progress_dialog_pin).setVisibility(4);
        }
        textExtractionHelper.f13720d.invoke();
    }
}
