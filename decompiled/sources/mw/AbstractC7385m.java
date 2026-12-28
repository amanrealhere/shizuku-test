package mw;

import androidx.room.C0645h0;
import java.util.LinkedHashMap;
import p271kx.C6455o;

/* JADX INFO: renamed from: mw.m */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7385m {

    /* JADX INFO: renamed from: a */
    public static final C7377e f30994a = new C7377e(EnumC7380h.NULLABLE, false);

    /* JADX INFO: renamed from: b */
    public static final C7377e f30995b;

    /* JADX INFO: renamed from: c */
    public static final C7377e f30996c;

    /* JADX INFO: renamed from: d */
    public static final LinkedHashMap f30997d;

    static {
        EnumC7380h enumC7380h = EnumC7380h.NOT_NULL;
        f30995b = new C7377e(enumC7380h, false);
        f30996c = new C7377e(enumC7380h, true);
        String strConcat = "java/lang/".concat("Object");
        String strConcat2 = "java/util/function/".concat("Predicate");
        String strConcat3 = "java/util/function/".concat("Function");
        String strConcat4 = "java/util/function/".concat("Consumer");
        String strConcat5 = "java/util/function/".concat("BiFunction");
        String strConcat6 = "java/util/function/".concat("BiConsumer");
        String strConcat7 = "java/util/function/".concat("UnaryOperator");
        String strConcat8 = "java/util/".concat("stream/Stream");
        String strConcat9 = "java/util/".concat("Optional");
        C0645h0 c0645h0 = new C0645h0(1);
        new C6455o(c0645h0, "java/util/".concat("Iterator")).m14359q("forEachRemaining", null, new C7382j(strConcat4, 0));
        new C6455o(c0645h0, "java/lang/".concat("Iterable")).m14359q("spliterator", null, new C7387o(4));
        C6455o c6455o = new C6455o(c0645h0, "java/util/".concat("Collection"));
        c6455o.m14359q("removeIf", null, new C7382j(strConcat2, 17));
        c6455o.m14359q("stream", null, new C7382j(strConcat8, 26));
        c6455o.m14359q("parallelStream", null, new C7384l(strConcat8, 1));
        C6455o c6455o2 = new C6455o(c0645h0, "java/util/".concat("List"));
        c6455o2.m14359q("replaceAll", null, new C7384l(strConcat7, 2));
        c6455o2.m14359q("addFirst", "2.1", new C7384l(strConcat, 3));
        c6455o2.m14359q("addLast", "2.1", new C7384l(strConcat, 4));
        c6455o2.m14359q("removeFirst", "2.1", new C7384l(strConcat, 5));
        c6455o2.m14359q("removeLast", "2.1", new C7384l(strConcat, 6));
        C6455o c6455o3 = new C6455o(c0645h0, "java/util/".concat("LinkedList"));
        c6455o3.m14359q("addFirst", "2.1", new C7382j(strConcat, 1));
        c6455o3.m14359q("addLast", "2.1", new C7382j(strConcat, 2));
        c6455o3.m14359q("removeFirst", "2.1", new C7382j(strConcat, 3));
        c6455o3.m14359q("removeLast", "2.1", new C7382j(strConcat, 4));
        C6455o c6455o4 = new C6455o(c0645h0, "java/util/".concat("LinkedHashSet"));
        c6455o4.m14359q("addFirst", "2.2", new C7382j(strConcat, 5));
        c6455o4.m14359q("addLast", "2.2", new C7382j(strConcat, 6));
        c6455o4.m14359q("removeFirst", "2.2", new C7382j(strConcat, 7));
        c6455o4.m14359q("removeLast", "2.2", new C7382j(strConcat, 8));
        c6455o4.m14359q("getFirst", "2.2", new C7382j(strConcat, 9));
        c6455o4.m14359q("getLast", "2.2", new C7382j(strConcat, 10));
        C6455o c6455o5 = new C6455o(c0645h0, "java/util/".concat("Map"));
        c6455o5.m14359q("forEach", null, new C7382j(strConcat6, 11));
        c6455o5.m14359q("putIfAbsent", null, new C7382j(strConcat, 12));
        c6455o5.m14359q("replace", null, new C7382j(strConcat, 13));
        c6455o5.m14359q("replace", null, new C7382j(strConcat, 14));
        c6455o5.m14359q("replaceAll", null, new C7382j(strConcat5, 15));
        c6455o5.m14359q("compute", null, new C7383k(strConcat, strConcat5, 0));
        c6455o5.m14359q("computeIfAbsent", null, new C7383k(strConcat, strConcat3, 1));
        c6455o5.m14359q("computeIfPresent", null, new C7383k(strConcat, strConcat5, 2));
        c6455o5.m14359q("merge", null, new C7383k(strConcat, strConcat5, 3));
        C6455o c6455o6 = new C6455o(c0645h0, "java/util/".concat("LinkedHashMap"));
        c6455o6.m14359q("putFirst", "2.2", new C7382j(strConcat, 16));
        c6455o6.m14359q("putLast", "2.2", new C7382j(strConcat, 18));
        C6455o c6455o7 = new C6455o(c0645h0, strConcat9);
        c6455o7.m14359q("empty", null, new C7382j(strConcat9, 19));
        c6455o7.m14359q("of", null, new C7383k(strConcat, strConcat9, 4));
        c6455o7.m14359q("ofNullable", null, new C7383k(strConcat, strConcat9, 5));
        c6455o7.m14359q("get", null, new C7382j(strConcat, 20));
        c6455o7.m14359q("ifPresent", null, new C7382j(strConcat4, 21));
        new C6455o(c0645h0, "java/lang/".concat("ref/Reference")).m14359q("get", null, new C7382j(strConcat, 22));
        new C6455o(c0645h0, strConcat2).m14359q("test", null, new C7382j(strConcat, 23));
        new C6455o(c0645h0, "java/util/function/".concat("BiPredicate")).m14359q("test", null, new C7382j(strConcat, 24));
        new C6455o(c0645h0, strConcat4).m14359q("accept", null, new C7382j(strConcat, 25));
        new C6455o(c0645h0, strConcat6).m14359q("accept", null, new C7382j(strConcat, 27));
        new C6455o(c0645h0, strConcat3).m14359q("apply", null, new C7382j(strConcat, 28));
        new C6455o(c0645h0, strConcat5).m14359q("apply", null, new C7382j(strConcat, 29));
        new C6455o(c0645h0, "java/util/function/".concat("Supplier")).m14359q("get", null, new C7384l(strConcat, 0));
        f30997d = c0645h0.f3181a;
    }
}
