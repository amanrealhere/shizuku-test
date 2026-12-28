package com.samsung.android.app.smartcapture.solution.repository;

import android.content.ContentValues;
import android.content.Context;
import androidx.fragment.app.C0422a2;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.solution.model.BarcodeEntity;
import com.samsung.android.app.smartcapture.solution.model.MultimodalEntity;
import com.samsung.android.app.smartcapture.solution.model.StructuredData;
import com.samsung.android.ocr.AbstractC2834b;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import p522w9.AbstractC11267qe;
import p610zc.C13107k;
import p610zc.C13111o;
import p610zc.C13113q;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/repository/SecMpMediaSearchDataSource;", "Lcom/samsung/android/app/smartcapture/solution/repository/SecMpRepository;", "<init>", "()V", "Companion", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class SecMpMediaSearchDataSource implements SecMpRepository {

    /* JADX INFO: renamed from: a */
    public final LoggerBase f16940a;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/repository/SecMpMediaSearchDataSource$Companion;", "", "<init>", "()V", "TAG", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
    }

    public SecMpMediaSearchDataSource() {
        Logger.f13199a.getClass();
        this.f16940a = Logger.Companion.m6513b("SecMpMediaSearchDataSource");
    }

    /* JADX INFO: renamed from: c */
    public static ContentValues m8029c(long j11, String str) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("sec_media_id", Long.valueOf(j11));
        contentValues.put("scene_name", "");
        contentValues.put("parent_name", "");
        contentValues.put("scene_data", str);
        return contentValues;
    }

    @Override // com.samsung.android.app.smartcapture.solution.repository.SecMpRepository
    /* JADX INFO: renamed from: a */
    public final void mo8027a(Context context, BarcodeEntity barcodeEntity, long j11) {
        Object objM20541a;
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(barcodeEntity, "barcodeEntity");
        try {
            ContentValues contentValuesM8029c = m8029c(j11, barcodeEntity.f16650d);
            SecMpTable.f16941a.getClass();
            SecMpTable.m8030a(context, contentValuesM8029c, false);
            objM20541a = Unit.f28134a;
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a != null) {
            this.f16940a.mo6510b(AbstractC2834b.m8492i("insert: ", thM14262a.getMessage()), new Object[0]);
        }
    }

    @Override // com.samsung.android.app.smartcapture.solution.repository.SecMpRepository
    /* JADX INFO: renamed from: b */
    public final void mo8028b(Context context, MultimodalEntity multimodalEntity, long j11) {
        Object objM20541a;
        String string;
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(multimodalEntity, "multimodalEntity");
        StructuredData structuredData = multimodalEntity.f16692g;
        try {
            if (structuredData != null) {
                SecMpTable.f16941a.getClass();
                string = SecMpTable.f16943c.m22577j(structuredData);
            } else {
                SecMpTable.f16941a.getClass();
                C13107k c13107k = SecMpTable.f16943c;
                C13113q c13113q = multimodalEntity.f16690e;
                c13107k.getClass();
                StringBuilder sb2 = new StringBuilder();
                try {
                    c13107k.m22578k(c13113q, c13107k.m22576i(new C0422a2(sb2)));
                    string = sb2.toString();
                } catch (IOException e2) {
                    throw new C13111o(e2);
                }
            }
            AbstractC6405j.m14275c(string);
            ContentValues contentValuesM8029c = m8029c(j11, string);
            SecMpTable.f16941a.getClass();
            SecMpTable.m8030a(context, contentValuesM8029c, false);
            objM20541a = Unit.f28134a;
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a != null) {
            this.f16940a.mo6510b(AbstractC2834b.m8492i("insert: ", thM14262a.getMessage()), new Object[0]);
        }
    }
}
