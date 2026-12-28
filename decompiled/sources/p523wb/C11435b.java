package p523wb;

import java.util.Objects;

/* JADX INFO: renamed from: wb.b */
/* JADX INFO: loaded from: classes.dex */
public final class C11435b extends RuntimeException {
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C11435b)) {
            return false;
        }
        C11435b c11435b = (C11435b) obj;
        return Objects.equals(getCause(), c11435b.getCause()) && Objects.equals(getMessage(), c11435b.getMessage());
    }

    public final int hashCode() {
        return Objects.hash(getMessage(), getCause());
    }
}
