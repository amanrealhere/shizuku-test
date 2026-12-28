package p566xx;

import java.util.List;
import java.util.regex.Matcher;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7323g0;
import p200hv.C5479h;
import p522w9.AbstractC11346v1;

/* JADX INFO: renamed from: xx.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C12161k implements InterfaceC12160j {

    /* JADX INFO: renamed from: a */
    public final Matcher f46116a;

    /* JADX INFO: renamed from: b */
    public final CharSequence f46117b;

    /* JADX INFO: renamed from: c */
    public C7323g0 f46118c;

    public C12161k(Matcher matcher, CharSequence input) {
        AbstractC6405j.m14278f(input, "input");
        this.f46116a = matcher;
        this.f46117b = input;
    }

    /* JADX INFO: renamed from: a */
    public final List m21635a() {
        if (this.f46118c == null) {
            this.f46118c = new C7323g0(this);
        }
        C7323g0 c7323g0 = this.f46118c;
        AbstractC6405j.m14275c(c7323g0);
        return c7323g0;
    }

    /* JADX INFO: renamed from: b */
    public final C5479h m21636b() {
        Matcher matcher = this.f46116a;
        return AbstractC11346v1.m20600g(matcher.start(), matcher.end());
    }

    /* JADX INFO: renamed from: c */
    public final String m21637c() {
        String strGroup = this.f46116a.group();
        AbstractC6405j.m14277e(strGroup, "group(...)");
        return strGroup;
    }

    /* JADX INFO: renamed from: d */
    public final C12161k m21638d() {
        Matcher matcher = this.f46116a;
        int iEnd = matcher.end() + (matcher.end() == matcher.start() ? 1 : 0);
        CharSequence charSequence = this.f46117b;
        if (iEnd > charSequence.length()) {
            return null;
        }
        Matcher matcher2 = matcher.pattern().matcher(charSequence);
        AbstractC6405j.m14277e(matcher2, "matcher(...)");
        if (matcher2.find(iEnd)) {
            return new C12161k(matcher2, charSequence);
        }
        return null;
    }
}
