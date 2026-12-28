package p004a3;

import android.content.ContentValues;
import android.content.Context;
import android.content.res.XmlResourceParser;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import android.view.View;
import android.view.WindowInsetsAnimation;
import androidx.room.AbstractC0626b;
import androidx.room.EnumC0642g0;
import androidx.room.RoomConnectionManager;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteDriver;
import androidx.sqlite.p018db.SupportSQLiteQuery;
import aq.C0726b0;
import bn.C1143a;
import bw.C1218h;
import ca.C1610h;
import ca.C1615m;
import ca.InterfaceC1605c;
import com.google.protobuf.AbstractC1752a;
import com.google.protobuf.AbstractC1880k6;
import com.google.protobuf.AbstractC1987t5;
import com.google.protobuf.InterfaceC1759a6;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import com.samsung.context.sdk.samsunganalytics.internal.sender.C3295d;
import com.samsung.context.sdk.samsunganalytics.internal.sender.EnumC3293b;
import com.sec.spac.core.data.local.C3386o;
import com.sec.spac.core.data.local.C3388p;
import com.sec.spac.core.data.local.C3390q;
import com.sec.spac.core.data.local.C3392r;
import com.sec.spac.core.data.local.p075db.AppDatabase;
import com.sec.spac.core.data.local.p075db.dao.FPTDao;
import com.sec.spac.core.data.local.p075db.model.FPTModel;
import cw.C3573j;
import cw.InterfaceC3574k;
import de.EnumC3990a;
import e10.InterfaceC4168b;
import h00.InterfaceC5263v;
import java.io.IOException;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.reflect.Method;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.C6407l;
import lu.EnumC6861j;
import net.zetetic.database.sqlcipher.SQLiteDatabaseConfiguration;
import org.xmlpull.v1.XmlPullParserException;
import p001a0.C0002b;
import p003a2.InterfaceC0035i0;
import p005a4.C0097i;
import p005a4.ExecutorC0103o;
import p005a4.RunnableC0089a;
import p005a4.RunnableC0090b;
import p008a7.C0131g;
import p008a7.C0138j0;
import p008a7.C0143m;
import p011aa.C0186b;
import p042c2.AbstractC1426f;
import p042c2.AbstractC1450n;
import p042c2.C1419c2;
import p042c2.C1433h0;
import p042c2.C1435i;
import p042c2.C1458p1;
import p042c2.C1466s0;
import p042c2.EnumC1421d0;
import p042c2.InterfaceC1456p;
import p084d5.AbstractC3927a;
import p084d5.C3928b;
import p099dq.AbstractC4012c;
import p106dy.C4075x;
import p129ew.InterfaceC4339z;
import p135f1.AbstractC4518k;
import p137f3.C4538d;
import p137f3.C4547m;
import p137f3.C4552r;
import p139f5.BinderC4591l0;
import p139f5.C4580g;
import p139f5.C4593m0;
import p139f5.C4610v;
import p139f5.InterfaceC4584i;
import p139f5.InterfaceC4608u;
import p140f6.InterfaceC4622a;
import p143f9.C4679l;
import p187h7.C5342k;
import p213i7.RunnableC5656j;
import p271kx.C6452l;
import p301m3.C7141d;
import p321nd.C7539a;
import p450t0.C9619a1;
import p450t0.C9629d;
import p450t0.C9664o0;
import p474u9.AbstractC10163j8;
import p474u9.AbstractC10184l7;
import p474u9.AbstractC10207n8;
import p492v0.C10629d;
import p522w9.AbstractC11248pe;
import p522w9.AbstractC11267qe;
import p575y5.C12275a;
import p578y9.AbstractC12687ve;
import ru.EnumC9174a;
import su.AbstractC9529c;
import t00.C9699a;
import tm.C9809a;

/* JADX INFO: renamed from: a3.h */
/* JADX INFO: loaded from: classes.dex */
public class C0080h implements SQLiteDriver, InterfaceC1759a6, InterfaceC4339z, InterfaceC4608u, SupportSQLiteQuery, InterfaceC1605c {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f201a;

    /* JADX INFO: renamed from: b */
    public Object f202b;

    /* JADX INFO: renamed from: c */
    public Object f203c;

    public /* synthetic */ C0080h(int i11, Object obj, Object obj2) {
        this.f201a = i11;
        this.f202b = obj;
        this.f203c = obj2;
    }

    /* JADX INFO: renamed from: r */
    public static String m255r(InterfaceC5263v interfaceC5263v) {
        String strMo11224b = interfaceC5263v.mo11224b();
        int iIndexOf = strMo11224b.indexOf(45);
        if (iIndexOf <= 0 || strMo11224b.startsWith("SHA3")) {
            return strMo11224b;
        }
        return strMo11224b.substring(0, iIndexOf) + strMo11224b.substring(iIndexOf + 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [f1.k] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [f1.k] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [v0.d] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [v0.d] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX INFO: renamed from: y */
    public static void m256y(C1433h0 c1433h0) {
        C1466s0 c1466s0 = c1433h0.f5764q2;
        int i11 = 0;
        if (c1466s0.f5911c == EnumC1421d0.Idle && !c1466s0.f5913e && !c1466s0.f5912d && !c1433h0.f5772x2 && c1433h0.m3151F()) {
            AbstractC4518k abstractC4518k = (AbstractC4518k) c1433h0.f5763p2.f389f;
            if ((abstractC4518k.f22177d & 256) != 0) {
                while (abstractC4518k != null) {
                    if ((abstractC4518k.f22176c & 256) != 0) {
                        ?? M3121f = abstractC4518k;
                        ?? c10629d = 0;
                        while (M3121f != 0) {
                            if (M3121f instanceof InterfaceC1456p) {
                                InterfaceC1456p interfaceC1456p = (InterfaceC1456p) M3121f;
                                interfaceC1456p.mo3094g0(AbstractC1426f.m3135t(interfaceC1456p, 256));
                            } else if ((M3121f.f22176c & 256) != 0 && (M3121f instanceof AbstractC1450n)) {
                                AbstractC4518k abstractC4518k2 = ((AbstractC1450n) M3121f).f5839V1;
                                int i12 = 0;
                                M3121f = M3121f;
                                c10629d = c10629d;
                                while (abstractC4518k2 != null) {
                                    if ((abstractC4518k2.f22176c & 256) != 0) {
                                        i12++;
                                        c10629d = c10629d;
                                        if (i12 == 1) {
                                            M3121f = abstractC4518k2;
                                        } else {
                                            if (c10629d == 0) {
                                                c10629d = new C10629d(new AbstractC4518k[16]);
                                            }
                                            if (M3121f != 0) {
                                                c10629d.m19930b(M3121f);
                                                M3121f = 0;
                                            }
                                            c10629d.m19930b(abstractC4518k2);
                                        }
                                    }
                                    abstractC4518k2 = abstractC4518k2.f22179f;
                                    M3121f = M3121f;
                                    c10629d = c10629d;
                                }
                                if (i12 == 1) {
                                }
                            }
                            M3121f = AbstractC1426f.m3121f(c10629d);
                        }
                    }
                    if ((abstractC4518k.f22177d & 256) == 0) {
                        break;
                    } else {
                        abstractC4518k = abstractC4518k.f22179f;
                    }
                }
            }
        }
        c1433h0.f5771w2 = false;
        C10629d c10629dM3187w = c1433h0.m3187w();
        int i13 = c10629dM3187w.f42457c;
        if (i13 > 0) {
            Object[] objArr = c10629dM3187w.f42455a;
            do {
                m256y((C1433h0) objArr[i11]);
                i11++;
            } while (i11 < i13);
        }
    }

    /* JADX INFO: renamed from: A */
    public InterfaceC0035i0 m257A() {
        return (InterfaceC0035i0) ((C9619a1) this.f203c).getValue();
    }

    /* JADX INFO: renamed from: B */
    public void m258B(C3295d c3295d) {
        SQLiteDatabase writableDatabase = ((C1143a) this.f202b).getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("timestamp", Long.valueOf(c3295d.f18775b));
        contentValues.put("data", c3295d.f18776c);
        contentValues.put("logtype", c3295d.f18777d.m10008a());
        writableDatabase.insert("logs_v2", null, contentValues);
    }

    /* JADX INFO: renamed from: C */
    public boolean m259C() {
        return !(((C1419c2) ((C0080h) this.f203c).f203c).isEmpty() && ((C1419c2) ((C0080h) this.f202b).f203c).isEmpty());
    }

    /* JADX INFO: renamed from: D */
    public void m260D(C0097i c0097i) {
        ExecutorC0103o executorC0103o = (ExecutorC0103o) this.f203c;
        C9809a c9809a = (C9809a) this.f202b;
        int i11 = c0097i.f261b;
        if (i11 != 0) {
            executorC0103o.execute(new RunnableC0090b(i11, 0, c9809a));
        } else {
            executorC0103o.execute(new RunnableC0089a(0, c9809a, c0097i.f260a));
        }
    }

    /* JADX WARN: Code duplicated, block: B:112:0x010c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x0105 A[Catch: IOException -> 0x008d, XmlPullParserException -> 0x0090, TryCatch #2 {IOException -> 0x008d, XmlPullParserException -> 0x0090, blocks: (B:19:0x005e, B:96:0x0205, B:27:0x0070, B:28:0x007e, B:30:0x0083, B:37:0x0093, B:45:0x00ad, B:40:0x009c, B:43:0x00a5, B:46:0x00bb, B:50:0x00ca, B:52:0x00d2, B:53:0x00dc, B:62:0x0105, B:63:0x010c, B:64:0x0124, B:56:0x00e5, B:58:0x00ed, B:59:0x00fb, B:65:0x0125, B:67:0x012d, B:68:0x013b, B:71:0x0145, B:72:0x0150, B:73:0x0168, B:74:0x0169, B:77:0x0173, B:78:0x017e, B:79:0x0196, B:80:0x0197, B:82:0x019f, B:83:0x01a8, B:86:0x01b2, B:87:0x01bc, B:88:0x01d4, B:89:0x01d5, B:92:0x01df, B:93:0x01e9, B:94:0x0201, B:95:0x0202), top: B:104:0x005e }] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: E */
    public void m261E(Context context, XmlResourceParser xmlResourceParser) {
        C4552r c4552r = new C4552r();
        int attributeCount = xmlResourceParser.getAttributeCount();
        for (int i11 = 0; i11 < attributeCount; i11++) {
            String attributeName = xmlResourceParser.getAttributeName(i11);
            String attributeValue = xmlResourceParser.getAttributeValue(i11);
            if (attributeName != null && attributeValue != null && "id".equals(attributeName)) {
                int identifier = attributeValue.contains("/") ? context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), "id", context.getPackageName()) : -1;
                if (identifier == -1) {
                    if (attributeValue.length() > 1) {
                        identifier = Integer.parseInt(attributeValue.substring(1));
                    } else {
                        Log.e("ConstraintLayoutStates", "error in parsing id");
                    }
                }
                try {
                    int eventType = xmlResourceParser.getEventType();
                    C4547m c4547mM11986e = null;
                    while (eventType != 1) {
                        if (eventType == 0) {
                            xmlResourceParser.getName();
                        } else if (eventType == 2) {
                            String name = xmlResourceParser.getName();
                            switch (name.hashCode()) {
                                case -2025855158:
                                    if (name.equals("Layout")) {
                                        if (c4547mM11986e == null) {
                                            throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                        }
                                        c4547mM11986e.f22320d.m11981a(context, Xml.asAttributeSet(xmlResourceParser));
                                    } else {
                                        continue;
                                    }
                                    break;
                                case -1984451626:
                                    if (name.equals("Motion")) {
                                        if (c4547mM11986e == null) {
                                            throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                        }
                                        c4547mM11986e.f22319c.m11982a(context, Xml.asAttributeSet(xmlResourceParser));
                                    } else {
                                        continue;
                                    }
                                    break;
                                case -1962203927:
                                    if (name.equals("ConstraintOverride")) {
                                        c4547mM11986e = C4552r.m11986e(context, Xml.asAttributeSet(xmlResourceParser), true);
                                    }
                                    break;
                                case -1269513683:
                                    if (name.equals("PropertySet")) {
                                        if (c4547mM11986e == null) {
                                            throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                        }
                                        c4547mM11986e.f22318b.m11983a(context, Xml.asAttributeSet(xmlResourceParser));
                                    } else {
                                        continue;
                                    }
                                    break;
                                case -1238332596:
                                    if (name.equals("Transform")) {
                                        if (c4547mM11986e == null) {
                                            throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                        }
                                        c4547mM11986e.f22321e.m11984a(context, Xml.asAttributeSet(xmlResourceParser));
                                    } else {
                                        continue;
                                    }
                                    break;
                                case -71750448:
                                    if (name.equals("Guideline")) {
                                        c4547mM11986e = C4552r.m11986e(context, Xml.asAttributeSet(xmlResourceParser), false);
                                        c4547mM11986e.f22320d.f22350a = true;
                                    }
                                    break;
                                case 366511058:
                                    if (name.equals("CustomMethod")) {
                                        if (c4547mM11986e != null) {
                                            throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                        }
                                        C4538d.m11963a(context, xmlResourceParser, c4547mM11986e.f22322f);
                                    } else {
                                        continue;
                                    }
                                    break;
                                case 1331510167:
                                    if (name.equals("Barrier")) {
                                        c4547mM11986e = C4552r.m11986e(context, Xml.asAttributeSet(xmlResourceParser), false);
                                        c4547mM11986e.f22320d.f22365h0 = 1;
                                    }
                                    break;
                                case 1791837707:
                                    if (name.equals("CustomAttribute")) {
                                        if (c4547mM11986e != null) {
                                            throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                        }
                                        C4538d.m11963a(context, xmlResourceParser, c4547mM11986e.f22322f);
                                    } else {
                                        continue;
                                    }
                                    break;
                                case 1803088381:
                                    if (name.equals("Constraint")) {
                                        c4547mM11986e = C4552r.m11986e(context, Xml.asAttributeSet(xmlResourceParser), false);
                                    }
                                    break;
                            }
                        } else if (eventType == 3) {
                            String lowerCase = xmlResourceParser.getName().toLowerCase(Locale.ROOT);
                            switch (lowerCase.hashCode()) {
                                case -2075718416:
                                    if (lowerCase.equals("guideline")) {
                                        c4552r.f22424c.put(Integer.valueOf(c4547mM11986e.f22317a), c4547mM11986e);
                                        c4547mM11986e = null;
                                    }
                                    break;
                                case -190376483:
                                    if (lowerCase.equals("constraint")) {
                                        c4552r.f22424c.put(Integer.valueOf(c4547mM11986e.f22317a), c4547mM11986e);
                                        c4547mM11986e = null;
                                    }
                                    break;
                                case 426575017:
                                    if (lowerCase.equals("constraintoverride")) {
                                        c4552r.f22424c.put(Integer.valueOf(c4547mM11986e.f22317a), c4547mM11986e);
                                        c4547mM11986e = null;
                                    }
                                    break;
                                case 2146106725:
                                    if (lowerCase.equals("constraintset")) {
                                        ((SparseArray) this.f203c).put(identifier, c4552r);
                                        return;
                                    }
                                    break;
                                    break;
                                default:
                                    break;
                            }
                        }
                        eventType = xmlResourceParser.next();
                    }
                } catch (IOException e2) {
                    e2.printStackTrace();
                } catch (XmlPullParserException e11) {
                    e11.printStackTrace();
                }
                ((SparseArray) this.f203c).put(identifier, c4552r);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: F */
    public C0143m m262F(C5342k id2) {
        C0143m c0143mM6a;
        AbstractC6405j.m14278f(id2, "id");
        synchronized (this.f203c) {
            c0143mM6a = ((C0002b) this.f202b).m6a(id2);
        }
        return c0143mM6a;
    }

    /* JADX INFO: renamed from: G */
    public boolean m263G(C1433h0 c1433h0) {
        if (c1433h0.m3150E()) {
            return ((C1419c2) this.f203c).remove(c1433h0);
        }
        AbstractC12687ve.m22203b("DepthSortedSet.remove called on an unattached node");
        throw null;
    }

    /* JADX INFO: renamed from: H */
    public LinkedBlockingQueue m264H(String str) {
        LinkedBlockingQueue linkedBlockingQueue = (LinkedBlockingQueue) this.f203c;
        linkedBlockingQueue.clear();
        Cursor cursorRawQuery = ((C1143a) this.f202b).getReadableDatabase().rawQuery(str, null);
        while (cursorRawQuery.moveToNext()) {
            C3295d c3295d = new C3295d();
            c3295d.f18774a = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("_id"));
            c3295d.f18776c = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("data"));
            c3295d.f18775b = cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("timestamp"));
            String string = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("logtype"));
            EnumC3293b enumC3293b = EnumC3293b.DEVICE;
            if (!string.equals(enumC3293b.m10008a())) {
                enumC3293b = EnumC3293b.UIX;
            }
            c3295d.f18777d = enumC3293b;
            linkedBlockingQueue.add(c3295d);
        }
        cursorRawQuery.close();
        return linkedBlockingQueue;
    }

    /* JADX INFO: renamed from: I */
    public void m265I(C0143m workSpecId, int i11) {
        AbstractC6405j.m14278f(workSpecId, "workSpecId");
        ((C0726b0) this.f203c).m2228N(new RunnableC5656j((C0131g) this.f202b, workSpecId, false, i11));
    }

    /* JADX INFO: renamed from: J */
    public C0143m m266J(C5342k c5342k) {
        C0143m c0143mM8c;
        synchronized (this.f203c) {
            c0143mM8c = ((C0002b) this.f202b).m8c(c5342k);
        }
        return c0143mM8c;
    }

    @Override // ca.InterfaceC1605c
    /* JADX INFO: renamed from: a */
    public void mo267a(C1615m c1615m) {
        ((Map) ((C4679l) this.f203c).f22898c).remove((C1610h) this.f202b);
    }

    @Override // com.google.protobuf.InterfaceC1759a6
    /* JADX INFO: renamed from: b */
    public Object mo268b(AbstractC1880k6 abstractC1880k6) {
        return AbstractC1880k6.m4216E(abstractC1880k6, (Method) ((C0138j0) this.f203c).f385b, new Object[0]);
    }

    @Override // com.google.protobuf.InterfaceC1759a6
    /* JADX INFO: renamed from: c */
    public boolean mo269c(AbstractC1880k6 abstractC1880k6) {
        throw new UnsupportedOperationException("hasField() called on a repeated field.");
    }

    @Override // com.google.protobuf.InterfaceC1759a6
    /* JADX INFO: renamed from: d */
    public Object mo270d(AbstractC1987t5 abstractC1987t5) {
        return AbstractC1880k6.m4216E(abstractC1987t5, (Method) ((C0138j0) this.f203c).f386c, new Object[0]);
    }

    @Override // com.google.protobuf.InterfaceC1759a6
    /* JADX INFO: renamed from: e */
    public boolean mo271e(AbstractC1987t5 abstractC1987t5) {
        throw new UnsupportedOperationException("hasField() called on a repeated field.");
    }

    @Override // com.google.protobuf.InterfaceC1759a6
    /* JADX INFO: renamed from: f */
    public AbstractC1752a mo272f() {
        throw new UnsupportedOperationException("newBuilderForField() called on a non-Message type.");
    }

    @Override // com.google.protobuf.InterfaceC1759a6
    /* JADX INFO: renamed from: g */
    public Object mo273g(AbstractC1880k6 abstractC1880k6) {
        return mo268b(abstractC1880k6);
    }

    @Override // androidx.sqlite.p018db.SupportSQLiteQuery
    /* JADX INFO: renamed from: h */
    public void mo274h(InterfaceC4622a interfaceC4622a) {
        AbstractC10207n8.m19474a(interfaceC4622a, (Object[]) this.f203c);
    }

    @Override // com.google.protobuf.InterfaceC1759a6
    /* JADX INFO: renamed from: i */
    public void mo275i(AbstractC1987t5 abstractC1987t5, Object obj) {
        AbstractC1880k6.m4216E(abstractC1987t5, (Method) ((C0138j0) this.f203c).f392i, new Object[0]);
        Iterator it = ((List) obj).iterator();
        while (it.hasNext()) {
            mo277k(abstractC1987t5, it.next());
        }
    }

    @Override // androidx.sqlite.SQLiteDriver
    /* JADX INFO: renamed from: j */
    public SQLiteConnection mo276j(String fileName) {
        FileChannel fileChannel;
        FileChannel fileChannel2;
        AbstractC6405j.m14278f(fileName, "fileName");
        RoomConnectionManager roomConnectionManager = (RoomConnectionManager) this.f203c;
        if (!fileName.equals(SQLiteDatabaseConfiguration.MEMORY_DB_PATH)) {
            fileName = roomConnectionManager.f3115c.f3079a.getDatabasePath(fileName).getAbsolutePath();
            AbstractC6405j.m14275c(fileName);
        }
        boolean z9 = true;
        C12275a c12275a = new C12275a(fileName, (roomConnectionManager.f3131a || roomConnectionManager.f3132b || fileName.equals(SQLiteDatabaseConfiguration.MEMORY_DB_PATH)) ? false : true);
        ReentrantLock reentrantLock = c12275a.f46533a;
        reentrantLock.lock();
        C9699a c9699a = c12275a.f46534b;
        if (c9699a != null) {
            try {
                c9699a.m18977E0();
            } catch (Throwable th2) {
                th = th2;
                z9 = false;
            }
        }
        try {
            try {
                if (roomConnectionManager.f3132b) {
                    throw new IllegalStateException("Recursive database initialization detected. Did you try to use the database instance during initialization? Maybe in one of the callbacks?");
                }
                SQLiteConnection sQLiteConnectionMo276j = ((SQLiteDriver) this.f202b).mo276j(fileName);
                if (roomConnectionManager.f3131a) {
                    AbstractC0626b.m2050b(sQLiteConnectionMo276j);
                    roomConnectionManager.getClass();
                    if (roomConnectionManager.f3115c.f3085g == EnumC0642g0.WRITE_AHEAD_LOGGING) {
                        AbstractC10184l7.m19463a("PRAGMA synchronous = NORMAL", sQLiteConnectionMo276j);
                    } else {
                        AbstractC10184l7.m19463a("PRAGMA synchronous = FULL", sQLiteConnectionMo276j);
                    }
                    roomConnectionManager.f3116d.mo396d(sQLiteConnectionMo276j);
                } else {
                    try {
                        roomConnectionManager.f3132b = true;
                        AbstractC0626b.m2049a(roomConnectionManager, sQLiteConnectionMo276j);
                        roomConnectionManager.f3132b = false;
                    } catch (Throwable th3) {
                        roomConnectionManager.f3132b = false;
                        throw th3;
                    }
                }
                if (c9699a != null && (fileChannel2 = (FileChannel) c9699a.f40027c) != null) {
                    try {
                        fileChannel2.close();
                        c9699a.f40027c = null;
                    } catch (Throwable th4) {
                        c9699a.f40027c = null;
                        throw th4;
                    }
                }
                reentrantLock.unlock();
                return sQLiteConnectionMo276j;
            } catch (Throwable th5) {
                if (c9699a != null && (fileChannel = (FileChannel) c9699a.f40027c) != null) {
                    try {
                        fileChannel.close();
                    } finally {
                        c9699a.f40027c = null;
                    }
                }
                throw th5;
            }
        } catch (Throwable th6) {
            th = th6;
        }
        th = th6;
        try {
            if (z9) {
                throw th;
            }
            throw new IllegalStateException("Unable to open database '" + fileName + "'. Was a proper path / name used in Room's database builder?", th);
        } catch (Throwable th7) {
            reentrantLock.unlock();
            throw th7;
        }
    }

    @Override // com.google.protobuf.InterfaceC1759a6
    /* JADX INFO: renamed from: k */
    public void mo277k(AbstractC1987t5 abstractC1987t5, Object obj) {
        AbstractC1880k6.m4216E(abstractC1987t5, (Method) ((C0138j0) this.f203c).f389f, new Object[]{obj});
    }

    @Override // androidx.sqlite.p018db.SupportSQLiteQuery
    /* JADX INFO: renamed from: l */
    public String mo278l() {
        return (String) this.f202b;
    }

    @Override // p139f5.InterfaceC4608u
    /* JADX INFO: renamed from: m */
    public void mo219m(InterfaceC4584i interfaceC4584i, int i11) {
        BinderC4591l0 binderC4591l0 = ((C4610v) this.f203c).f22696c;
        Bundle bundleM12030b = ((C4593m0) this.f202b).m12030b();
        C4580g c4580g = (C4580g) interfaceC4584i;
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
            parcelObtain.writeStrongInterface(binderC4591l0);
            parcelObtain.writeInt(i11);
            AbstractC10163j8.m19415a(parcelObtain, bundleM12030b);
            c4580g.f22557g.transact(4001, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // com.google.protobuf.InterfaceC1759a6
    /* JADX INFO: renamed from: n */
    public AbstractC1752a mo279n(AbstractC1987t5 abstractC1987t5) {
        throw new UnsupportedOperationException("getFieldBuilder() called on a non-Message type.");
    }

    @Override // androidx.sqlite.SQLiteDriver
    /* JADX INFO: renamed from: o */
    public boolean mo280o() {
        return ((SQLiteDriver) this.f202b).mo280o();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: p */
    public Object m281p(FPTModel fPTModel, AbstractC9529c abstractC9529c) {
        C3392r c3392r;
        if (abstractC9529c instanceof C3392r) {
            c3392r = (C3392r) abstractC9529c;
            int i11 = c3392r.f19045s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c3392r.f19045s = i11 - Integer.MIN_VALUE;
            } else {
                c3392r = new C3392r(this, abstractC9529c);
            }
        } else {
            c3392r = new C3392r(this, abstractC9529c);
        }
        Object objInsert = c3392r.f19043e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c3392r.f19045s;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objInsert);
            FPTDao fPTDao = (FPTDao) this.f202b;
            c3392r.f19045s = 1;
            objInsert = fPTDao.insert(fPTModel, c3392r);
            if (objInsert == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(objInsert);
        }
        AbstractC4012c.m11451c("FPTLocalDataSource", "insert - long: " + ((Number) objInsert).longValue());
        return objInsert;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: q */
    public Object m282q(AbstractC9529c abstractC9529c) {
        C3386o c3386o;
        if (abstractC9529c instanceof C3386o) {
            c3386o = (C3386o) abstractC9529c;
            int i11 = c3386o.f19026s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c3386o.f19026s = i11 - Integer.MIN_VALUE;
            } else {
                c3386o = new C3386o(this, abstractC9529c);
            }
        } else {
            c3386o = new C3386o(this, abstractC9529c);
        }
        Object objDeleteAll = c3386o.f19024e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c3386o.f19026s;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objDeleteAll);
            FPTDao fPTDao = (FPTDao) this.f202b;
            c3386o.f19026s = 1;
            objDeleteAll = fPTDao.deleteAll(c3386o);
            if (objDeleteAll == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(objDeleteAll);
        }
        AbstractC4012c.m11451c("FPTLocalDataSource", "deleteAll - count: " + ((Number) objDeleteAll).intValue());
        return objDeleteAll;
    }

    /* JADX INFO: renamed from: s */
    public void m283s(C1433h0 c1433h0) {
        if (c1433h0.m3150E()) {
            ((C1419c2) this.f203c).add(c1433h0);
        } else {
            AbstractC12687ve.m22203b("DepthSortedSet.add called on an unattached node");
            throw null;
        }
    }

    /* JADX INFO: renamed from: t */
    public void m284t(C1433h0 c1433h0, boolean z9) {
        C0080h c0080h = (C0080h) this.f203c;
        C0080h c0080h2 = (C0080h) this.f202b;
        if (z9) {
            c0080h2.m283s(c1433h0);
            c0080h.m283s(c1433h0);
        } else {
            if (((C1419c2) c0080h2.f203c).contains(c1433h0)) {
                return;
            }
            c0080h.m283s(c1433h0);
        }
    }

    public String toString() {
        switch (this.f201a) {
            case 0:
                String string = "[ ";
                if (((C0083k) this.f202b) != null) {
                    for (int i11 = 0; i11 < 9; i11++) {
                        StringBuilder sbM170v = AbstractC0073a.m170v(string);
                        sbM170v.append(((C0083k) this.f202b).f208H[i11]);
                        sbM170v.append(" ");
                        string = sbM170v.toString();
                    }
                }
                StringBuilder sbM8500q = AbstractC2834b.m8500q(string, "] ");
                sbM8500q.append((C0083k) this.f202b);
                return sbM8500q.toString();
            case 7:
                return (String) this.f202b;
            case 10:
                return ((C1419c2) this.f203c).toString();
            case 19:
                return "Bounds{lower=" + ((C7141d) this.f202b) + " upper=" + ((C7141d) this.f203c) + ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT;
            case 20:
                return (String) this.f202b;
            default:
                return super.toString();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: u */
    public Object m285u(AbstractC9529c abstractC9529c) {
        C3388p c3388p;
        if (abstractC9529c instanceof C3388p) {
            c3388p = (C3388p) abstractC9529c;
            int i11 = c3388p.f19033s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c3388p.f19033s = i11 - Integer.MIN_VALUE;
            } else {
                c3388p = new C3388p(this, abstractC9529c);
            }
        } else {
            c3388p = new C3388p(this, abstractC9529c);
        }
        Object first = c3388p.f19031e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c3388p.f19033s;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(first);
            FPTDao fPTDao = (FPTDao) this.f202b;
            c3388p.f19033s = 1;
            first = fPTDao.getFirst(c3388p);
            if (first == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(first);
        }
        FPTModel fPTModel = (FPTModel) first;
        AbstractC4012c.m11451c("FPTLocalDataSource", "getFirst - present=" + (fPTModel != null) + ", rowId=" + (fPTModel != null ? new Long(fPTModel.getId()) : "n/a"));
        return first;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: v */
    public Object m286v(AbstractC9529c abstractC9529c) {
        C3390q c3390q;
        if (abstractC9529c instanceof C3390q) {
            c3390q = (C3390q) abstractC9529c;
            int i11 = c3390q.f19039s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c3390q.f19039s = i11 - Integer.MIN_VALUE;
            } else {
                c3390q = new C3390q(this, abstractC9529c);
            }
        } else {
            c3390q = new C3390q(this, abstractC9529c);
        }
        Object firstInternal = c3390q.f19037e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c3390q.f19039s;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(firstInternal);
            FPTDao fPTDao = (FPTDao) this.f202b;
            c3390q.f19039s = 1;
            firstInternal = fPTDao.getFirstInternal(c3390q);
            if (firstInternal == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(firstInternal);
        }
        FPTModel fPTModel = (FPTModel) firstInternal;
        AbstractC4012c.m11451c("FPTLocalDataSource", "getFirstIncludingExpired - present=" + (fPTModel != null) + ", rowId=" + (fPTModel != null ? new Long(fPTModel.getId()) : "n/a"));
        return firstInternal;
    }

    /* JADX INFO: renamed from: w */
    public boolean m287w(C1433h0 c1433h0, boolean z9) {
        boolean zContains = ((C1419c2) ((C0080h) this.f202b).f203c).contains(c1433h0);
        if (z9) {
            return zContains;
        }
        return zContains || ((C1419c2) ((C0080h) this.f203c).f203c).contains(c1433h0);
    }

    /* JADX INFO: renamed from: x */
    public boolean m288x(C5342k c5342k) {
        boolean zContainsKey;
        synchronized (this.f203c) {
            zContainsKey = ((C0002b) this.f202b).f3a.containsKey(c5342k);
        }
        return zContainsKey;
    }

    /* JADX INFO: renamed from: z */
    public void m289z() {
        try {
            C4610v c4610v = (C4610v) this.f203c;
            InterfaceC4584i interfaceC4584i = c4610v.f22715v;
            BinderC4591l0 binderC4591l0 = c4610v.f22696c;
            C4580g c4580g = (C4580g) interfaceC4584i;
            c4580g.getClass();
            Parcel parcelObtain = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                parcelObtain.writeStrongInterface(binderC4591l0);
                c4580g.f22557g.transact(3045, parcelObtain, null, 1);
            } finally {
                parcelObtain.recycle();
            }
        } catch (RemoteException unused) {
            AbstractC3927a.m11358i("MCImplBase", "Error in sending flushCommandQueue");
        }
    }

    public /* synthetic */ C0080h(int i11, Object obj, Object obj2, boolean z9) {
        this.f201a = i11;
        this.f203c = obj;
        this.f202b = obj2;
    }

    public C0080h(InterfaceC4168b interfaceC4168b) {
        this.f201a = 21;
        this.f202b = interfaceC4168b;
    }

    public C0080h(FPTDao fptDao, AppDatabase appDatabase) {
        this.f201a = 16;
        AbstractC6405j.m14278f(fptDao, "fptDao");
        AbstractC6405j.m14278f(appDatabase, "appDatabase");
        this.f202b = fptDao;
        this.f203c = appDatabase;
    }

    public C0080h(String str, C0186b c0186b, C7539a c7539a) {
        this.f201a = 22;
        this.f203c = str;
        this.f202b = c0186b;
    }

    public C0080h(Context context) {
        this.f201a = 8;
        C1143a c1143a = new C1143a(context, "SamsungAnalytics.db", null, 1);
        this.f203c = new LinkedBlockingQueue();
        this.f202b = c1143a;
        c1143a.getWritableDatabase().execSQL("CREATE TABLE IF NOT EXISTS logs_v2 (_id INTEGER PRIMARY KEY AUTOINCREMENT, timestamp INTEGER, logtype TEXT, data TEXT)");
        c1143a.getWritableDatabase().delete("logs_v2", "timestamp <= 5", null);
    }

    public C0080h(C1433h0 c1433h0, InterfaceC0035i0 interfaceC0035i0) {
        this.f201a = 12;
        this.f202b = c1433h0;
        this.f203c = C9629d.m18748F(interfaceC0035i0, C9664o0.f39924f);
    }

    public C0080h(int i11) {
        this.f201a = i11;
        switch (i11) {
            case 11:
                this.f202b = new C0080h(10);
                this.f203c = new C0080h(10);
                break;
            case 14:
                this.f202b = new C10629d(new C1433h0[16]);
                break;
            case 17:
                this.f202b = new C10629d(new Reference[16]);
                this.f203c = new ReferenceQueue();
                break;
            case 25:
                break;
            default:
                this.f202b = AbstractC11248pe.m20528a(EnumC6861j.NONE, C1435i.f5783d);
                this.f203c = new C1419c2(new C1458p1(1));
                break;
        }
    }

    public C0080h(C6407l c6407l, C1218h c1218h) {
        this.f201a = 9;
        this.f202b = c6407l;
        this.f203c = c1218h;
        if (c1218h.f5115b != 1 || c1218h.f5116c != 1) {
            throw new IllegalArgumentException(AbstractC0073a.m160l("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c1218h, " was passed").toString());
        }
    }

    public C0080h(C0081i c0081i) {
        this.f201a = 0;
        this.f203c = c0081i;
    }

    public C0080h(String str, EnumC3990a enumC3990a) {
        this.f201a = 20;
        System.currentTimeMillis();
        this.f202b = str;
        this.f203c = enumC3990a;
    }

    public C0080h(C0131g processor, C0726b0 workTaskExecutor) {
        this.f201a = 4;
        AbstractC6405j.m14278f(processor, "processor");
        AbstractC6405j.m14278f(workTaskExecutor, "workTaskExecutor");
        this.f202b = processor;
        this.f203c = workTaskExecutor;
    }

    public C0080h(RoomConnectionManager roomConnectionManager, SQLiteDriver actual) {
        this.f201a = 5;
        AbstractC6405j.m14278f(actual, "actual");
        this.f203c = roomConnectionManager;
        this.f202b = actual;
    }

    public C0080h(C0002b c0002b) {
        this.f201a = 3;
        this.f202b = c0002b;
        this.f203c = new Object();
    }

    public C0080h(Map map) {
        this.f201a = 23;
        this.f202b = map;
        this.f203c = new C6452l("Java nullability annotation states").m14339c(new C4075x(3, this));
    }

    public C0080h(WindowInsetsAnimation.Bounds bounds) {
        this.f201a = 19;
        this.f202b = C7141d.m15478c(bounds.getLowerBound());
        this.f203c = C7141d.m15478c(bounds.getUpperBound());
    }

    public C0080h(View view) {
        this.f201a = 18;
        this.f203c = new LinkedList();
        this.f202b = view;
    }

    public C0080h(String name, int i11) {
        this.f201a = i11;
        switch (i11) {
            case 28:
                this.f202b = name;
                this.f203c = null;
                break;
            default:
                AbstractC6405j.m14278f(name, "name");
                this.f202b = name;
                this.f203c = new ArrayList(0);
                InterfaceC3574k.f19404a.getClass();
                List listM10787a = C3573j.m10787a();
                new ArrayList();
                Iterator it = listM10787a.iterator();
                while (it.hasNext()) {
                    ((InterfaceC3574k) it.next()).getClass();
                }
                break;
        }
    }

    public C0080h(String str, Class cls, Class cls2) {
        this.f201a = 15;
        C0138j0 c0138j0 = new C0138j0(str, cls, cls2);
        this.f202b = ((Method) c0138j0.f387d).getReturnType();
        this.f203c = c0138j0;
    }

    public C0080h(C4610v c4610v, Looper looper) {
        this.f201a = 27;
        this.f203c = c4610v;
        this.f202b = new Handler(looper, new C3928b(1, this));
    }
}
