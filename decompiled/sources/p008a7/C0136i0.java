package p008a7;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Trace;
import ar.C0758b;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContextBuilder;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenMetaData;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenMetaDataBuilder;
import com.samsung.android.app.smartcapture.solution.model.Classification;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.util.AppClassificationUtil;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7339v;
import p004a3.AbstractC0073a;
import p522w9.AbstractC11001cd;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12166p;
import p578y9.AbstractC12417gd;
import p606z6.AbstractC13065x;
import p606z6.C13042j;

/* JADX INFO: renamed from: a7.i0 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0136i0 implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f375a = 1;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f376b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f377c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Comparable f378d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f379e;

    public /* synthetic */ C0136i0(Context context, Uri uri, List list, boolean z9) {
        this.f377c = context;
        this.f378d = uri;
        this.f379e = list;
        this.f376b = z9;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:31:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:53:0x0102 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x00e5 A[SYNTHETIC] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        ArrayList arrayList;
        switch (this.f375a) {
            case 0:
                AbstractC13065x abstractC13065x = (AbstractC13065x) this.f377c;
                String str = (String) this.f378d;
                C0156s0 c0156s0 = (C0156s0) this.f379e;
                Throwable th2 = (Throwable) obj;
                if (th2 instanceof C0128e0) {
                    abstractC13065x.m22546d(((C0128e0) th2).f344a);
                }
                if (this.f376b && str != null) {
                    C13042j c13042j = c0156s0.f445f.f3439s;
                    int iHashCode = c0156s0.f440a.hashCode();
                    c13042j.getClass();
                    Trace.endAsyncSection(AbstractC11001cd.m20352a(str), iHashCode);
                }
                return Unit.f28134a;
            default:
                Context context = (Context) this.f377c;
                Uri uriString = (Uri) this.f378d;
                List list = (List) this.f379e;
                ScreenAiContextBuilder screenAiContext = (ScreenAiContextBuilder) obj;
                AbstractC6405j.m14278f(screenAiContext, "$this$screenAiContext");
                AppClassificationUtil.f17471a.getClass();
                LoggerBase loggerBase = AppClassificationUtil.f17472b;
                AbstractC6405j.m14278f(context, "context");
                AbstractC6405j.m14278f(uriString, "uriString");
                Long lM8220c = AppClassificationUtil.m8220c(context, uriString);
                URL url = null;
                if (lM8220c != null) {
                    String string = AbstractC12165o.m21669X(AbstractC12166p.m21682c("\n            media_id == " + lM8220c.longValue() + "\n        ")).toString();
                    String[] strArr = {"captured_url"};
                    loggerBase.m6514d("getUrlFromUri selection  and projection", new Object[0]);
                    try {
                        Cursor cursorQuery = context.getContentResolver().query(AppClassificationUtil.f17473c, strArr, string, null, null);
                        if (cursorQuery != null) {
                            try {
                                cursorQuery.moveToFirst();
                                String string2 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("captured_url"));
                                url = string2 != null ? new URL(string2) : null;
                                loggerBase.m6514d("Url for uri ", new Object[0]);
                                cursorQuery.close();
                                break;
                            } catch (Throwable th3) {
                                URL url2 = url;
                                try {
                                    throw th3;
                                } catch (Throwable th4) {
                                    try {
                                        AbstractC12417gd.m21935a(cursorQuery, th3);
                                        throw th4;
                                    } catch (Exception e2) {
                                        e = e2;
                                        url = url2;
                                        loggerBase.mo6510b(AbstractC0073a.m163o("cannot fetch media information from SecMp : ", e.getCause()), new Object[0]);
                                        if (list == null) {
                                            list = C7339v.f30921a;
                                        }
                                        screenAiContext.f16487c = list;
                                        screenAiContext.f16486b = uriString;
                                        C0758b c0758b = new C0758b(context, uriString, url, 9);
                                        ScreenMetaDataBuilder screenMetaDataBuilder = new ScreenMetaDataBuilder();
                                        c0758b.invoke(screenMetaDataBuilder);
                                        screenAiContext.f16488d = new ScreenMetaData(screenMetaDataBuilder.f16496a, screenMetaDataBuilder.f16497b, screenMetaDataBuilder.f16498c, screenMetaDataBuilder.f16499d);
                                        screenAiContext.f16491g = this.f376b;
                                        EnumEntries enumEntriesM7871a = Classification.m7871a();
                                        arrayList = new ArrayList();
                                        for (Object obj2 : enumEntriesM7871a) {
                                            if (((Boolean) ((Classification) obj2).getSupportScreenshotWorker().invoke()).booleanValue()) {
                                                arrayList.add(obj2);
                                            }
                                        }
                                        screenAiContext.m7840b(arrayList);
                                        return Unit.f28134a;
                                    }
                                }
                            }
                        }
                    } catch (Exception e11) {
                        e = e11;
                    }
                }
                if (list == null) {
                    list = C7339v.f30921a;
                }
                screenAiContext.f16487c = list;
                screenAiContext.f16486b = uriString;
                C0758b c0758b2 = new C0758b(context, uriString, url, 9);
                ScreenMetaDataBuilder screenMetaDataBuilder2 = new ScreenMetaDataBuilder();
                c0758b2.invoke(screenMetaDataBuilder2);
                screenAiContext.f16488d = new ScreenMetaData(screenMetaDataBuilder2.f16496a, screenMetaDataBuilder2.f16497b, screenMetaDataBuilder2.f16498c, screenMetaDataBuilder2.f16499d);
                screenAiContext.f16491g = this.f376b;
                EnumEntries enumEntriesM7871a2 = Classification.m7871a();
                arrayList = new ArrayList();
                while (r13.hasNext()) {
                    if (((Boolean) ((Classification) obj2).getSupportScreenshotWorker().invoke()).booleanValue()) {
                        arrayList.add(obj2);
                    }
                }
                screenAiContext.m7840b(arrayList);
                return Unit.f28134a;
        }
    }

    public /* synthetic */ C0136i0(AbstractC13065x abstractC13065x, boolean z9, String str, C0156s0 c0156s0) {
        this.f377c = abstractC13065x;
        this.f376b = z9;
        this.f378d = str;
        this.f379e = c0156s0;
    }
}
