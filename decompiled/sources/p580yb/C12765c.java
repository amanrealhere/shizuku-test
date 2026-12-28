package p580yb;

import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p523wb.AbstractC11434a;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: yb.c */
/* JADX INFO: loaded from: classes.dex */
public final class C12765c extends AbstractC11434a {

    /* JADX INFO: renamed from: a */
    public final String f47211a;

    /* JADX INFO: renamed from: b */
    public final String f47212b;

    /* JADX INFO: renamed from: c */
    public final String f47213c;

    /* JADX INFO: renamed from: d */
    public final String f47214d;

    public C12765c(Map map) {
        if (!map.containsKey("regional_cred_verification_url")) {
            throw new IllegalArgumentException("A regional_cred_verification_url representing the GetCallerIdentity action URL must be specified.");
        }
        Matcher matcher = Pattern.compile("(aws)([\\d]+)").matcher((String) map.get("environment_id"));
        if (!matcher.matches()) {
            throw new IllegalArgumentException("Invalid AWS environment ID.");
        }
        int i11 = Integer.parseInt(matcher.group(2));
        if (i11 != 1) {
            throw new IllegalArgumentException(AbstractC8471a.m17546g(i11, "AWS version ", " is not supported in the current build."));
        }
        this.f47211a = (String) map.get("region_url");
        this.f47212b = (String) map.get("url");
        this.f47213c = (String) map.get("regional_cred_verification_url");
        if (map.containsKey("imdsv2_session_token_url")) {
            this.f47214d = (String) map.get("imdsv2_session_token_url");
        } else {
            this.f47214d = null;
        }
    }
}
