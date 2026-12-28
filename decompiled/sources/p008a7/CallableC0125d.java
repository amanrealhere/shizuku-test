package p008a7;

import androidx.work.impl.WorkDatabase;
import com.samsung.android.sdk.scs.p071ai.text.category.DocumentCategoryClassifier;
import com.samsung.android.sdk.scs.p071ai.text.entity.BasicEntityExtractor;
import com.samsung.android.sdk.scs.p071ai.text.phrase.KeyPhraseExtractor;
import com.samsung.android.sdk.scs.p071ai.text.reminder.ReminderEntityExtractor;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.AbstractC6405j;
import p187h7.C5351t;
import p187h7.C5356y;
import p474u9.AbstractC10319z;

/* JADX INFO: renamed from: a7.d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CallableC0125d implements Callable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f336a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f337b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f338c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f339d;

    public /* synthetic */ CallableC0125d(int i11, Object obj, Object obj2, String str) {
        this.f336a = i11;
        this.f338c = obj;
        this.f337b = str;
        this.f339d = obj2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f336a) {
            case 0:
                C0131g c0131g = (C0131g) this.f338c;
                ArrayList arrayList = (ArrayList) this.f339d;
                WorkDatabase workDatabase = c0131g.f357e;
                C5356y c5356yMo2144i = workDatabase.mo2144i();
                c5356yMo2144i.getClass();
                String id2 = this.f337b;
                AbstractC6405j.m14278f(id2, "id");
                arrayList.addAll((List) AbstractC10319z.m19575c(c5356yMo2144i.f24808a, true, false, new C5351t(id2, 5)));
                return workDatabase.mo2143h().m12828e(id2);
            case 1:
                return ((DocumentCategoryClassifier) this.f338c).lambda$classifySynchronously$2(this.f337b, (DocumentCategoryClassifier.ClassifyOptions) this.f339d);
            case 2:
                return ((DocumentCategoryClassifier) this.f338c).lambda$getCategoryInfo$1((DocumentCategoryClassifier.RequestType) this.f339d, this.f337b);
            case 3:
                return ((KeyPhraseExtractor) this.f338c).lambda$isSupported$0((KeyPhraseExtractor.RequestType) this.f339d, this.f337b);
            case 4:
                return ((ReminderEntityExtractor) this.f338c).lambda$requestExtract$1(this.f337b, (String) this.f339d);
            default:
                return ((BasicEntityExtractor) this.f338c).lambda$isSupported$0(this.f337b, (String) this.f339d);
        }
    }

    public /* synthetic */ CallableC0125d(Object obj, Serializable serializable, String str, int i11) {
        this.f336a = i11;
        this.f338c = obj;
        this.f339d = serializable;
        this.f337b = str;
    }
}
