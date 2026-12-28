package com.samsung.android.app.smartcapture.solution.repository;

import android.content.ContentValues;
import android.content.Context;
import androidx.fragment.app.C0422a2;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.solution.model.BarcodeEntity;
import com.samsung.android.app.smartcapture.solution.model.Classification;
import com.samsung.android.app.smartcapture.solution.model.MultimodalEntity;
import com.samsung.android.app.smartcapture.solution.model.OpenGraphCommunication;
import com.samsung.android.app.smartcapture.solution.model.OpenGraphSocialMedia;
import com.samsung.android.app.smartcapture.solution.model.StructuredData;
import com.samsung.android.ocr.AbstractC2834b;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7313b0;
import p522w9.AbstractC11267qe;
import p610zc.C13107k;
import p610zc.C13111o;
import p610zc.C13113q;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/repository/SecMpDataSource;", "Lcom/samsung/android/app/smartcapture/solution/repository/SecMpRepository;", "<init>", "()V", "Companion", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class SecMpDataSource implements SecMpRepository {

    /* JADX INFO: renamed from: b */
    public static final Object f16938b;

    /* JADX INFO: renamed from: a */
    public final LoggerBase f16939a;

    @Metadata(m14255d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00050\u0014X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/repository/SecMpDataSource$Companion;", "", "<init>", "()V", "TAG", "", "PARENT_NAME_CAPTURE", "CATEGORY_DB_BARCODE_QR", "CATEGORY_DB_COUPON", "CATEGORY_DB_BOARDING_PASS", "CATEGORY_DB_MEMBERSHIP", "CATEGORY_DB_LOCATION", "CATEGORY_DB_SHOPPING", "CATEGORY_DB_SOCIAL_MEDIA", "CATEGORY_DB_COMMUNICATION", "CATEGORY_DB_EVENT", "CATEGORY_DB_RESERVATION", "CATEGORY_DB_TRANSPORT", "CATEGORY_DB_OTHERS", "MAP_FOR_CATEGORY_TO_DB", "", "Lcom/samsung/android/app/smartcapture/solution/model/Classification;", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
        f16938b = AbstractC7313b0.m15640g(new Pair(Classification.COUPON, "cap_coupon"), new Pair(Classification.BOARDING_PASS, "cap_boarding_pass"), new Pair(Classification.MEMBERSHIP, "cap_membership"), new Pair(Classification.EVENT, "cap_event"), new Pair(Classification.RESERVATION, "cap_reservation"), new Pair(Classification.TRANSPORT, "cap_transport"), new Pair(Classification.PLACE, "cap_location"), new Pair(Classification.SHOPPING, "cap_shopping"), new Pair(Classification.OPEN_GRAPH_SOCIAL_MEDIA, "cap_social_media"), new Pair(Classification.OPEN_GRAPH_COMMUNICATION, "cap_communication"));
    }

    public SecMpDataSource() {
        Logger.f13199a.getClass();
        this.f16939a = Logger.Companion.m6513b("SecMpDataSource");
    }

    /* JADX INFO: renamed from: c */
    public static ContentValues m8024c(long j11, String str, boolean z9, String str2, String str3) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("sec_media_id", Long.valueOf(j11));
        contentValues.put("scene_name", str);
        if (z9) {
            contentValues.put("is_subscene", (Integer) 1);
        }
        contentValues.put("parent_name", str2);
        contentValues.put("scene_data", str3);
        return contentValues;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ ContentValues m8025d(long j11, String str, String str2) {
        return m8024c(j11, str, true, str2, "");
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, java.util.Map] */
    /* JADX INFO: renamed from: e */
    public static ArrayList m8026e(long j11, MultimodalEntity multimodalEntity) {
        String string;
        ArrayList arrayList = new ArrayList();
        Classification classification = multimodalEntity.f16688c;
        StructuredData structuredData = multimodalEntity.f16692g;
        String str = (String) f16938b.get(classification);
        if (str == null) {
            str = "cap_others";
        }
        String str2 = str;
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
        String str3 = string;
        AbstractC6405j.m14275c(str3);
        arrayList.add(m8024c(j11, str2, false, "capture", str3));
        OpenGraphSocialMedia openGraphSocialMedia = structuredData instanceof OpenGraphSocialMedia ? (OpenGraphSocialMedia) structuredData : null;
        if (openGraphSocialMedia != null) {
            arrayList.add(m8025d(j11, openGraphSocialMedia.getGlobalBrandName(), str2));
        }
        OpenGraphCommunication openGraphCommunication = structuredData instanceof OpenGraphCommunication ? (OpenGraphCommunication) structuredData : null;
        if (openGraphCommunication != null) {
            arrayList.add(m8025d(j11, openGraphCommunication.getGlobalBrandName(), str2));
        }
        return arrayList;
    }

    @Override // com.samsung.android.app.smartcapture.solution.repository.SecMpRepository
    /* JADX INFO: renamed from: a */
    public final void mo8027a(Context context, BarcodeEntity barcodeEntity, long j11) {
        Object objM20541a;
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(barcodeEntity, "barcodeEntity");
        try {
            ContentValues contentValuesM8024c = m8024c(j11, "cap_barcode_qr", false, "capture", barcodeEntity.f16650d);
            SecMpTable.f16941a.getClass();
            SecMpTable.m8030a(context, contentValuesM8024c, true);
            objM20541a = Unit.f28134a;
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a != null) {
            this.f16939a.mo6510b(AbstractC2834b.m8492i("insert: ", thM14262a.getMessage()), new Object[0]);
        }
    }

    @Override // com.samsung.android.app.smartcapture.solution.repository.SecMpRepository
    /* JADX INFO: renamed from: b */
    public final void mo8028b(Context context, MultimodalEntity multimodalEntity, long j11) {
        Object objM20541a;
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(multimodalEntity, "multimodalEntity");
        try {
            for (ContentValues values : m8026e(j11, multimodalEntity)) {
                SecMpTable.f16941a.getClass();
                AbstractC6405j.m14278f(values, "values");
                SecMpTable.m8030a(context, values, true);
            }
            objM20541a = Unit.f28134a;
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a != null) {
            this.f16939a.mo6510b(AbstractC2834b.m8492i("insert: ", thM14262a.getMessage()), new Object[0]);
        }
    }
}
