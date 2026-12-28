package p406qv;

import cx.EnumC3577c;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7325h0;
import mu.AbstractC7333p;
import mu.AbstractC7337t;
import p328nw.C7668g;

/* JADX INFO: renamed from: qv.s */
/* JADX INFO: loaded from: classes2.dex */
public final class C8723s {

    /* JADX INFO: renamed from: a */
    public static final LinkedHashSet f36586a = AbstractC7325h0.m15658f(C7668g.m16209w0("Collection", "toArray()[Ljava/lang/Object;", "toArray([Ljava/lang/Object;)[Ljava/lang/Object;"), "java/lang/annotation/Annotation.annotationType()Ljava/lang/Class;");

    /* JADX INFO: renamed from: b */
    public static final LinkedHashSet f36587b;

    /* JADX INFO: renamed from: c */
    public static final LinkedHashSet f36588c;

    /* JADX INFO: renamed from: d */
    public static final LinkedHashSet f36589d;

    /* JADX INFO: renamed from: e */
    public static final LinkedHashSet f36590e;

    /* JADX INFO: renamed from: f */
    public static final LinkedHashSet f36591f;

    /* JADX INFO: renamed from: g */
    public static final LinkedHashSet f36592g;

    static {
        List<EnumC3577c> listM15780j = AbstractC7333p.m15780j(EnumC3577c.BOOLEAN, EnumC3577c.CHAR);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (EnumC3577c enumC3577c : listM15780j) {
            String strM19776b = enumC3577c.m10799g().f41884a.m19768g().m19776b();
            AbstractC6405j.m14277e(strM19776b, "asString(...)");
            AbstractC7337t.m15788r(linkedHashSet, C7668g.m16208v0(strM19776b, enumC3577c.m10797e() + "Value()" + enumC3577c.m10796d()));
        }
        f36587b = AbstractC7325h0.m15657e(AbstractC7325h0.m15657e(AbstractC7325h0.m15657e(AbstractC7325h0.m15657e(AbstractC7325h0.m15657e(AbstractC7325h0.m15657e(linkedHashSet, C7668g.m16209w0("List", "sort(Ljava/util/Comparator;)V", "reversed()Ljava/util/List;")), C7668g.m16208v0("String", "codePointAt(I)I", "codePointBefore(I)I", "codePointCount(II)I", "compareToIgnoreCase(Ljava/lang/String;)I", "concat(Ljava/lang/String;)Ljava/lang/String;", "contains(Ljava/lang/CharSequence;)Z", "contentEquals(Ljava/lang/CharSequence;)Z", "contentEquals(Ljava/lang/StringBuffer;)Z", "endsWith(Ljava/lang/String;)Z", "equalsIgnoreCase(Ljava/lang/String;)Z", "getBytes()[B", "getBytes(II[BI)V", "getBytes(Ljava/lang/String;)[B", "getBytes(Ljava/nio/charset/Charset;)[B", "getChars(II[CI)V", "indexOf(I)I", "indexOf(II)I", "indexOf(Ljava/lang/String;)I", "indexOf(Ljava/lang/String;I)I", "intern()Ljava/lang/String;", "isEmpty()Z", "lastIndexOf(I)I", "lastIndexOf(II)I", "lastIndexOf(Ljava/lang/String;)I", "lastIndexOf(Ljava/lang/String;I)I", "matches(Ljava/lang/String;)Z", "offsetByCodePoints(II)I", "regionMatches(ILjava/lang/String;II)Z", "regionMatches(ZILjava/lang/String;II)Z", "replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "replace(CC)Ljava/lang/String;", "replaceFirst(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;", "split(Ljava/lang/String;I)[Ljava/lang/String;", "split(Ljava/lang/String;)[Ljava/lang/String;", "startsWith(Ljava/lang/String;I)Z", "startsWith(Ljava/lang/String;)Z", "substring(II)Ljava/lang/String;", "substring(I)Ljava/lang/String;", "toCharArray()[C", "toLowerCase()Ljava/lang/String;", "toLowerCase(Ljava/util/Locale;)Ljava/lang/String;", "toUpperCase()Ljava/lang/String;", "toUpperCase(Ljava/util/Locale;)Ljava/lang/String;", "trim()Ljava/lang/String;", "isBlank()Z", "lines()Ljava/util/stream/Stream;", "repeat(I)Ljava/lang/String;")), C7668g.m16208v0("Double", "isInfinite()Z", "isNaN()Z")), C7668g.m16208v0("Float", "isInfinite()Z", "isNaN()Z")), C7668g.m16208v0("Enum", "getDeclaringClass()Ljava/lang/Class;", "finalize()V")), C7668g.m16208v0("CharSequence", "isEmpty()Z"));
        f36588c = C7668g.m16209w0("List", "getFirst()Ljava/lang/Object;", "getLast()Ljava/lang/Object;");
        f36589d = AbstractC7325h0.m15657e(AbstractC7325h0.m15657e(AbstractC7325h0.m15657e(AbstractC7325h0.m15657e(AbstractC7325h0.m15657e(AbstractC7325h0.m15657e(C7668g.m16208v0("CharSequence", "codePoints()Ljava/util/stream/IntStream;", "chars()Ljava/util/stream/IntStream;"), C7668g.m16209w0("Iterator", "forEachRemaining(Ljava/util/function/Consumer;)V")), C7668g.m16208v0("Iterable", "forEach(Ljava/util/function/Consumer;)V", "spliterator()Ljava/util/Spliterator;")), C7668g.m16208v0("Throwable", "setStackTrace([Ljava/lang/StackTraceElement;)V", "fillInStackTrace()Ljava/lang/Throwable;", "getLocalizedMessage()Ljava/lang/String;", "printStackTrace()V", "printStackTrace(Ljava/io/PrintStream;)V", "printStackTrace(Ljava/io/PrintWriter;)V", "getStackTrace()[Ljava/lang/StackTraceElement;", "initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;", "getSuppressed()[Ljava/lang/Throwable;", "addSuppressed(Ljava/lang/Throwable;)V")), C7668g.m16209w0("Collection", "spliterator()Ljava/util/Spliterator;", "parallelStream()Ljava/util/stream/Stream;", "stream()Ljava/util/stream/Stream;", "removeIf(Ljava/util/function/Predicate;)Z")), C7668g.m16209w0("List", "replaceAll(Ljava/util/function/UnaryOperator;)V", "addFirst(Ljava/lang/Object;)V", "addLast(Ljava/lang/Object;)V", "removeFirst()Ljava/lang/Object;", "removeLast()Ljava/lang/Object;")), C7668g.m16209w0("Map", "getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "forEach(Ljava/util/function/BiConsumer;)V", "replaceAll(Ljava/util/function/BiFunction;)V", "merge(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "computeIfPresent(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "replace(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z", "replace(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "computeIfAbsent(Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;", "compute(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;"));
        f36590e = AbstractC7325h0.m15657e(AbstractC7325h0.m15657e(C7668g.m16209w0("Collection", "removeIf(Ljava/util/function/Predicate;)Z"), C7668g.m16209w0("List", "replaceAll(Ljava/util/function/UnaryOperator;)V", "sort(Ljava/util/Comparator;)V", "addFirst(Ljava/lang/Object;)V", "addLast(Ljava/lang/Object;)V", "removeFirst()Ljava/lang/Object;", "removeLast()Ljava/lang/Object;")), C7668g.m16209w0("Map", "computeIfAbsent(Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;", "computeIfPresent(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "compute(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "merge(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "remove(Ljava/lang/Object;Ljava/lang/Object;)Z", "replaceAll(Ljava/util/function/BiFunction;)V", "replace(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "replace(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z"));
        EnumC3577c enumC3577c2 = EnumC3577c.BOOLEAN;
        EnumC3577c enumC3577c3 = EnumC3577c.BYTE;
        List listM15780j2 = AbstractC7333p.m15780j(enumC3577c2, enumC3577c3, EnumC3577c.DOUBLE, EnumC3577c.FLOAT, enumC3577c3, EnumC3577c.INT, EnumC3577c.LONG, EnumC3577c.SHORT);
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        Iterator it = listM15780j2.iterator();
        while (it.hasNext()) {
            String strM19776b2 = ((EnumC3577c) it.next()).m10799g().f41884a.m19768g().m19776b();
            AbstractC6405j.m14277e(strM19776b2, "asString(...)");
            String[] strArrM16205c = C7668g.m16205c("Ljava/lang/String;");
            AbstractC7337t.m15788r(linkedHashSet2, C7668g.m16208v0(strM19776b2, (String[]) Arrays.copyOf(strArrM16205c, strArrM16205c.length)));
        }
        String[] strArrM16205c2 = C7668g.m16205c("D");
        LinkedHashSet linkedHashSetM15657e = AbstractC7325h0.m15657e(linkedHashSet2, C7668g.m16208v0("Float", (String[]) Arrays.copyOf(strArrM16205c2, strArrM16205c2.length)));
        String[] strArrM16205c3 = C7668g.m16205c("[C", "[CII", "[III", "[BIILjava/lang/String;", "[BIILjava/nio/charset/Charset;", "[BLjava/lang/String;", "[BLjava/nio/charset/Charset;", "[BII", "[B", "Ljava/lang/StringBuffer;", "Ljava/lang/StringBuilder;");
        f36591f = AbstractC7325h0.m15657e(linkedHashSetM15657e, C7668g.m16208v0("String", (String[]) Arrays.copyOf(strArrM16205c3, strArrM16205c3.length)));
        String[] strArrM16205c4 = C7668g.m16205c("Ljava/lang/String;Ljava/lang/Throwable;ZZ");
        f36592g = C7668g.m16208v0("Throwable", (String[]) Arrays.copyOf(strArrM16205c4, strArrM16205c4.length));
    }
}
