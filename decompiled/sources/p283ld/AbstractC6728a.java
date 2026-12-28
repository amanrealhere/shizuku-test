package p283ld;

import androidx.fragment.app.C0436e0;
import aq.AbstractC0727c;
import com.sec.spac.core.domain.model.ContentType;
import com.sec.spac.core.domain.model.Message;
import com.sec.spac.core.domain.model.Role;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import mu.AbstractC7333p;
import mu.AbstractC7337t;
import p557xo.AbstractC12049m;
import p557xo.AbstractC12055s;
import p557xo.C12047k;
import p557xo.C12048l;
import p557xo.C12051o;
import p557xo.C12052p;
import p557xo.C12053q;
import p557xo.C12054r;
import p578y9.AbstractC12756zc;

/* JADX INFO: renamed from: ld.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6728a {
    /* JADX INFO: renamed from: a */
    public static ArrayList m14872a(ArrayList arrayList) {
        Role role;
        AbstractC12756zc abstractC12756zc;
        List<Pair> listM15779i;
        Pair pair;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            AbstractC12055s abstractC12055s = (AbstractC12055s) it.next();
            int i11 = AbstractC0727c.f3523a[abstractC12055s.mo21478a().ordinal()];
            if (i11 == 1) {
                role = Role.SYSTEM;
            } else if (i11 == 2) {
                role = Role.USER;
            } else if (i11 == 3) {
                role = Role.ASSISTANT;
            } else if (i11 == 4) {
                role = Role.DEVELOPER;
            } else {
                if (i11 != 5) {
                    throw new C0436e0(7);
                }
                role = Role.TOOL;
            }
            if (abstractC12055s instanceof C12053q) {
                abstractC12756zc = ((C12053q) abstractC12055s).f45897a;
            } else {
                if (!(abstractC12055s instanceof C12054r)) {
                    throw new C0436e0(7);
                }
                abstractC12756zc = ((C12054r) abstractC12055s).f45899a;
            }
            if (abstractC12756zc instanceof C12052p) {
                listM15779i = AbstractC7333p.m15779i(new Pair("", ContentType.TEXT));
            } else {
                if (!(abstractC12756zc instanceof C12051o)) {
                    throw new C0436e0(7);
                }
                List<AbstractC12049m> list = ((C12051o) abstractC12756zc).f45896a;
                ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(list, 10));
                for (AbstractC12049m abstractC12049m : list) {
                    if (abstractC12049m instanceof C12048l) {
                        pair = new Pair(((C12048l) abstractC12049m).f45888a, ContentType.TEXT);
                    } else {
                        if (!(abstractC12049m instanceof C12047k)) {
                            throw new C0436e0(7);
                        }
                        pair = new Pair(((C12047k) abstractC12049m).f45887a, ContentType.IMAGE);
                    }
                    arrayList3.add(pair);
                }
                listM15779i = arrayList3;
            }
            ArrayList arrayList4 = new ArrayList(AbstractC7333p.m15774d(listM15779i, 10));
            for (Pair pair2 : listM15779i) {
                arrayList4.add(new Message(role, (String) pair2.f28131a, (ContentType) pair2.f28132b));
            }
            AbstractC7337t.m15788r(arrayList2, arrayList4);
        }
        return arrayList2;
    }
}
