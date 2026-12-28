package p463ty;

import com.samsung.android.ocr.AbstractC2834b;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import kotlin.jvm.internal.C6417v;
import mu.AbstractC7313b0;
import mu.AbstractC7325h0;
import mu.C7341x;
import p015ak.C0270e;
import p359ow.C8055d;
import p409qy.InterfaceC8731a;
import p434ry.AbstractC9354z0;
import py.AbstractC8351d;
import py.InterfaceC8354g;
import sy.AbstractC9564c;
import sy.AbstractC9575m;
import sy.C9572j;
import sy.C9586x;

/* JADX INFO: renamed from: ty.o */
/* JADX INFO: loaded from: classes2.dex */
public class C9916o extends AbstractC9901a {

    /* JADX INFO: renamed from: f */
    public final C9586x f40589f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC8354g f40590g;

    /* JADX INFO: renamed from: h */
    public int f40591h;

    /* JADX INFO: renamed from: i */
    public boolean f40592i;

    public /* synthetic */ C9916o(AbstractC9564c abstractC9564c, C9586x c9586x, String str, int i11) {
        this(abstractC9564c, c9586x, (i11 & 4) != 0 ? null : str, (InterfaceC8354g) null);
    }

    @Override // p409qy.InterfaceC8731a
    /* JADX INFO: renamed from: B */
    public int mo17878B(InterfaceC8354g descriptor) {
        AbstractC6405j.m14278f(descriptor, "descriptor");
        while (this.f40591h < descriptor.mo17476j()) {
            int i11 = this.f40591h;
            this.f40591h = i11 + 1;
            String strM19151R = m19151R(descriptor, i11);
            int i12 = this.f40591h - 1;
            this.f40592i = false;
            if (!mo19152S().containsKey(strM19151R)) {
                boolean z9 = (this.f40571c.f39264a.f39291e || descriptor.mo17480n(i12) || !descriptor.mo17479m(i12).mo17474h()) ? false : true;
                this.f40592i = z9;
                if (z9) {
                }
            }
            this.f40573e.getClass();
            return i12;
        }
        return -1;
    }

    @Override // p463ty.AbstractC9901a
    /* JADX INFO: renamed from: E */
    public AbstractC9575m mo19138E(String tag) {
        AbstractC6405j.m14278f(tag, "tag");
        return (AbstractC9575m) AbstractC7313b0.m15637d(tag, mo19152S());
    }

    @Override // p463ty.AbstractC9901a
    /* JADX INFO: renamed from: Q */
    public String mo19150Q(InterfaceC8354g descriptor, int i11) {
        Object next;
        AbstractC6405j.m14278f(descriptor, "descriptor");
        AbstractC9564c abstractC9564c = this.f40571c;
        AbstractC9913l.m19171m(descriptor, abstractC9564c);
        String strMo17477k = descriptor.mo17477k(i11);
        if (this.f40573e.f39295i && !mo19152S().f39309a.keySet().contains(strMo17477k)) {
            AbstractC6405j.m14278f(abstractC9564c, "<this>");
            C8055d c8055d = abstractC9564c.f39266c;
            C0270e c0270e = new C0270e(23, descriptor, abstractC9564c);
            c8055d.getClass();
            C9914m c9914m = AbstractC9913l.f40586a;
            Object objM17142o = c8055d.m17142o(descriptor, c9914m);
            if (objM17142o == null) {
                objM17142o = c0270e.invoke();
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) c8055d.f34114a;
                Object concurrentHashMap2 = concurrentHashMap.get(descriptor);
                if (concurrentHashMap2 == null) {
                    concurrentHashMap2 = new ConcurrentHashMap(2);
                    concurrentHashMap.put(descriptor, concurrentHashMap2);
                }
                ((Map) concurrentHashMap2).put(c9914m, objM17142o);
            }
            Map map = (Map) objM17142o;
            Iterator it = mo19152S().f39309a.keySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                Integer num = (Integer) map.get((String) next);
                if (num != null && num.intValue() == i11) {
                    break;
                }
            }
            String str = (String) next;
            if (str != null) {
                return str;
            }
        }
        return strMo17477k;
    }

    @Override // p463ty.AbstractC9901a
    /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
    public C9586x mo19152S() {
        return this.f40589f;
    }

    @Override // p463ty.AbstractC9901a, p409qy.InterfaceC8733c
    /* JADX INFO: renamed from: b */
    public final InterfaceC8731a mo17909b(InterfaceC8354g descriptor) {
        AbstractC6405j.m14278f(descriptor, "descriptor");
        InterfaceC8354g interfaceC8354g = this.f40590g;
        if (descriptor != interfaceC8354g) {
            return super.mo17909b(descriptor);
        }
        AbstractC9575m abstractC9575mM19139F = m19139F();
        String strMo17473g = interfaceC8354g.mo17473g();
        if (abstractC9575mM19139F instanceof C9586x) {
            String str = this.f40572d;
            return new C9916o(this.f40571c, (C9586x) abstractC9575mM19139F, str, interfaceC8354g);
        }
        StringBuilder sb2 = new StringBuilder("Expected ");
        C6417v c6417v = AbstractC6416u.f28156a;
        sb2.append(c6417v.mo14287b(C9586x.class).mo14268k());
        sb2.append(", but had ");
        sb2.append(c6417v.mo14287b(abstractC9575mM19139F.getClass()).mo14268k());
        sb2.append(" as the serialized body of ");
        sb2.append(strMo17473g);
        sb2.append(" at element: ");
        sb2.append(m19154U());
        throw AbstractC9913l.m19161c(-1, abstractC9575mM19139F.toString(), sb2.toString());
    }

    @Override // p463ty.AbstractC9901a, p409qy.InterfaceC8731a
    /* JADX INFO: renamed from: c */
    public void mo17881c(InterfaceC8354g descriptor) {
        Set setM15657e;
        AbstractC6405j.m14278f(descriptor, "descriptor");
        C9572j c9572j = this.f40573e;
        if (c9572j.f39288b || (descriptor.mo17472f() instanceof AbstractC8351d)) {
            return;
        }
        AbstractC9564c abstractC9564c = this.f40571c;
        AbstractC9913l.m19171m(descriptor, abstractC9564c);
        if (c9572j.f39295i) {
            Set setM18515b = AbstractC9354z0.m18515b(descriptor);
            AbstractC6405j.m14278f(abstractC9564c, "<this>");
            Map map = (Map) abstractC9564c.f39266c.m17142o(descriptor, AbstractC9913l.f40586a);
            Set setKeySet = map != null ? map.keySet() : null;
            if (setKeySet == null) {
                setKeySet = C7341x.f30923a;
            }
            setM15657e = AbstractC7325h0.m15657e(setM18515b, setKeySet);
        } else {
            setM15657e = AbstractC9354z0.m18515b(descriptor);
        }
        for (String key : mo19152S().f39309a.keySet()) {
            if (!setM15657e.contains(key) && !AbstractC6405j.m14274b(key, this.f40572d)) {
                String input = mo19152S().toString();
                AbstractC6405j.m14278f(key, "key");
                AbstractC6405j.m14278f(input, "input");
                StringBuilder sbM8501r = AbstractC2834b.m8501r("Encountered an unknown key '", key, "'.\nUse 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.\nCurrent input: ");
                sbM8501r.append((Object) AbstractC9913l.m19170l(input, -1));
                throw AbstractC9913l.m19162d(-1, sbM8501r.toString());
            }
        }
    }

    @Override // p463ty.AbstractC9901a, p409qy.InterfaceC8733c
    /* JADX INFO: renamed from: q */
    public final boolean mo17916q() {
        return !this.f40592i && super.mo17916q();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9916o(AbstractC9564c json, C9586x c9586x, String str, InterfaceC8354g interfaceC8354g) {
        super(json, str);
        AbstractC6405j.m14278f(json, "json");
        this.f40589f = c9586x;
        this.f40590g = interfaceC8354g;
    }
}
