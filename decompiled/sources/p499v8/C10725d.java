package p499v8;

import android.app.Activity;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.PersistableBundle;
import android.util.Base64;
import android.util.Log;
import androidx.collection.LongSparseArray;
import androidx.lifecycle.AbstractC0522b1;
import androidx.lifecycle.AbstractC0557q;
import androidx.lifecycle.AbstractC0568v0;
import androidx.lifecycle.C0534f1;
import androidx.lifecycle.C0574y0;
import androidx.lifecycle.InterfaceC0528d1;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.samsung.android.settings.search.provider.SearchIndexablesContract;
import com.samsung.context.sdk.samsunganalytics.internal.sender.C3295d;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;
import java.util.zip.Adler32;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.reflect.KClass;
import md.C7247b;
import mo.InterfaceC7289a;
import mu.AbstractC7329l;
import no.C7570a;
import no.InterfaceC7572c;
import p001a0.AbstractC0001a;
import p003a2.InterfaceC0052r;
import p048c8.C1586j;
import p085d6.C3939e;
import p135f1.AbstractC4518k;
import p143f9.C4678k;
import p227iz.C5909j;
import p319n8.C7514b;
import p319n8.EnumC7515c;
import p328nw.C7667f;
import p334o2.C7783n;
import p359ow.C8055d;
import p389q8.C8540a;
import p389q8.C8541b;
import p389q8.C8544e;
import p471u6.C10044i;
import p474u9.AbstractC10217o7;
import p476uc.InterfaceC10369d;
import p492v0.C10629d;
import p504vm.C10762a;
import p513vy.C10886y;
import p517w1.C10901f;
import p521w8.C10939a;
import p521w8.C10940b;
import p521w8.C10945g;
import p521w8.InterfaceC10941c;
import p521w8.InterfaceC10943e;
import p541x4.AbstractC11612b;
import p541x4.C11613c;
import p542x6.C11626j;
import p542x6.C11627k;
import p545x9.AbstractC11879s9;
import p545x9.C11701e;
import p574y4.C12268c;
import p576y7.C12289n;
import p578y9.AbstractC12670uf;
import p600z.AbstractC12934d0;
import p600z.AbstractC12945l;
import p600z.C12951r;
import p600z.C12955v;
import p608z8.AbstractC13069a;
import r50.C8886s;
import t00.C9699a;
import vc.InterfaceC10749a;

/* JADX INFO: renamed from: v8.d */
/* JADX INFO: loaded from: classes.dex */
public class C10725d implements InterfaceC10943e, InterfaceC10749a, InterfaceC7289a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f42838a;

    /* JADX INFO: renamed from: b */
    public Object f42839b;

    /* JADX INFO: renamed from: c */
    public Object f42840c;

    /* JADX INFO: renamed from: d */
    public Object f42841d;

    public /* synthetic */ C10725d(int i11, boolean z9) {
        this.f42838a = i11;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00b1  */
    /* JADX INFO: renamed from: a */
    public void m20061a(long j11, List list, boolean z9) {
        boolean z11;
        boolean z12;
        long j12;
        C10901f c10901f;
        Object objM22464b;
        C12955v c12955v;
        Object obj;
        C7783n c7783n = (C7783n) this.f42840c;
        C12951r c12951r = (C12951r) this.f42841d;
        c12951r.f47894e = 0;
        long[] jArr = c12951r.f47890a;
        char c11 = 7;
        if (jArr != AbstractC12934d0.f47848a) {
            AbstractC7329l.m15702s(jArr);
            long[] jArr2 = c12951r.f47890a;
            int i11 = c12951r.f47893d;
            int i12 = i11 >> 3;
            long j13 = 255 << ((i11 & 7) << 3);
            jArr2[i12] = (jArr2[i12] & (~j13)) | j13;
        }
        AbstractC7329l.m15700q(0, c12951r.f47893d, null, c12951r.f47892c);
        c12951r.f47895f = AbstractC12934d0.m22419a(c12951r.f47893d) - c12951r.f47894e;
        int size = list.size();
        boolean z13 = true;
        C7783n c7783n2 = c7783n;
        boolean z14 = true;
        for (int i13 = 0; i13 < size; i13++) {
            AbstractC4518k abstractC4518k = (AbstractC4518k) list.get(i13);
            if (z14) {
                C10629d c10629d = (C10629d) c7783n2.f32546a;
                int i14 = c10629d.f42457c;
                if (i14 <= 0) {
                    obj = null;
                    break;
                }
                Object[] objArr = c10629d.f42455a;
                int i15 = 0;
                while (true) {
                    obj = objArr[i15];
                    if (AbstractC6405j.m14274b(((C10901f) obj).f43459b, abstractC4518k)) {
                        break;
                    }
                    int i16 = i15 + 1;
                    if (i16 >= i14) {
                        obj = null;
                        break;
                    }
                    i15 = i16;
                }
                c10901f = (C10901f) obj;
                if (c10901f != null) {
                    c10901f.f43457H = true;
                    c10901f.f43460c.m316m(j11);
                    Object objM22464b2 = c12951r.m22464b(j11);
                    C12955v c12955v2 = objM22464b2;
                    if (objM22464b2 == null) {
                        C12955v c12955v3 = new C12955v();
                        c12951r.m22466d(j11, c12955v3);
                        c12955v2 = c12955v3;
                    }
                    c12955v2.m22480a(c10901f);
                } else {
                    z14 = false;
                    c10901f = new C10901f(abstractC4518k);
                    c10901f.f43460c.m316m(j11);
                    objM22464b = c12951r.m22464b(j11);
                    c12955v = objM22464b;
                    if (objM22464b == null) {
                        C12955v c12955v4 = new C12955v();
                        c12951r.m22466d(j11, c12955v4);
                        c12955v = c12955v4;
                    }
                    c12955v.m22480a(c10901f);
                    ((C10629d) c7783n2.f32546a).m19930b(c10901f);
                }
            } else {
                c10901f = new C10901f(abstractC4518k);
                c10901f.f43460c.m316m(j11);
                objM22464b = c12951r.m22464b(j11);
                c12955v = objM22464b;
                if (objM22464b == null) {
                    C12955v c12955v5 = new C12955v();
                    c12951r.m22466d(j11, c12955v5);
                    c12955v = c12955v5;
                }
                c12955v.m22480a(c10901f);
                ((C10629d) c7783n2.f32546a).m19930b(c10901f);
            }
            c7783n2 = c10901f;
        }
        if (!z9) {
            return;
        }
        long[] jArr3 = c12951r.f47891b;
        Object[] objArr2 = c12951r.f47892c;
        long[] jArr4 = c12951r.f47890a;
        int length = jArr4.length - 2;
        if (length < 0) {
            return;
        }
        int i17 = 0;
        while (true) {
            long j14 = jArr4[i17];
            if ((((~j14) << c11) & j14 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i18 = 8 - ((~(i17 - length)) >>> 31);
                int i19 = 0;
                while (i19 < i18) {
                    if ((j14 & 255) < 128) {
                        int i21 = (i17 << 3) + i19;
                        boolean z15 = z13;
                        j12 = j14;
                        long j15 = jArr3[i21];
                        C12955v c12955v6 = (C12955v) objArr2[i21];
                        C10629d c10629d2 = (C10629d) c7783n.f32546a;
                        int i22 = c10629d2.f42457c;
                        if (i22 > 0) {
                            Object[] objArr3 = c10629d2.f42455a;
                            int i23 = 0;
                            while (true) {
                                z12 = z15;
                                ((C10901f) objArr3[i23]).m20296S(j15, c12955v6);
                                int i24 = i23 + 1;
                                if (i24 >= i22) {
                                    break;
                                }
                                i23 = i24;
                                z15 = z12;
                            }
                        } else {
                            z12 = z15;
                        }
                    } else {
                        z12 = z13;
                        j12 = j14;
                    }
                    j14 = j12 >> 8;
                    i19++;
                    z13 = z12;
                }
                z11 = z13;
                if (i18 != 8) {
                    return;
                }
            } else {
                z11 = z13;
            }
            if (i17 == length) {
                return;
            }
            i17++;
            z13 = z11;
            c11 = 7;
        }
    }

    @Override // p521w8.InterfaceC10943e
    public Object apply(Object obj) {
        C10945g c10945g;
        String str;
        int i11;
        int i12;
        long jInsert;
        String str2 = "bytes";
        int i13 = 0;
        Object obj2 = null;
        int i14 = 1;
        switch (this.f42838a) {
            case 5:
                C10945g c10945g2 = (C10945g) this.f42839b;
                ArrayList arrayList = (ArrayList) this.f42840c;
                C8541b c8541b = (C8541b) this.f42841d;
                Cursor cursor = (Cursor) obj;
                C7514b c7514b = C10945g.f43588e;
                while (cursor.moveToNext()) {
                    long j11 = cursor.getLong(i13);
                    int i15 = cursor.getInt(7) != 0 ? i14 : i13;
                    C10762a c10762a = new C10762a(6);
                    c10762a.f42939s = new HashMap();
                    String string = cursor.getString(i14);
                    if (string == null) {
                        throw new NullPointerException("Null transportName");
                    }
                    c10762a.f42934b = string;
                    c10762a.f42937e = Long.valueOf(cursor.getLong(2));
                    c10762a.f42938f = Long.valueOf(cursor.getLong(3));
                    if (i15 != 0) {
                        String string2 = cursor.getString(4);
                        c10762a.f42936d = new C8544e(string2 == null ? C10945g.f43588e : new C7514b(string2), cursor.getBlob(5));
                        c10945g = c10945g2;
                        str = str2;
                        i11 = i13;
                        i12 = 6;
                    } else {
                        String string3 = cursor.getString(4);
                        C7514b c7514b2 = string3 == null ? C10945g.f43588e : new C7514b(string3);
                        Cursor cursorQuery = c10945g2.m20320a().query("event_payloads", new String[]{str2}, "event_id = ?", new String[]{String.valueOf(j11)}, null, null, "sequence_num");
                        try {
                            C7514b c7514b3 = C10945g.f43588e;
                            ArrayList arrayList2 = new ArrayList();
                            int length = i13;
                            while (cursorQuery.moveToNext()) {
                                byte[] blob = cursorQuery.getBlob(i13);
                                arrayList2.add(blob);
                                length += blob.length;
                            }
                            byte[] bArr = new byte[length];
                            int i16 = i13;
                            int length2 = i16;
                            while (i16 < arrayList2.size()) {
                                byte[] bArr2 = (byte[]) arrayList2.get(i16);
                                C10945g c10945g3 = c10945g2;
                                String str3 = str2;
                                System.arraycopy(bArr2, 0, bArr, length2, bArr2.length);
                                length2 += bArr2.length;
                                i16++;
                                c10945g2 = c10945g3;
                                str2 = str3;
                            }
                            c10945g = c10945g2;
                            str = str2;
                            i11 = 0;
                            cursorQuery.close();
                            c10762a.f42936d = new C8544e(c7514b2, bArr);
                            i12 = 6;
                        } catch (Throwable th2) {
                            cursorQuery.close();
                            throw th2;
                        }
                    }
                    if (!cursor.isNull(i12)) {
                        c10762a.f42935c = Integer.valueOf(cursor.getInt(i12));
                    }
                    arrayList.add(new C10940b(j11, c8541b, c10762a.m20103x()));
                    i13 = i11;
                    obj2 = obj2;
                    c10945g2 = c10945g;
                    str2 = str;
                    i14 = 1;
                }
                return obj2;
            default:
                C10945g c10945g4 = (C10945g) this.f42839b;
                C8541b c8541b2 = (C8541b) this.f42840c;
                C8540a c8540a = (C8540a) this.f42841d;
                C8544e c8544e = c8540a.f36124c;
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                C7514b c7514b4 = C10945g.f43588e;
                long jSimpleQueryForLong = c10945g4.m20320a().compileStatement("PRAGMA page_size").simpleQueryForLong() * c10945g4.m20320a().compileStatement("PRAGMA page_count").simpleQueryForLong();
                C10939a c10939a = c10945g4.f43592d;
                if (jSimpleQueryForLong >= c10939a.f43577a) {
                    return -1L;
                }
                Long lM20317d = C10945g.m20317d(sQLiteDatabase, c8541b2);
                if (lM20317d != null) {
                    jInsert = lM20317d.longValue();
                } else {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("backend_name", c8541b2.f36128a);
                    contentValues.put("priority", Integer.valueOf(AbstractC13069a.m22555a(c8541b2.f36130c)));
                    contentValues.put("next_request_ms", (Integer) 0);
                    byte[] bArr3 = c8541b2.f36129b;
                    if (bArr3 != null) {
                        contentValues.put("extras", Base64.encodeToString(bArr3, 0));
                    }
                    jInsert = sQLiteDatabase.insert("transport_contexts", null, contentValues);
                }
                int i17 = c10939a.f43581e;
                byte[] bArr4 = c8544e.f36137b;
                boolean z9 = bArr4.length <= i17;
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("context_id", Long.valueOf(jInsert));
                contentValues2.put("transport_name", c8540a.f36122a);
                contentValues2.put("timestamp_ms", Long.valueOf(c8540a.f36125d));
                contentValues2.put("uptime_ms", Long.valueOf(c8540a.f36126e));
                contentValues2.put("payload_encoding", c8544e.f36136a.f31382a);
                contentValues2.put("code", c8540a.f36123b);
                contentValues2.put("num_attempts", (Integer) 0);
                contentValues2.put("inline", Boolean.valueOf(z9));
                contentValues2.put(SearchIndexablesContract.RawData.PAYLOAD, z9 ? bArr4 : new byte[0]);
                long jInsert2 = sQLiteDatabase.insert("events", null, contentValues2);
                if (!z9) {
                    int iCeil = (int) Math.ceil(((double) bArr4.length) / ((double) i17));
                    while (i14 <= iCeil) {
                        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr4, (i14 - 1) * i17, Math.min(i14 * i17, bArr4.length));
                        ContentValues contentValues3 = new ContentValues();
                        contentValues3.put("event_id", Long.valueOf(jInsert2));
                        contentValues3.put("sequence_num", Integer.valueOf(i14));
                        contentValues3.put("bytes", bArrCopyOfRange);
                        sQLiteDatabase.insert("event_payloads", null, contentValues3);
                        i14++;
                    }
                }
                for (Map.Entry entry : Collections.unmodifiableMap(c8540a.f36127f).entrySet()) {
                    ContentValues contentValues4 = new ContentValues();
                    contentValues4.put("event_id", Long.valueOf(jInsert2));
                    contentValues4.put("name", (String) entry.getKey());
                    contentValues4.put("value", (String) entry.getValue());
                    sQLiteDatabase.insert("event_metadata", null, contentValues4);
                }
                return Long.valueOf(jInsert2);
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m20062b(C9699a c9699a, boolean z9) {
        boolean z11;
        boolean z12;
        C7783n c7783n = (C7783n) this.f42840c;
        boolean zMo16475k = c7783n.mo16475k((LongSparseArray) c9699a.f40026b, (InterfaceC0052r) this.f42839b, c9699a, z9);
        C10629d c10629d = (C10629d) c7783n.f32546a;
        if (zMo16475k) {
            int i11 = c10629d.f42457c;
            if (i11 > 0) {
                Object[] objArr = c10629d.f42455a;
                int i12 = 0;
                z11 = false;
                do {
                    z11 = ((C10901f) objArr[i12]).m20295R(c9699a, z9) || z11;
                    i12++;
                } while (i12 < i11);
            } else {
                z11 = false;
            }
            int i13 = c10629d.f42457c;
            if (i13 > 0) {
                Object[] objArr2 = c10629d.f42455a;
                int i14 = 0;
                z12 = false;
                do {
                    z12 = ((C10901f) objArr2[i14]).m20294Q(c9699a) || z12;
                    i14++;
                } while (i14 < i13);
            } else {
                z12 = false;
            }
            c7783n.mo16476l(c9699a);
            if (z12 || z11) {
                return true;
            }
        }
        return false;
    }

    @Override // mo.InterfaceC7289a
    /* JADX INFO: renamed from: c */
    public int mo430c() {
        return 0;
    }

    /* JADX INFO: renamed from: d */
    public AbstractC0522b1 m20063d(String key, KClass modelClass) {
        AbstractC0522b1 viewModel;
        InterfaceC0528d1 factory = (InterfaceC0528d1) this.f42840c;
        AbstractC6405j.m14278f(modelClass, "modelClass");
        AbstractC6405j.m14278f(key, "key");
        C0534f1 c0534f1 = (C0534f1) this.f42839b;
        c0534f1.getClass();
        LinkedHashMap linkedHashMap = c0534f1.f2147a;
        AbstractC0522b1 abstractC0522b1 = (AbstractC0522b1) linkedHashMap.get(key);
        if (modelClass.mo14270n(abstractC0522b1)) {
            if (factory instanceof C0574y0) {
                C0574y0 c0574y0 = (C0574y0) factory;
                AbstractC6405j.m14275c(abstractC0522b1);
                c0574y0.getClass();
                AbstractC0557q abstractC0557q = c0574y0.f2228d;
                if (abstractC0557q != null) {
                    C3939e c3939e = c0574y0.f2229e;
                    AbstractC6405j.m14275c(c3939e);
                    AbstractC0568v0.m1516a(abstractC0522b1, c3939e, abstractC0557q);
                }
            }
            AbstractC6405j.m14276d(abstractC0522b1, "null cannot be cast to non-null type T of androidx.lifecycle.viewmodel.ViewModelProviderImpl.getViewModel");
            return abstractC0522b1;
        }
        C11613c c11613c = new C11613c((AbstractC11612b) this.f42841d);
        c11613c.f44981a.put(C12268c.f46492a, key);
        AbstractC6405j.m14278f(factory, "factory");
        try {
            try {
                viewModel = factory.mo1497b(modelClass, c11613c);
            } catch (AbstractMethodError unused) {
                viewModel = factory.mo1491c(AbstractC12670uf.m22192b(modelClass), c11613c);
            }
        } catch (AbstractMethodError unused2) {
            viewModel = factory.mo1337a(AbstractC12670uf.m22192b(modelClass));
        }
        AbstractC6405j.m14278f(viewModel, "viewModel");
        AbstractC0522b1 abstractC0522b2 = (AbstractC0522b1) linkedHashMap.put(key, viewModel);
        if (abstractC0522b2 != null) {
            abstractC0522b2.m1489b();
        }
        return viewModel;
    }

    @Override // vc.InterfaceC10749a
    /* JADX INFO: renamed from: e */
    public /* bridge */ /* synthetic */ InterfaceC10749a mo15555e(Class cls, InterfaceC10369d interfaceC10369d) {
        ((HashMap) this.f42839b).put(cls, interfaceC10369d);
        ((HashMap) this.f42840c).remove(cls);
        return this;
    }

    /* JADX INFO: renamed from: f */
    public void m20064f(Activity activity, C10044i c10044i) {
        WeakHashMap weakHashMap = (WeakHashMap) this.f42841d;
        AbstractC6405j.m14278f(activity, "activity");
        ReentrantLock reentrantLock = (ReentrantLock) this.f42840c;
        reentrantLock.lock();
        try {
            if (c10044i.equals((C10044i) weakHashMap.get(activity))) {
                reentrantLock.unlock();
                return;
            }
            reentrantLock.unlock();
            for (C11626j c11626j : ((C11627k) ((C8886s) this.f42839b).f37036a).f45013b) {
                if (c11626j.f45007a.equals(activity)) {
                    c11626j.f45009c = c10044i;
                    c11626j.f45008b.accept(c10044i);
                }
            }
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: g */
    public void m20065g(C8541b c8541b, int i11, boolean z9) {
        C10723b c10723b = (C10723b) this.f42841d;
        Context context = (Context) this.f42839b;
        ComponentName componentName = new ComponentName(context, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        Adler32 adler32 = new Adler32();
        adler32.update(context.getPackageName().getBytes(Charset.forName("UTF-8")));
        String str = c8541b.f36128a;
        String str2 = c8541b.f36128a;
        adler32.update(str.getBytes(Charset.forName("UTF-8")));
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        EnumC7515c enumC7515c = c8541b.f36130c;
        adler32.update(byteBufferAllocate.putInt(AbstractC13069a.m22555a(enumC7515c)).array());
        byte[] bArr = c8541b.f36129b;
        if (bArr != null) {
            adler32.update(bArr);
        }
        int value = (int) adler32.getValue();
        if (!z9) {
            for (JobInfo jobInfo : jobScheduler.getAllPendingJobs()) {
                int i12 = jobInfo.getExtras().getInt("attemptNumber");
                if (jobInfo.getId() == value) {
                    if (i12 < i11) {
                        break;
                    }
                    AbstractC11879s9.m21257a("JobInfoScheduler", "Upload for context %s is already scheduled. Returning...", c8541b);
                    return;
                }
            }
        }
        Cursor cursorRawQuery = ((C10945g) ((InterfaceC10941c) this.f42840c)).m20320a().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{str2, String.valueOf(AbstractC13069a.m22555a(enumC7515c))});
        try {
            Long lValueOf = cursorRawQuery.moveToNext() ? Long.valueOf(cursorRawQuery.getLong(0)) : 0L;
            cursorRawQuery.close();
            long jLongValue = lValueOf.longValue();
            JobInfo.Builder builder = new JobInfo.Builder(value, componentName);
            builder.setMinimumLatency(c10723b.m20060a(enumC7515c, jLongValue, i11));
            Set set = ((C10724c) c10723b.f42834b.get(enumC7515c)).f42837c;
            if (set.contains(EnumC10726e.NETWORK_UNMETERED)) {
                builder.setRequiredNetworkType(2);
            } else {
                builder.setRequiredNetworkType(1);
            }
            if (set.contains(EnumC10726e.DEVICE_CHARGING)) {
                builder.setRequiresCharging(true);
            }
            if (set.contains(EnumC10726e.DEVICE_IDLE)) {
                builder.setRequiresDeviceIdle(true);
            }
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putInt("attemptNumber", i11);
            persistableBundle.putString("backendName", str2);
            persistableBundle.putInt("priority", AbstractC13069a.m22555a(enumC7515c));
            if (bArr != null) {
                persistableBundle.putString("extras", Base64.encodeToString(bArr, 0));
            }
            builder.setExtras(persistableBundle);
            Log.d("TransportRuntime.".concat("JobInfoScheduler"), String.format("Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", c8541b, Integer.valueOf(value), Long.valueOf(c10723b.m20060a(enumC7515c, jLongValue, i11)), lValueOf, Integer.valueOf(i11)));
            jobScheduler.schedule(builder.build());
        } catch (Throwable th2) {
            cursorRawQuery.close();
            throw th2;
        }
    }

    @Override // mo.InterfaceC7289a
    public void run() {
        C3295d c3295d = (C3295d) this.f42839b;
        C4678k c4678k = (C4678k) this.f42841d;
        try {
            InterfaceC7572c interfaceC7572c = (InterfaceC7572c) this.f42840c;
            c4678k.getClass();
            ((C7570a) interfaceC7572c).m16101w(c3295d.f18775b, c3295d.f18777d.m10008a(), c3295d.f18776c);
        } catch (Exception e2) {
            AbstractC10217o7.m19482h("failed to send log" + e2.getMessage());
        }
    }

    public String toString() {
        switch (this.f42838a) {
            case 2:
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append((String) this.f42839b);
                sb2.append('{');
                C10725d c10725d = (C10725d) ((C10725d) this.f42840c).f42841d;
                String str = "";
                while (c10725d != null) {
                    Object obj = c10725d.f42840c;
                    sb2.append(str);
                    String str2 = (String) c10725d.f42839b;
                    if (str2 != null) {
                        sb2.append(str2);
                        sb2.append('=');
                    }
                    if (obj == null || !obj.getClass().isArray()) {
                        sb2.append(obj);
                    } else {
                        String strDeepToString = Arrays.deepToString(new Object[]{obj});
                        sb2.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                    }
                    c10725d = (C10725d) c10725d.f42841d;
                    str = ArcCommonLog.TAG_COMMA;
                }
                sb2.append('}');
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ C10725d(Object obj, Object obj2, Object obj3, int i11) {
        this.f42838a = i11;
        this.f42839b = obj;
        this.f42840c = obj2;
        this.f42841d = obj3;
    }

    public /* synthetic */ C10725d(String str) {
        this.f42838a = 2;
        C10725d c10725d = new C10725d(1, false);
        this.f42840c = c10725d;
        this.f42841d = c10725d;
        this.f42839b = str;
    }

    public C10725d(List list) {
        this.f42838a = 12;
        this.f42841d = list;
        this.f42839b = new ArrayList(list.size());
        this.f42840c = new ArrayList(list.size());
        for (int i11 = 0; i11 < list.size(); i11++) {
            ((ArrayList) this.f42839b).add(new C12289n((List) ((C1586j) list.get(i11)).f6478b.f4851b));
            ((ArrayList) this.f42840c).add(((C1586j) list.get(i11)).f6479c.mo2684u0());
        }
    }

    public C10725d(C7667f c7667f, C8055d c8055d) {
        this.f42838a = 7;
        this.f42839b = c7667f;
        this.f42840c = c8055d;
        this.f42841d = new ConcurrentHashMap();
    }

    public C10725d(C0534f1 store, InterfaceC0528d1 factory, AbstractC11612b extras) {
        this.f42838a = 8;
        AbstractC6405j.m14278f(store, "store");
        AbstractC6405j.m14278f(factory, "factory");
        AbstractC6405j.m14278f(extras, "extras");
        this.f42839b = store;
        this.f42840c = factory;
        this.f42841d = extras;
    }

    public C10725d(InterfaceC0052r interfaceC0052r) {
        this.f42838a = 4;
        this.f42839b = interfaceC0052r;
        this.f42840c = new C7783n(20);
        C12951r c12951r = new C12951r();
        c12951r.f47890a = AbstractC12934d0.f47848a;
        c12951r.f47891b = AbstractC12945l.f47867a;
        c12951r.f47892c = AbstractC0001a.f2c;
        c12951r.m22465c(AbstractC12934d0.m22422d(10));
        this.f42841d = c12951r;
    }

    public C10725d(int i11) {
        this.f42838a = i11;
        switch (i11) {
            case 10:
                this.f42839b = new HashMap();
                this.f42840c = new HashMap();
                this.f42841d = C11701e.f45196c;
                break;
            case 14:
                List list = Collections.EMPTY_LIST;
                this.f42839b = list;
                this.f42840c = list;
                break;
            default:
                String string = UUID.randomUUID().toString();
                AbstractC6405j.m14277e(string, "randomUUID().toString()");
                C5909j c5909j = C5909j.f26513d;
                this.f42839b = C7247b.m15586B(string);
                this.f42840c = C10886y.f43350e;
                this.f42841d = new ArrayList();
                break;
        }
    }

    public C10725d(C8886s c8886s) {
        this.f42838a = 9;
        this.f42839b = c8886s;
        this.f42840c = new ReentrantLock();
        this.f42841d = new WeakHashMap();
    }
}
