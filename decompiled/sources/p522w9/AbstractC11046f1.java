package p522w9;

import android.graphics.Rect;

/* JADX INFO: renamed from: w9.f1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11046f1 {
    /* JADX WARN: Code duplicated, block: B:24:0x0042  */
    /* JADX WARN: Code duplicated, block: B:25:0x0044 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:29:0x004d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x004f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0051 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0053  */
    /* JADX WARN: Code duplicated, block: B:34:0x0059  */
    /* JADX WARN: Code duplicated, block: B:36:0x005f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0064  */
    /* JADX WARN: Code duplicated, block: B:38:0x0069  */
    /* JADX WARN: Code duplicated, block: B:44:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static boolean m20374a(int i11, Rect rect, Rect rect2, Rect rect3) {
        int iM20377d;
        int i12;
        int i13;
        boolean zM20375b = m20375b(rect, rect2, i11);
        if (m20375b(rect, rect3, i11) || !zM20375b) {
            return false;
        }
        if (i11 != 17) {
            if (i11 != 33) {
                if (i11 != 66) {
                    if (i11 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                    if (rect.bottom <= rect3.top) {
                        if (i11 != 17 && i11 != 66) {
                            iM20377d = m20377d(rect, rect2, i11);
                            if (i11 != 17) {
                                i12 = rect.left;
                                i13 = rect3.left;
                            } else if (i11 != 33) {
                                i12 = rect.top;
                                i13 = rect3.top;
                            } else if (i11 != 66) {
                                i12 = rect3.right;
                                i13 = rect.right;
                            } else {
                                if (i11 == 130) {
                                    throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                                }
                                i12 = rect3.bottom;
                                i13 = rect.bottom;
                            }
                            if (iM20377d < Math.max(1, i12 - i13)) {
                                return false;
                            }
                        }
                    }
                } else if (rect.right <= rect3.left) {
                    if (i11 != 17) {
                        iM20377d = m20377d(rect, rect2, i11);
                        if (i11 != 17) {
                            i12 = rect.left;
                            i13 = rect3.left;
                        } else if (i11 != 33) {
                            i12 = rect.top;
                            i13 = rect3.top;
                        } else if (i11 != 66) {
                            i12 = rect3.right;
                            i13 = rect.right;
                        } else {
                            if (i11 == 130) {
                                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                            }
                            i12 = rect3.bottom;
                            i13 = rect.bottom;
                        }
                        if (iM20377d < Math.max(1, i12 - i13)) {
                            return false;
                        }
                    }
                }
            } else if (rect.top >= rect3.bottom) {
                if (i11 != 17) {
                    iM20377d = m20377d(rect, rect2, i11);
                    if (i11 != 17) {
                        i12 = rect.left;
                        i13 = rect3.left;
                    } else if (i11 != 33) {
                        i12 = rect.top;
                        i13 = rect3.top;
                    } else if (i11 != 66) {
                        i12 = rect3.right;
                        i13 = rect.right;
                    } else {
                        if (i11 == 130) {
                            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                        }
                        i12 = rect3.bottom;
                        i13 = rect.bottom;
                    }
                    if (iM20377d < Math.max(1, i12 - i13)) {
                        return false;
                    }
                }
            }
        } else if (rect.left >= rect3.right) {
            if (i11 != 17) {
                iM20377d = m20377d(rect, rect2, i11);
                if (i11 != 17) {
                    i12 = rect.left;
                    i13 = rect3.left;
                } else if (i11 != 33) {
                    i12 = rect.top;
                    i13 = rect3.top;
                } else if (i11 != 66) {
                    i12 = rect3.right;
                    i13 = rect.right;
                } else {
                    if (i11 == 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                    i12 = rect3.bottom;
                    i13 = rect.bottom;
                }
                if (iM20377d < Math.max(1, i12 - i13)) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m20375b(Rect rect, Rect rect2, int i11) {
        if (i11 != 17) {
            if (i11 != 33) {
                if (i11 != 66) {
                    if (i11 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            return rect2.right >= rect.left && rect2.left <= rect.right;
        }
        return rect2.bottom >= rect.top && rect2.top <= rect.bottom;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m20376c(Rect rect, Rect rect2, int i11) {
        if (i11 == 17) {
            int i12 = rect.right;
            int i13 = rect2.right;
            return (i12 > i13 || rect.left >= i13) && rect.left > rect2.left;
        }
        if (i11 == 33) {
            int i14 = rect.bottom;
            int i15 = rect2.bottom;
            return (i14 > i15 || rect.top >= i15) && rect.top > rect2.top;
        }
        if (i11 == 66) {
            int i16 = rect.left;
            int i17 = rect2.left;
            return (i16 < i17 || rect.right <= i17) && rect.right < rect2.right;
        }
        if (i11 != 130) {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        }
        int i18 = rect.top;
        int i19 = rect2.top;
        return (i18 < i19 || rect.bottom <= i19) && rect.bottom < rect2.bottom;
    }

    /* JADX INFO: renamed from: d */
    public static int m20377d(Rect rect, Rect rect2, int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        if (i11 != 17) {
            if (i11 != 33) {
                if (i11 == 66) {
                    i15 = rect2.left;
                    i16 = rect.right;
                } else {
                    if (i11 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                    i15 = rect2.top;
                    i16 = rect.bottom;
                }
                i14 = i15 - i16;
            } else {
                i12 = rect.top;
                i13 = rect2.bottom;
            }
            return Math.max(0, i14);
        }
        i12 = rect.left;
        i13 = rect2.right;
        i14 = i12 - i13;
        return Math.max(0, i14);
    }

    /* JADX INFO: renamed from: e */
    public static int m20378e(Rect rect, Rect rect2, int i11) {
        if (i11 != 17) {
            if (i11 != 33) {
                if (i11 != 66) {
                    if (i11 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            return Math.abs(((rect.width() / 2) + rect.left) - ((rect2.width() / 2) + rect2.left));
        }
        return Math.abs(((rect.height() / 2) + rect.top) - ((rect2.height() / 2) + rect2.top));
    }
}
