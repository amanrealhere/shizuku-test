package com.samsung.android.app.smartcapture.baseutil.image;

import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"com/samsung/android/app/smartcapture/baseutil/image/FileSaveTask$prepare$1", "Lcom/samsung/android/app/smartcapture/baseutil/image/BitmapEncoder$Listener;", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class FileSaveTask$prepare$1 extends BitmapEncoder.Listener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ FileSaveTask f13134a;

    public FileSaveTask$prepare$1(FileSaveTask fileSaveTask) {
        this.f13134a = fileSaveTask;
    }

    @Override // com.samsung.android.app.smartcapture.baseutil.image.BitmapEncoder.Listener
    /* JADX INFO: renamed from: a */
    public final void mo6443a(BitmapEncoder.Transaction transaction, BitmapEncoder.Result result) {
        AbstractC6405j.m14278f(transaction, "transaction");
        AbstractC6405j.m14278f(result, "result");
        FileSaveTask fileSaveTask = this.f13134a;
        fileSaveTask.f13131d = 2;
        ImageFileManager.PrepareListener prepareListener = fileSaveTask.f13132e;
        if (prepareListener != null) {
            prepareListener.mo388g(result, transaction.m6445a(), transaction.f13119a.f13114c);
        }
    }
}
