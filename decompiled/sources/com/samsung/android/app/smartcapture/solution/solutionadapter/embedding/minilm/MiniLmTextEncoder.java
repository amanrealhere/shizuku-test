package com.samsung.android.app.smartcapture.solution.solutionadapter.embedding.minilm;

import android.content.ContentProviderClient;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.SharedMemory;
import android.system.ErrnoException;
import android.util.Log;
import com.samsung.android.app.smartcapture.solution.solutionadapter.embedding.encoder.TextEncoder;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6864m;
import p474u9.AbstractC10177l0;
import p522w9.AbstractC11267qe;
import p578y9.AbstractC12489ke;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/embedding/minilm/MiniLmTextEncoder;", "Lcom/samsung/android/app/smartcapture/solution/solutionadapter/embedding/encoder/TextEncoder;", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class MiniLmTextEncoder implements TextEncoder {

    /* JADX INFO: renamed from: a */
    public final Uri f17054a;

    /* JADX INFO: renamed from: b */
    public final String f17055b;

    /* JADX INFO: renamed from: c */
    public final Context f17056c;

    public MiniLmTextEncoder(Context context) {
        AbstractC6405j.m14278f(context, "context");
        this.f17054a = Uri.parse("content://com.samsung.android.ssco.models");
        this.f17055b = "GET_RAW_EMBEDDING";
        this.f17056c = context;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.embedding.encoder.TextEncoder
    /* JADX INFO: renamed from: a */
    public final List mo8093a(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(mo8094b((String) it.next()));
        }
        return arrayList2;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.embedding.encoder.TextEncoder
    /* JADX INFO: renamed from: b */
    public final float[] mo8094b(String text) throws ErrnoException {
        Object objM20541a;
        AbstractC6405j.m14278f(text, "text");
        long jCurrentTimeMillis = System.currentTimeMillis();
        SharedMemory sharedMemoryCreate = SharedMemory.create("raw_emb_buffer", 786432);
        AbstractC6405j.m14277e(sharedMemoryCreate, "create(...)");
        Bundle bundle = new Bundle(2);
        bundle.putParcelable("embedding_buffer", sharedMemoryCreate);
        bundle.putString("text", text);
        Log.d("MiniLmTextEncoder", "trigger request");
        Uri SSCO_URI = this.f17054a;
        AbstractC6405j.m14277e(SSCO_URI, "SSCO_URI");
        String method = this.f17055b;
        AbstractC6405j.m14278f(method, "method");
        try {
            ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = this.f17056c.getContentResolver().acquireUnstableContentProviderClient(SSCO_URI);
            if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                try {
                    objM20541a = contentProviderClientAcquireUnstableContentProviderClient.call(method, null, bundle);
                    AbstractC12489ke.m21999a(contentProviderClientAcquireUnstableContentProviderClient, null);
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        AbstractC12489ke.m21999a(contentProviderClientAcquireUnstableContentProviderClient, th2);
                        throw th3;
                    }
                }
            } else {
                objM20541a = null;
            }
        } catch (Throwable th4) {
            objM20541a = AbstractC11267qe.m20541a(th4);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a != null) {
            AbstractC10177l0.m19457w("sendCommand: ", "MiniLmTextEncoder", thM14262a);
        }
        Bundle bundle2 = (Bundle) (objM20541a instanceof C6864m ? null : objM20541a);
        if (bundle2 == null) {
            Log.e("MiniLmTextEncoder", "testApi: result error");
            sharedMemoryCreate.close();
            return new float[0];
        }
        Log.i("MiniLmTextEncoder", "result:: " + bundle2.getBoolean("is_success"));
        ByteBuffer byteBufferMapReadOnly = sharedMemoryCreate.mapReadOnly();
        AbstractC6405j.m14277e(byteBufferMapReadOnly, "mapReadOnly(...)");
        byteBufferMapReadOnly.order(ByteOrder.nativeOrder());
        float[] fArr = new float[196608];
        byteBufferMapReadOnly.asFloatBuffer().get(fArr);
        SharedMemory.unmap(byteBufferMapReadOnly);
        sharedMemoryCreate.close();
        Log.d("MiniLmTextEncoder", "minilm base execution time: " + (System.currentTimeMillis() - jCurrentTimeMillis));
        return fArr;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.embedding.encoder.TextEncoder
    public final void close() {
    }
}
