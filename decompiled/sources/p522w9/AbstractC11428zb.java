package p522w9;

import androidx.fragment.app.C0436e0;
import com.samsung.android.p064ia.support.C2740a;
import im.C5685a;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import mu.AbstractC7313b0;
import mu.AbstractC7333p;
import p557xo.AbstractC12049m;
import p557xo.C12047k;
import p557xo.C12048l;
import p557xo.C12051o;
import p557xo.C12052p;
import p578y9.AbstractC12756zc;

/* JADX INFO: renamed from: w9.zb */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11428zb {
    /* JADX INFO: renamed from: a */
    public static Serializable m20688a(AbstractC12756zc abstractC12756zc) {
        LinkedHashMap linkedHashMapM15639f;
        if (abstractC12756zc instanceof C12052p) {
            return "";
        }
        if (!(abstractC12756zc instanceof C12051o)) {
            throw new C0436e0(7);
        }
        List<AbstractC12049m> list = ((C12051o) abstractC12756zc).f45896a;
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(list, 10));
        for (AbstractC12049m abstractC12049m : list) {
            if (abstractC12049m instanceof C12048l) {
                linkedHashMapM15639f = AbstractC7313b0.m15639f(new Pair("type", "text"), new Pair("text", ((C12048l) abstractC12049m).f45888a));
            } else {
                if (!(abstractC12049m instanceof C12047k)) {
                    throw new C0436e0(7);
                }
                linkedHashMapM15639f = AbstractC7313b0.m15639f(new Pair("type", "image_url"), new Pair("url", ((C12047k) abstractC12049m).f45887a), new Pair("detail", "high"));
                linkedHashMapM15639f.entrySet().removeIf(new C2740a(9, new C5685a(12)));
            }
            arrayList.add(linkedHashMapM15639f);
        }
        return arrayList;
    }
}
