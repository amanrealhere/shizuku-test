package p578y9;

/* JADX INFO: renamed from: y9.mf */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12526mf {
    /* JADX INFO: renamed from: a */
    public int mo22045a(String str) {
        int i11 = 0;
        for (int i12 = 0; i12 < str.length(); i12++) {
            if (mo22046b(str.charAt(i12))) {
                i11++;
            }
        }
        return i11;
    }

    /* JADX INFO: renamed from: b */
    public abstract boolean mo22046b(char c11);
}
