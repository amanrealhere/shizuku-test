package com.sec.spac.core.data.local.p075db.dao;

import androidx.sqlite.SQLiteConnection;
import com.samsung.android.app.smartcapture.solution.solutionadapter.text.MlkitTextExtractor;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: com.sec.spac.core.data.local.db.dao.x */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3363x implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18928a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f18929b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f18930c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f18931d;

    public /* synthetic */ C3363x(Object obj, Object obj2, long j11, int i11) {
        this.f18928a = i11;
        this.f18930c = obj;
        this.f18931d = obj2;
        this.f18929b = j11;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f18928a) {
            case 0:
                return ((TiledLogTileCacheDao_Impl) this.f18930c).lambda$getTileAndTouch$0((String) this.f18931d, this.f18929b, (SQLiteConnection) obj);
            default:
                MlkitTextExtractor mlkitTextExtractor = (MlkitTextExtractor) this.f18930c;
                MlkitTextExtractor.TextRecognizerType textRecognizerType = (MlkitTextExtractor.TextRecognizerType) this.f18931d;
                mlkitTextExtractor.f17596a.mo6511c("[" + textRecognizerType + "] success! elapsed - " + (System.currentTimeMillis() - this.f18929b) + " ms", new Object[0]);
                return Unit.f28134a;
        }
    }
}
