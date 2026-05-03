package org.jf.dexlib2;

import com.android.apksig.internal.apk.AndroidBinXmlParser;
import com.google.common.collect.C1409;
import com.google.common.collect.C1465;
import com.google.common.collect.C1475;
import com.google.common.collect.InterfaceC1415;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.lingala.zip4j.util.InternalZipConstants;
import ru.aaaaabai.installer.R;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'NOP' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:372)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:337)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:322)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:293)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:266)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public final class Opcode {
    private static final /* synthetic */ Opcode[] $VALUES;
    public static final Opcode ADD_DOUBLE;
    public static final Opcode ADD_DOUBLE_2ADDR;
    public static final Opcode ADD_FLOAT;
    public static final Opcode ADD_FLOAT_2ADDR;
    public static final Opcode ADD_INT;
    public static final Opcode ADD_INT_2ADDR;
    public static final Opcode ADD_INT_LIT16;
    public static final Opcode ADD_INT_LIT8;
    public static final Opcode ADD_LONG;
    public static final Opcode ADD_LONG_2ADDR;
    public static final Opcode AGET;
    public static final Opcode AGET_BOOLEAN;
    public static final Opcode AGET_BYTE;
    public static final Opcode AGET_CHAR;
    public static final Opcode AGET_OBJECT;
    public static final Opcode AGET_SHORT;
    public static final Opcode AGET_WIDE;
    private static final int ALL_APIS = -65536;
    public static final Opcode AND_INT;
    public static final Opcode AND_INT_2ADDR;
    public static final Opcode AND_INT_LIT16;
    public static final Opcode AND_INT_LIT8;
    public static final Opcode AND_LONG;
    public static final Opcode AND_LONG_2ADDR;
    public static final Opcode APUT;
    public static final Opcode APUT_BOOLEAN;
    public static final Opcode APUT_BYTE;
    public static final Opcode APUT_CHAR;
    public static final Opcode APUT_OBJECT;
    public static final Opcode APUT_SHORT;
    public static final Opcode APUT_WIDE;
    public static final Opcode ARRAY_LENGTH;
    public static final Opcode ARRAY_PAYLOAD;
    public static final int CAN_CONTINUE = 4;
    public static final int CAN_INITIALIZE_REFERENCE = 1024;
    public static final int CAN_THROW = 1;
    public static final Opcode CHECK_CAST;
    public static final Opcode CMPG_DOUBLE;
    public static final Opcode CMPG_FLOAT;
    public static final Opcode CMPL_DOUBLE;
    public static final Opcode CMPL_FLOAT;
    public static final Opcode CMP_LONG;
    public static final Opcode CONST;
    public static final Opcode CONST_16;
    public static final Opcode CONST_4;
    public static final Opcode CONST_CLASS;
    public static final Opcode CONST_HIGH16;
    public static final Opcode CONST_METHOD_HANDLE;
    public static final Opcode CONST_METHOD_TYPE;
    public static final Opcode CONST_STRING;
    public static final Opcode CONST_STRING_JUMBO;
    public static final Opcode CONST_WIDE;
    public static final Opcode CONST_WIDE_16;
    public static final Opcode CONST_WIDE_32;
    public static final Opcode CONST_WIDE_HIGH16;
    public static final Opcode DIV_DOUBLE;
    public static final Opcode DIV_DOUBLE_2ADDR;
    public static final Opcode DIV_FLOAT;
    public static final Opcode DIV_FLOAT_2ADDR;
    public static final Opcode DIV_INT;
    public static final Opcode DIV_INT_2ADDR;
    public static final Opcode DIV_INT_LIT16;
    public static final Opcode DIV_INT_LIT8;
    public static final Opcode DIV_LONG;
    public static final Opcode DIV_LONG_2ADDR;
    public static final Opcode DOUBLE_TO_FLOAT;
    public static final Opcode DOUBLE_TO_INT;
    public static final Opcode DOUBLE_TO_LONG;
    public static final Opcode EXECUTE_INLINE;
    public static final Opcode EXECUTE_INLINE_RANGE;
    public static final Opcode FILLED_NEW_ARRAY;
    public static final Opcode FILLED_NEW_ARRAY_RANGE;
    public static final Opcode FILL_ARRAY_DATA;
    public static final Opcode FLOAT_TO_DOUBLE;
    public static final Opcode FLOAT_TO_INT;
    public static final Opcode FLOAT_TO_LONG;
    public static final Opcode GOTO;
    public static final Opcode GOTO_16;
    public static final Opcode GOTO_32;
    public static final Opcode IF_EQ;
    public static final Opcode IF_EQZ;
    public static final Opcode IF_GE;
    public static final Opcode IF_GEZ;
    public static final Opcode IF_GT;
    public static final Opcode IF_GTZ;
    public static final Opcode IF_LE;
    public static final Opcode IF_LEZ;
    public static final Opcode IF_LT;
    public static final Opcode IF_LTZ;
    public static final Opcode IF_NE;
    public static final Opcode IF_NEZ;
    public static final Opcode IGET;
    public static final Opcode IGET_BOOLEAN;
    public static final Opcode IGET_BOOLEAN_QUICK;
    public static final Opcode IGET_BYTE;
    public static final Opcode IGET_BYTE_QUICK;
    public static final Opcode IGET_CHAR;
    public static final Opcode IGET_CHAR_QUICK;
    public static final Opcode IGET_OBJECT;
    public static final Opcode IGET_OBJECT_QUICK;
    public static final Opcode IGET_OBJECT_VOLATILE;
    public static final Opcode IGET_QUICK;
    public static final Opcode IGET_SHORT;
    public static final Opcode IGET_SHORT_QUICK;
    public static final Opcode IGET_VOLATILE;
    public static final Opcode IGET_WIDE;
    public static final Opcode IGET_WIDE_QUICK;
    public static final Opcode IGET_WIDE_VOLATILE;
    public static final Opcode INSTANCE_OF;
    public static final Opcode INT_TO_BYTE;
    public static final Opcode INT_TO_CHAR;
    public static final Opcode INT_TO_DOUBLE;
    public static final Opcode INT_TO_FLOAT;
    public static final Opcode INT_TO_LONG;
    public static final Opcode INT_TO_SHORT;
    public static final Opcode INVOKE_CUSTOM;
    public static final Opcode INVOKE_CUSTOM_RANGE;
    public static final Opcode INVOKE_DIRECT;
    public static final Opcode INVOKE_DIRECT_EMPTY;
    public static final Opcode INVOKE_DIRECT_RANGE;
    public static final Opcode INVOKE_INTERFACE;
    public static final Opcode INVOKE_INTERFACE_RANGE;
    public static final Opcode INVOKE_OBJECT_INIT_RANGE;
    public static final Opcode INVOKE_POLYMORPHIC;
    public static final Opcode INVOKE_POLYMORPHIC_RANGE;
    public static final Opcode INVOKE_STATIC;
    public static final Opcode INVOKE_STATIC_RANGE;
    public static final Opcode INVOKE_SUPER;
    public static final Opcode INVOKE_SUPER_QUICK;
    public static final Opcode INVOKE_SUPER_QUICK_RANGE;
    public static final Opcode INVOKE_SUPER_RANGE;
    public static final Opcode INVOKE_VIRTUAL;
    public static final Opcode INVOKE_VIRTUAL_QUICK;
    public static final Opcode INVOKE_VIRTUAL_QUICK_RANGE;
    public static final Opcode INVOKE_VIRTUAL_RANGE;
    public static final Opcode IPUT;
    public static final Opcode IPUT_BOOLEAN;
    public static final Opcode IPUT_BOOLEAN_QUICK;
    public static final Opcode IPUT_BYTE;
    public static final Opcode IPUT_BYTE_QUICK;
    public static final Opcode IPUT_CHAR;
    public static final Opcode IPUT_CHAR_QUICK;
    public static final Opcode IPUT_OBJECT;
    public static final Opcode IPUT_OBJECT_QUICK;
    public static final Opcode IPUT_OBJECT_VOLATILE;
    public static final Opcode IPUT_QUICK;
    public static final Opcode IPUT_SHORT;
    public static final Opcode IPUT_SHORT_QUICK;
    public static final Opcode IPUT_VOLATILE;
    public static final Opcode IPUT_WIDE;
    public static final Opcode IPUT_WIDE_QUICK;
    public static final Opcode IPUT_WIDE_VOLATILE;
    public static final int JUMBO_OPCODE = 512;
    public static final Opcode LONG_TO_DOUBLE;
    public static final Opcode LONG_TO_FLOAT;
    public static final Opcode LONG_TO_INT;
    public static final Opcode MONITOR_ENTER;
    public static final Opcode MONITOR_EXIT;
    public static final Opcode MOVE;
    public static final Opcode MOVE_16;
    public static final Opcode MOVE_EXCEPTION;
    public static final Opcode MOVE_FROM16;
    public static final Opcode MOVE_OBJECT;
    public static final Opcode MOVE_OBJECT_16;
    public static final Opcode MOVE_OBJECT_FROM16;
    public static final Opcode MOVE_RESULT;
    public static final Opcode MOVE_RESULT_OBJECT;
    public static final Opcode MOVE_RESULT_WIDE;
    public static final Opcode MOVE_WIDE;
    public static final Opcode MOVE_WIDE_16;
    public static final Opcode MOVE_WIDE_FROM16;
    public static final Opcode MUL_DOUBLE;
    public static final Opcode MUL_DOUBLE_2ADDR;
    public static final Opcode MUL_FLOAT;
    public static final Opcode MUL_FLOAT_2ADDR;
    public static final Opcode MUL_INT;
    public static final Opcode MUL_INT_2ADDR;
    public static final Opcode MUL_INT_LIT16;
    public static final Opcode MUL_INT_LIT8;
    public static final Opcode MUL_LONG;
    public static final Opcode MUL_LONG_2ADDR;
    public static final Opcode NEG_DOUBLE;
    public static final Opcode NEG_FLOAT;
    public static final Opcode NEG_INT;
    public static final Opcode NEG_LONG;
    public static final Opcode NEW_ARRAY;
    public static final Opcode NEW_INSTANCE;
    public static final Opcode NOP;
    public static final Opcode NOT_INT;
    public static final Opcode NOT_LONG;
    public static final int ODEX_ONLY = 2;
    public static final Opcode OR_INT;
    public static final Opcode OR_INT_2ADDR;
    public static final Opcode OR_INT_LIT16;
    public static final Opcode OR_INT_LIT8;
    public static final Opcode OR_LONG;
    public static final Opcode OR_LONG_2ADDR;
    public static final Opcode PACKED_SWITCH;
    public static final Opcode PACKED_SWITCH_PAYLOAD;
    public static final int QUICK_FIELD_ACCESSOR = 64;
    public static final Opcode REM_DOUBLE;
    public static final Opcode REM_DOUBLE_2ADDR;
    public static final Opcode REM_FLOAT;
    public static final Opcode REM_FLOAT_2ADDR;
    public static final Opcode REM_INT;
    public static final Opcode REM_INT_2ADDR;
    public static final Opcode REM_INT_LIT16;
    public static final Opcode REM_INT_LIT8;
    public static final Opcode REM_LONG;
    public static final Opcode REM_LONG_2ADDR;
    public static final Opcode RETURN;
    public static final Opcode RETURN_OBJECT;
    public static final Opcode RETURN_VOID;
    public static final Opcode RETURN_VOID_BARRIER;
    public static final Opcode RETURN_VOID_NO_BARRIER;
    public static final Opcode RETURN_WIDE;
    public static final Opcode RSUB_INT;
    public static final Opcode RSUB_INT_LIT8;
    public static final int SETS_REGISTER = 16;
    public static final int SETS_RESULT = 8;
    public static final int SETS_WIDE_REGISTER = 32;
    public static final Opcode SGET;
    public static final Opcode SGET_BOOLEAN;
    public static final Opcode SGET_BYTE;
    public static final Opcode SGET_CHAR;
    public static final Opcode SGET_OBJECT;
    public static final Opcode SGET_OBJECT_VOLATILE;
    public static final Opcode SGET_SHORT;
    public static final Opcode SGET_VOLATILE;
    public static final Opcode SGET_WIDE;
    public static final Opcode SGET_WIDE_VOLATILE;
    public static final Opcode SHL_INT;
    public static final Opcode SHL_INT_2ADDR;
    public static final Opcode SHL_INT_LIT8;
    public static final Opcode SHL_LONG;
    public static final Opcode SHL_LONG_2ADDR;
    public static final Opcode SHR_INT;
    public static final Opcode SHR_INT_2ADDR;
    public static final Opcode SHR_INT_LIT8;
    public static final Opcode SHR_LONG;
    public static final Opcode SHR_LONG_2ADDR;
    public static final Opcode SPARSE_SWITCH;
    public static final Opcode SPARSE_SWITCH_PAYLOAD;
    public static final Opcode SPUT;
    public static final Opcode SPUT_BOOLEAN;
    public static final Opcode SPUT_BYTE;
    public static final Opcode SPUT_CHAR;
    public static final Opcode SPUT_OBJECT;
    public static final Opcode SPUT_OBJECT_VOLATILE;
    public static final Opcode SPUT_SHORT;
    public static final Opcode SPUT_VOLATILE;
    public static final Opcode SPUT_WIDE;
    public static final Opcode SPUT_WIDE_VOLATILE;
    public static final int STATIC_FIELD_ACCESSOR = 256;
    public static final Opcode SUB_DOUBLE;
    public static final Opcode SUB_DOUBLE_2ADDR;
    public static final Opcode SUB_FLOAT;
    public static final Opcode SUB_FLOAT_2ADDR;
    public static final Opcode SUB_INT;
    public static final Opcode SUB_INT_2ADDR;
    public static final Opcode SUB_LONG;
    public static final Opcode SUB_LONG_2ADDR;
    public static final Opcode THROW;
    public static final Opcode THROW_VERIFICATION_ERROR;
    public static final Opcode USHR_INT;
    public static final Opcode USHR_INT_2ADDR;
    public static final Opcode USHR_INT_LIT8;
    public static final Opcode USHR_LONG;
    public static final Opcode USHR_LONG_2ADDR;
    public static final int VOLATILE_FIELD_ACCESSOR = 128;
    public static final Opcode XOR_INT;
    public static final Opcode XOR_INT_2ADDR;
    public static final Opcode XOR_INT_LIT16;
    public static final Opcode XOR_INT_LIT8;
    public static final Opcode XOR_LONG;
    public static final Opcode XOR_LONG_2ADDR;
    public final InterfaceC1415<Integer, Short> apiToValueMap;
    public final InterfaceC1415<Integer, Short> artVersionToValueMap;
    public final int flags;
    public final Format format;
    public final String name;
    public final int referenceType;
    public final int referenceType2;

    private static class VersionConstraint {
        public final C1409<Integer> apiRange;
        public final C1409<Integer> artVersionRange;
        public final int opcodeValue;

        public VersionConstraint(C1409<Integer> c1409, C1409<Integer> c14092, int i) {
            this.apiRange = c1409;
            this.artVersionRange = c14092;
            this.opcodeValue = i;
        }
    }

    private static /* synthetic */ Opcode[] $values() {
        return new Opcode[]{NOP, MOVE, MOVE_FROM16, MOVE_16, MOVE_WIDE, MOVE_WIDE_FROM16, MOVE_WIDE_16, MOVE_OBJECT, MOVE_OBJECT_FROM16, MOVE_OBJECT_16, MOVE_RESULT, MOVE_RESULT_WIDE, MOVE_RESULT_OBJECT, MOVE_EXCEPTION, RETURN_VOID, RETURN, RETURN_WIDE, RETURN_OBJECT, CONST_4, CONST_16, CONST, CONST_HIGH16, CONST_WIDE_16, CONST_WIDE_32, CONST_WIDE, CONST_WIDE_HIGH16, CONST_STRING, CONST_STRING_JUMBO, CONST_CLASS, MONITOR_ENTER, MONITOR_EXIT, CHECK_CAST, INSTANCE_OF, ARRAY_LENGTH, NEW_INSTANCE, NEW_ARRAY, FILLED_NEW_ARRAY, FILLED_NEW_ARRAY_RANGE, FILL_ARRAY_DATA, THROW, GOTO, GOTO_16, GOTO_32, PACKED_SWITCH, SPARSE_SWITCH, CMPL_FLOAT, CMPG_FLOAT, CMPL_DOUBLE, CMPG_DOUBLE, CMP_LONG, IF_EQ, IF_NE, IF_LT, IF_GE, IF_GT, IF_LE, IF_EQZ, IF_NEZ, IF_LTZ, IF_GEZ, IF_GTZ, IF_LEZ, AGET, AGET_WIDE, AGET_OBJECT, AGET_BOOLEAN, AGET_BYTE, AGET_CHAR, AGET_SHORT, APUT, APUT_WIDE, APUT_OBJECT, APUT_BOOLEAN, APUT_BYTE, APUT_CHAR, APUT_SHORT, IGET, IGET_WIDE, IGET_OBJECT, IGET_BOOLEAN, IGET_BYTE, IGET_CHAR, IGET_SHORT, IPUT, IPUT_WIDE, IPUT_OBJECT, IPUT_BOOLEAN, IPUT_BYTE, IPUT_CHAR, IPUT_SHORT, SGET, SGET_WIDE, SGET_OBJECT, SGET_BOOLEAN, SGET_BYTE, SGET_CHAR, SGET_SHORT, SPUT, SPUT_WIDE, SPUT_OBJECT, SPUT_BOOLEAN, SPUT_BYTE, SPUT_CHAR, SPUT_SHORT, INVOKE_VIRTUAL, INVOKE_SUPER, INVOKE_DIRECT, INVOKE_STATIC, INVOKE_INTERFACE, INVOKE_VIRTUAL_RANGE, INVOKE_SUPER_RANGE, INVOKE_DIRECT_RANGE, INVOKE_STATIC_RANGE, INVOKE_INTERFACE_RANGE, NEG_INT, NOT_INT, NEG_LONG, NOT_LONG, NEG_FLOAT, NEG_DOUBLE, INT_TO_LONG, INT_TO_FLOAT, INT_TO_DOUBLE, LONG_TO_INT, LONG_TO_FLOAT, LONG_TO_DOUBLE, FLOAT_TO_INT, FLOAT_TO_LONG, FLOAT_TO_DOUBLE, DOUBLE_TO_INT, DOUBLE_TO_LONG, DOUBLE_TO_FLOAT, INT_TO_BYTE, INT_TO_CHAR, INT_TO_SHORT, ADD_INT, SUB_INT, MUL_INT, DIV_INT, REM_INT, AND_INT, OR_INT, XOR_INT, SHL_INT, SHR_INT, USHR_INT, ADD_LONG, SUB_LONG, MUL_LONG, DIV_LONG, REM_LONG, AND_LONG, OR_LONG, XOR_LONG, SHL_LONG, SHR_LONG, USHR_LONG, ADD_FLOAT, SUB_FLOAT, MUL_FLOAT, DIV_FLOAT, REM_FLOAT, ADD_DOUBLE, SUB_DOUBLE, MUL_DOUBLE, DIV_DOUBLE, REM_DOUBLE, ADD_INT_2ADDR, SUB_INT_2ADDR, MUL_INT_2ADDR, DIV_INT_2ADDR, REM_INT_2ADDR, AND_INT_2ADDR, OR_INT_2ADDR, XOR_INT_2ADDR, SHL_INT_2ADDR, SHR_INT_2ADDR, USHR_INT_2ADDR, ADD_LONG_2ADDR, SUB_LONG_2ADDR, MUL_LONG_2ADDR, DIV_LONG_2ADDR, REM_LONG_2ADDR, AND_LONG_2ADDR, OR_LONG_2ADDR, XOR_LONG_2ADDR, SHL_LONG_2ADDR, SHR_LONG_2ADDR, USHR_LONG_2ADDR, ADD_FLOAT_2ADDR, SUB_FLOAT_2ADDR, MUL_FLOAT_2ADDR, DIV_FLOAT_2ADDR, REM_FLOAT_2ADDR, ADD_DOUBLE_2ADDR, SUB_DOUBLE_2ADDR, MUL_DOUBLE_2ADDR, DIV_DOUBLE_2ADDR, REM_DOUBLE_2ADDR, ADD_INT_LIT16, RSUB_INT, MUL_INT_LIT16, DIV_INT_LIT16, REM_INT_LIT16, AND_INT_LIT16, OR_INT_LIT16, XOR_INT_LIT16, ADD_INT_LIT8, RSUB_INT_LIT8, MUL_INT_LIT8, DIV_INT_LIT8, REM_INT_LIT8, AND_INT_LIT8, OR_INT_LIT8, XOR_INT_LIT8, SHL_INT_LIT8, SHR_INT_LIT8, USHR_INT_LIT8, IGET_VOLATILE, IPUT_VOLATILE, SGET_VOLATILE, SPUT_VOLATILE, IGET_OBJECT_VOLATILE, IGET_WIDE_VOLATILE, IPUT_WIDE_VOLATILE, SGET_WIDE_VOLATILE, SPUT_WIDE_VOLATILE, THROW_VERIFICATION_ERROR, EXECUTE_INLINE, EXECUTE_INLINE_RANGE, INVOKE_DIRECT_EMPTY, INVOKE_OBJECT_INIT_RANGE, RETURN_VOID_BARRIER, RETURN_VOID_NO_BARRIER, IGET_QUICK, IGET_WIDE_QUICK, IGET_OBJECT_QUICK, IPUT_QUICK, IPUT_WIDE_QUICK, IPUT_OBJECT_QUICK, IPUT_BOOLEAN_QUICK, IPUT_BYTE_QUICK, IPUT_CHAR_QUICK, IPUT_SHORT_QUICK, IGET_BOOLEAN_QUICK, IGET_BYTE_QUICK, IGET_CHAR_QUICK, IGET_SHORT_QUICK, INVOKE_VIRTUAL_QUICK, INVOKE_VIRTUAL_QUICK_RANGE, INVOKE_SUPER_QUICK, INVOKE_SUPER_QUICK_RANGE, IPUT_OBJECT_VOLATILE, SGET_OBJECT_VOLATILE, SPUT_OBJECT_VOLATILE, PACKED_SWITCH_PAYLOAD, SPARSE_SWITCH_PAYLOAD, ARRAY_PAYLOAD, INVOKE_POLYMORPHIC, INVOKE_POLYMORPHIC_RANGE, INVOKE_CUSTOM, INVOKE_CUSTOM_RANGE, CONST_METHOD_HANDLE, CONST_METHOD_TYPE};
    }

    static {
        Format format = Format.Format10x;
        NOP = new Opcode("NOP", 0, 0, "nop", 7, format, 4);
        Format format2 = Format.Format12x;
        MOVE = new Opcode("MOVE", 1, 1, "move", 7, format2, 20);
        Format format3 = Format.Format22x;
        MOVE_FROM16 = new Opcode("MOVE_FROM16", 2, 2, "move/from16", 7, format3, 20);
        Format format4 = Format.Format32x;
        MOVE_16 = new Opcode("MOVE_16", 3, 3, "move/16", 7, format4, 20);
        MOVE_WIDE = new Opcode("MOVE_WIDE", 4, 4, "move-wide", 7, format2, 52);
        MOVE_WIDE_FROM16 = new Opcode("MOVE_WIDE_FROM16", 5, 5, "move-wide/from16", 7, format3, 52);
        MOVE_WIDE_16 = new Opcode("MOVE_WIDE_16", 6, 6, "move-wide/16", 7, format4, 52);
        MOVE_OBJECT = new Opcode("MOVE_OBJECT", 7, 7, "move-object", 7, format2, 20);
        MOVE_OBJECT_FROM16 = new Opcode("MOVE_OBJECT_FROM16", 8, 8, "move-object/from16", 7, format3, 20);
        MOVE_OBJECT_16 = new Opcode("MOVE_OBJECT_16", 9, 9, "move-object/16", 7, format4, 20);
        Format format5 = Format.Format11x;
        MOVE_RESULT = new Opcode("MOVE_RESULT", 10, 10, "move-result", 7, format5, 20);
        MOVE_RESULT_WIDE = new Opcode("MOVE_RESULT_WIDE", 11, 11, "move-result-wide", 7, format5, 52);
        MOVE_RESULT_OBJECT = new Opcode("MOVE_RESULT_OBJECT", 12, 12, "move-result-object", 7, format5, 20);
        MOVE_EXCEPTION = new Opcode("MOVE_EXCEPTION", 13, 13, "move-exception", 7, format5, 20);
        RETURN_VOID = new Opcode("RETURN_VOID", 14, 14, "return-void", 7, format);
        RETURN = new Opcode("RETURN", 15, 15, "return", 7, format5);
        RETURN_WIDE = new Opcode("RETURN_WIDE", 16, 16, "return-wide", 7, format5);
        RETURN_OBJECT = new Opcode("RETURN_OBJECT", 17, 17, "return-object", 7, format5);
        CONST_4 = new Opcode("CONST_4", 18, 18, "const/4", 7, Format.Format11n, 20);
        Format format6 = Format.Format21s;
        CONST_16 = new Opcode("CONST_16", 19, 19, "const/16", 7, format6, 20);
        Format format7 = Format.Format31i;
        CONST = new Opcode("CONST", 20, 20, "const", 7, format7, 20);
        CONST_HIGH16 = new Opcode("CONST_HIGH16", 21, 21, "const/high16", 7, Format.Format21ih, 20);
        CONST_WIDE_16 = new Opcode("CONST_WIDE_16", 22, 22, "const-wide/16", 7, format6, 52);
        CONST_WIDE_32 = new Opcode("CONST_WIDE_32", 23, 23, "const-wide/32", 7, format7, 52);
        CONST_WIDE = new Opcode("CONST_WIDE", 24, 24, "const-wide", 7, Format.Format51l, 52);
        CONST_WIDE_HIGH16 = new Opcode("CONST_WIDE_HIGH16", 25, 25, "const-wide/high16", 7, Format.Format21lh, 52);
        Format format8 = Format.Format21c;
        CONST_STRING = new Opcode("CONST_STRING", 26, 26, "const-string", 0, format8, 21);
        CONST_STRING_JUMBO = new Opcode("CONST_STRING_JUMBO", 27, 27, "const-string/jumbo", 0, Format.Format31c, 21);
        CONST_CLASS = new Opcode("CONST_CLASS", 28, 28, "const-class", 1, format8, 21);
        MONITOR_ENTER = new Opcode("MONITOR_ENTER", 29, 29, "monitor-enter", 7, format5, 5);
        MONITOR_EXIT = new Opcode("MONITOR_EXIT", 30, 30, "monitor-exit", 7, format5, 5);
        CHECK_CAST = new Opcode("CHECK_CAST", 31, 31, "check-cast", 1, format8, 21);
        Format format9 = Format.Format22c;
        INSTANCE_OF = new Opcode("INSTANCE_OF", 32, 32, "instance-of", 1, format9, 21);
        ARRAY_LENGTH = new Opcode("ARRAY_LENGTH", 33, 33, "array-length", 7, format2, 21);
        NEW_INSTANCE = new Opcode("NEW_INSTANCE", 34, 34, "new-instance", 1, format8, 21);
        NEW_ARRAY = new Opcode("NEW_ARRAY", 35, 35, "new-array", 1, format9, 21);
        Format format10 = Format.Format35c;
        FILLED_NEW_ARRAY = new Opcode("FILLED_NEW_ARRAY", 36, 36, "filled-new-array", 1, format10, 13);
        Format format11 = Format.Format3rc;
        FILLED_NEW_ARRAY_RANGE = new Opcode("FILLED_NEW_ARRAY_RANGE", 37, 37, "filled-new-array/range", 1, format11, 13);
        Format format12 = Format.Format31t;
        FILL_ARRAY_DATA = new Opcode("FILL_ARRAY_DATA", 38, 38, "fill-array-data", 7, format12, 4);
        THROW = new Opcode("THROW", 39, 39, "throw", 7, format5, 1);
        GOTO = new Opcode("GOTO", 40, 40, "goto", 7, Format.Format10t);
        GOTO_16 = new Opcode("GOTO_16", 41, 41, "goto/16", 7, Format.Format20t);
        GOTO_32 = new Opcode("GOTO_32", 42, 42, "goto/32", 7, Format.Format30t);
        PACKED_SWITCH = new Opcode("PACKED_SWITCH", 43, 43, "packed-switch", 7, format12, 4);
        SPARSE_SWITCH = new Opcode("SPARSE_SWITCH", 44, 44, "sparse-switch", 7, format12, 4);
        Format format13 = Format.Format23x;
        CMPL_FLOAT = new Opcode("CMPL_FLOAT", 45, 45, "cmpl-float", 7, format13, 20);
        CMPG_FLOAT = new Opcode("CMPG_FLOAT", 46, 46, "cmpg-float", 7, format13, 20);
        CMPL_DOUBLE = new Opcode("CMPL_DOUBLE", 47, 47, "cmpl-double", 7, format13, 20);
        CMPG_DOUBLE = new Opcode("CMPG_DOUBLE", 48, 48, "cmpg-double", 7, format13, 20);
        CMP_LONG = new Opcode("CMP_LONG", 49, 49, "cmp-long", 7, format13, 20);
        Format format14 = Format.Format22t;
        IF_EQ = new Opcode("IF_EQ", 50, 50, "if-eq", 7, format14, 4);
        IF_NE = new Opcode("IF_NE", 51, 51, "if-ne", 7, format14, 4);
        IF_LT = new Opcode("IF_LT", 52, 52, "if-lt", 7, format14, 4);
        IF_GE = new Opcode("IF_GE", 53, 53, "if-ge", 7, format14, 4);
        IF_GT = new Opcode("IF_GT", 54, 54, "if-gt", 7, format14, 4);
        IF_LE = new Opcode("IF_LE", 55, 55, "if-le", 7, format14, 4);
        Format format15 = Format.Format21t;
        IF_EQZ = new Opcode("IF_EQZ", 56, 56, "if-eqz", 7, format15, 4);
        IF_NEZ = new Opcode("IF_NEZ", 57, 57, "if-nez", 7, format15, 4);
        IF_LTZ = new Opcode("IF_LTZ", 58, 58, "if-ltz", 7, format15, 4);
        IF_GEZ = new Opcode("IF_GEZ", 59, 59, "if-gez", 7, format15, 4);
        IF_GTZ = new Opcode("IF_GTZ", 60, 60, "if-gtz", 7, format15, 4);
        IF_LEZ = new Opcode("IF_LEZ", 61, 61, "if-lez", 7, format15, 4);
        AGET = new Opcode("AGET", 62, 68, "aget", 7, format13, 21);
        AGET_WIDE = new Opcode("AGET_WIDE", 63, 69, "aget-wide", 7, format13, 53);
        AGET_OBJECT = new Opcode("AGET_OBJECT", 64, 70, "aget-object", 7, format13, 21);
        AGET_BOOLEAN = new Opcode("AGET_BOOLEAN", 65, 71, "aget-boolean", 7, format13, 21);
        AGET_BYTE = new Opcode("AGET_BYTE", 66, 72, "aget-byte", 7, format13, 21);
        AGET_CHAR = new Opcode("AGET_CHAR", 67, 73, "aget-char", 7, format13, 21);
        AGET_SHORT = new Opcode("AGET_SHORT", 68, 74, "aget-short", 7, format13, 21);
        APUT = new Opcode("APUT", 69, 75, "aput", 7, format13, 5);
        APUT_WIDE = new Opcode("APUT_WIDE", 70, 76, "aput-wide", 7, format13, 5);
        APUT_OBJECT = new Opcode("APUT_OBJECT", 71, 77, "aput-object", 7, format13, 5);
        APUT_BOOLEAN = new Opcode("APUT_BOOLEAN", 72, 78, "aput-boolean", 7, format13, 5);
        APUT_BYTE = new Opcode("APUT_BYTE", 73, 79, "aput-byte", 7, format13, 5);
        APUT_CHAR = new Opcode("APUT_CHAR", 74, 80, "aput-char", 7, format13, 5);
        APUT_SHORT = new Opcode("APUT_SHORT", 75, 81, "aput-short", 7, format13, 5);
        IGET = new Opcode("IGET", 76, 82, "iget", 2, format9, 21);
        IGET_WIDE = new Opcode("IGET_WIDE", 77, 83, "iget-wide", 2, format9, 53);
        IGET_OBJECT = new Opcode("IGET_OBJECT", 78, 84, "iget-object", 2, format9, 21);
        IGET_BOOLEAN = new Opcode("IGET_BOOLEAN", 79, 85, "iget-boolean", 2, format9, 21);
        IGET_BYTE = new Opcode("IGET_BYTE", 80, 86, "iget-byte", 2, format9, 21);
        IGET_CHAR = new Opcode("IGET_CHAR", 81, 87, "iget-char", 2, format9, 21);
        IGET_SHORT = new Opcode("IGET_SHORT", 82, 88, "iget-short", 2, format9, 21);
        IPUT = new Opcode("IPUT", 83, 89, "iput", 2, format9, 5);
        IPUT_WIDE = new Opcode("IPUT_WIDE", 84, 90, "iput-wide", 2, format9, 5);
        IPUT_OBJECT = new Opcode("IPUT_OBJECT", 85, 91, "iput-object", 2, format9, 5);
        IPUT_BOOLEAN = new Opcode("IPUT_BOOLEAN", 86, 92, "iput-boolean", 2, format9, 5);
        IPUT_BYTE = new Opcode("IPUT_BYTE", 87, 93, "iput-byte", 2, format9, 5);
        IPUT_CHAR = new Opcode("IPUT_CHAR", 88, 94, "iput-char", 2, format9, 5);
        IPUT_SHORT = new Opcode("IPUT_SHORT", 89, 95, "iput-short", 2, format9, 5);
        SGET = new Opcode("SGET", 90, 96, "sget", 2, format8, 277);
        SGET_WIDE = new Opcode("SGET_WIDE", 91, 97, "sget-wide", 2, format8, 309);
        SGET_OBJECT = new Opcode("SGET_OBJECT", 92, 98, "sget-object", 2, format8, 277);
        SGET_BOOLEAN = new Opcode("SGET_BOOLEAN", 93, 99, "sget-boolean", 2, format8, 277);
        SGET_BYTE = new Opcode("SGET_BYTE", 94, 100, "sget-byte", 2, format8, 277);
        SGET_CHAR = new Opcode("SGET_CHAR", 95, 101, "sget-char", 2, format8, 277);
        SGET_SHORT = new Opcode("SGET_SHORT", 96, 102, "sget-short", 2, format8, 277);
        SPUT = new Opcode("SPUT", 97, 103, "sput", 2, format8, 261);
        SPUT_WIDE = new Opcode("SPUT_WIDE", 98, 104, "sput-wide", 2, format8, 261);
        SPUT_OBJECT = new Opcode("SPUT_OBJECT", 99, 105, "sput-object", 2, format8, 261);
        SPUT_BOOLEAN = new Opcode("SPUT_BOOLEAN", 100, 106, "sput-boolean", 2, format8, 261);
        SPUT_BYTE = new Opcode("SPUT_BYTE", 101, 107, "sput-byte", 2, format8, 261);
        SPUT_CHAR = new Opcode("SPUT_CHAR", 102, 108, "sput-char", 2, format8, 261);
        SPUT_SHORT = new Opcode("SPUT_SHORT", 103, 109, "sput-short", 2, format8, 261);
        INVOKE_VIRTUAL = new Opcode("INVOKE_VIRTUAL", 104, 110, "invoke-virtual", 3, format10, 13);
        INVOKE_SUPER = new Opcode("INVOKE_SUPER", 105, R.styleable.AppCompatTheme_textColorSearchUrl, "invoke-super", 3, format10, 13);
        INVOKE_DIRECT = new Opcode("INVOKE_DIRECT", 106, 112, "invoke-direct", 3, format10, 1037);
        INVOKE_STATIC = new Opcode("INVOKE_STATIC", 107, R.styleable.AppCompatTheme_toolbarStyle, "invoke-static", 3, format10, 13);
        INVOKE_INTERFACE = new Opcode("INVOKE_INTERFACE", 108, R.styleable.AppCompatTheme_tooltipForegroundColor, "invoke-interface", 3, format10, 13);
        INVOKE_VIRTUAL_RANGE = new Opcode("INVOKE_VIRTUAL_RANGE", 109, 116, "invoke-virtual/range", 3, format11, 13);
        INVOKE_SUPER_RANGE = new Opcode("INVOKE_SUPER_RANGE", 110, R.styleable.AppCompatTheme_windowActionBar, "invoke-super/range", 3, format11, 13);
        INVOKE_DIRECT_RANGE = new Opcode("INVOKE_DIRECT_RANGE", R.styleable.AppCompatTheme_textColorSearchUrl, R.styleable.AppCompatTheme_windowActionBarOverlay, "invoke-direct/range", 3, format11, 1037);
        INVOKE_STATIC_RANGE = new Opcode("INVOKE_STATIC_RANGE", 112, R.styleable.AppCompatTheme_windowActionModeOverlay, "invoke-static/range", 3, format11, 13);
        INVOKE_INTERFACE_RANGE = new Opcode("INVOKE_INTERFACE_RANGE", R.styleable.AppCompatTheme_toolbarStyle, 120, "invoke-interface/range", 3, format11, 13);
        NEG_INT = new Opcode("NEG_INT", R.styleable.AppCompatTheme_tooltipForegroundColor, R.styleable.AppCompatTheme_windowFixedWidthMinor, "neg-int", 7, format2, 20);
        NOT_INT = new Opcode("NOT_INT", R.styleable.AppCompatTheme_tooltipFrameBackground, 124, "not-int", 7, format2, 20);
        NEG_LONG = new Opcode("NEG_LONG", 116, R.styleable.AppCompatTheme_windowMinWidthMinor, "neg-long", 7, format2, 52);
        NOT_LONG = new Opcode("NOT_LONG", R.styleable.AppCompatTheme_windowActionBar, R.styleable.AppCompatTheme_windowNoTitle, "not-long", 7, format2, 52);
        NEG_FLOAT = new Opcode("NEG_FLOAT", R.styleable.AppCompatTheme_windowActionBarOverlay, 127, "neg-float", 7, format2, 20);
        NEG_DOUBLE = new Opcode("NEG_DOUBLE", R.styleable.AppCompatTheme_windowActionModeOverlay, VOLATILE_FIELD_ACCESSOR, "neg-double", 7, format2, 52);
        INT_TO_LONG = new Opcode("INT_TO_LONG", 120, 129, "int-to-long", 7, format2, 52);
        INT_TO_FLOAT = new Opcode("INT_TO_FLOAT", R.styleable.AppCompatTheme_windowFixedHeightMinor, 130, "int-to-float", 7, format2, 20);
        INT_TO_DOUBLE = new Opcode("INT_TO_DOUBLE", R.styleable.AppCompatTheme_windowFixedWidthMajor, 131, "int-to-double", 7, format2, 52);
        LONG_TO_INT = new Opcode("LONG_TO_INT", R.styleable.AppCompatTheme_windowFixedWidthMinor, 132, "long-to-int", 7, format2, 20);
        LONG_TO_FLOAT = new Opcode("LONG_TO_FLOAT", 124, 133, "long-to-float", 7, format2, 20);
        LONG_TO_DOUBLE = new Opcode("LONG_TO_DOUBLE", R.styleable.AppCompatTheme_windowMinWidthMinor, 134, "long-to-double", 7, format2, 52);
        FLOAT_TO_INT = new Opcode("FLOAT_TO_INT", R.styleable.AppCompatTheme_windowNoTitle, 135, "float-to-int", 7, format2, 20);
        FLOAT_TO_LONG = new Opcode("FLOAT_TO_LONG", 127, 136, "float-to-long", 7, format2, 52);
        FLOAT_TO_DOUBLE = new Opcode("FLOAT_TO_DOUBLE", VOLATILE_FIELD_ACCESSOR, 137, "float-to-double", 7, format2, 52);
        DOUBLE_TO_INT = new Opcode("DOUBLE_TO_INT", 129, 138, "double-to-int", 7, format2, 20);
        DOUBLE_TO_LONG = new Opcode("DOUBLE_TO_LONG", 130, 139, "double-to-long", 7, format2, 52);
        DOUBLE_TO_FLOAT = new Opcode("DOUBLE_TO_FLOAT", 131, 140, "double-to-float", 7, format2, 20);
        INT_TO_BYTE = new Opcode("INT_TO_BYTE", 132, 141, "int-to-byte", 7, format2, 20);
        INT_TO_CHAR = new Opcode("INT_TO_CHAR", 133, 142, "int-to-char", 7, format2, 20);
        INT_TO_SHORT = new Opcode("INT_TO_SHORT", 134, 143, "int-to-short", 7, format2, 20);
        ADD_INT = new Opcode("ADD_INT", 135, 144, "add-int", 7, format13, 20);
        SUB_INT = new Opcode("SUB_INT", 136, 145, "sub-int", 7, format13, 20);
        MUL_INT = new Opcode("MUL_INT", 137, 146, "mul-int", 7, format13, 20);
        DIV_INT = new Opcode("DIV_INT", 138, 147, "div-int", 7, format13, 21);
        REM_INT = new Opcode("REM_INT", 139, 148, "rem-int", 7, format13, 21);
        AND_INT = new Opcode("AND_INT", 140, 149, "and-int", 7, format13, 20);
        OR_INT = new Opcode("OR_INT", 141, 150, "or-int", 7, format13, 20);
        XOR_INT = new Opcode("XOR_INT", 142, 151, "xor-int", 7, format13, 20);
        SHL_INT = new Opcode("SHL_INT", 143, 152, "shl-int", 7, format13, 20);
        SHR_INT = new Opcode("SHR_INT", 144, 153, "shr-int", 7, format13, 20);
        USHR_INT = new Opcode("USHR_INT", 145, 154, "ushr-int", 7, format13, 20);
        ADD_LONG = new Opcode("ADD_LONG", 146, 155, "add-long", 7, format13, 52);
        SUB_LONG = new Opcode("SUB_LONG", 147, 156, "sub-long", 7, format13, 52);
        MUL_LONG = new Opcode("MUL_LONG", 148, 157, "mul-long", 7, format13, 52);
        DIV_LONG = new Opcode("DIV_LONG", 149, 158, "div-long", 7, format13, 53);
        REM_LONG = new Opcode("REM_LONG", 150, 159, "rem-long", 7, format13, 53);
        AND_LONG = new Opcode("AND_LONG", 151, 160, "and-long", 7, format13, 52);
        OR_LONG = new Opcode("OR_LONG", 152, 161, "or-long", 7, format13, 52);
        XOR_LONG = new Opcode("XOR_LONG", 153, 162, "xor-long", 7, format13, 52);
        SHL_LONG = new Opcode("SHL_LONG", 154, 163, "shl-long", 7, format13, 52);
        SHR_LONG = new Opcode("SHR_LONG", 155, 164, "shr-long", 7, format13, 52);
        USHR_LONG = new Opcode("USHR_LONG", 156, 165, "ushr-long", 7, format13, 52);
        ADD_FLOAT = new Opcode("ADD_FLOAT", 157, 166, "add-float", 7, format13, 20);
        SUB_FLOAT = new Opcode("SUB_FLOAT", 158, 167, "sub-float", 7, format13, 20);
        MUL_FLOAT = new Opcode("MUL_FLOAT", 159, 168, "mul-float", 7, format13, 20);
        DIV_FLOAT = new Opcode("DIV_FLOAT", 160, 169, "div-float", 7, format13, 20);
        REM_FLOAT = new Opcode("REM_FLOAT", 161, 170, "rem-float", 7, format13, 20);
        ADD_DOUBLE = new Opcode("ADD_DOUBLE", 162, 171, "add-double", 7, format13, 52);
        SUB_DOUBLE = new Opcode("SUB_DOUBLE", 163, 172, "sub-double", 7, format13, 52);
        MUL_DOUBLE = new Opcode("MUL_DOUBLE", 164, 173, "mul-double", 7, format13, 52);
        DIV_DOUBLE = new Opcode("DIV_DOUBLE", 165, 174, "div-double", 7, format13, 52);
        REM_DOUBLE = new Opcode("REM_DOUBLE", 166, 175, "rem-double", 7, format13, 52);
        ADD_INT_2ADDR = new Opcode("ADD_INT_2ADDR", 167, 176, "add-int/2addr", 7, format2, 20);
        SUB_INT_2ADDR = new Opcode("SUB_INT_2ADDR", 168, 177, "sub-int/2addr", 7, format2, 20);
        MUL_INT_2ADDR = new Opcode("MUL_INT_2ADDR", 169, 178, "mul-int/2addr", 7, format2, 20);
        DIV_INT_2ADDR = new Opcode("DIV_INT_2ADDR", 170, 179, "div-int/2addr", 7, format2, 21);
        REM_INT_2ADDR = new Opcode("REM_INT_2ADDR", 171, 180, "rem-int/2addr", 7, format2, 21);
        AND_INT_2ADDR = new Opcode("AND_INT_2ADDR", 172, 181, "and-int/2addr", 7, format2, 20);
        OR_INT_2ADDR = new Opcode("OR_INT_2ADDR", 173, 182, "or-int/2addr", 7, format2, 20);
        XOR_INT_2ADDR = new Opcode("XOR_INT_2ADDR", 174, 183, "xor-int/2addr", 7, format2, 20);
        SHL_INT_2ADDR = new Opcode("SHL_INT_2ADDR", 175, 184, "shl-int/2addr", 7, format2, 20);
        SHR_INT_2ADDR = new Opcode("SHR_INT_2ADDR", 176, 185, "shr-int/2addr", 7, format2, 20);
        USHR_INT_2ADDR = new Opcode("USHR_INT_2ADDR", 177, 186, "ushr-int/2addr", 7, format2, 20);
        ADD_LONG_2ADDR = new Opcode("ADD_LONG_2ADDR", 178, 187, "add-long/2addr", 7, format2, 52);
        SUB_LONG_2ADDR = new Opcode("SUB_LONG_2ADDR", 179, 188, "sub-long/2addr", 7, format2, 52);
        MUL_LONG_2ADDR = new Opcode("MUL_LONG_2ADDR", 180, 189, "mul-long/2addr", 7, format2, 52);
        DIV_LONG_2ADDR = new Opcode("DIV_LONG_2ADDR", 181, 190, "div-long/2addr", 7, format2, 53);
        REM_LONG_2ADDR = new Opcode("REM_LONG_2ADDR", 182, 191, "rem-long/2addr", 7, format2, 53);
        AND_LONG_2ADDR = new Opcode("AND_LONG_2ADDR", 183, 192, "and-long/2addr", 7, format2, 52);
        OR_LONG_2ADDR = new Opcode("OR_LONG_2ADDR", 184, 193, "or-long/2addr", 7, format2, 52);
        XOR_LONG_2ADDR = new Opcode("XOR_LONG_2ADDR", 185, 194, "xor-long/2addr", 7, format2, 52);
        SHL_LONG_2ADDR = new Opcode("SHL_LONG_2ADDR", 186, 195, "shl-long/2addr", 7, format2, 52);
        SHR_LONG_2ADDR = new Opcode("SHR_LONG_2ADDR", 187, 196, "shr-long/2addr", 7, format2, 52);
        USHR_LONG_2ADDR = new Opcode("USHR_LONG_2ADDR", 188, 197, "ushr-long/2addr", 7, format2, 52);
        ADD_FLOAT_2ADDR = new Opcode("ADD_FLOAT_2ADDR", 189, 198, "add-float/2addr", 7, format2, 20);
        SUB_FLOAT_2ADDR = new Opcode("SUB_FLOAT_2ADDR", 190, 199, "sub-float/2addr", 7, format2, 20);
        MUL_FLOAT_2ADDR = new Opcode("MUL_FLOAT_2ADDR", 191, 200, "mul-float/2addr", 7, format2, 20);
        DIV_FLOAT_2ADDR = new Opcode("DIV_FLOAT_2ADDR", 192, 201, "div-float/2addr", 7, format2, 20);
        REM_FLOAT_2ADDR = new Opcode("REM_FLOAT_2ADDR", 193, 202, "rem-float/2addr", 7, format2, 20);
        ADD_DOUBLE_2ADDR = new Opcode("ADD_DOUBLE_2ADDR", 194, 203, "add-double/2addr", 7, format2, 52);
        SUB_DOUBLE_2ADDR = new Opcode("SUB_DOUBLE_2ADDR", 195, 204, "sub-double/2addr", 7, format2, 52);
        MUL_DOUBLE_2ADDR = new Opcode("MUL_DOUBLE_2ADDR", 196, 205, "mul-double/2addr", 7, format2, 52);
        DIV_DOUBLE_2ADDR = new Opcode("DIV_DOUBLE_2ADDR", 197, 206, "div-double/2addr", 7, format2, 52);
        REM_DOUBLE_2ADDR = new Opcode("REM_DOUBLE_2ADDR", 198, 207, "rem-double/2addr", 7, format2, 52);
        Format format16 = Format.Format22s;
        ADD_INT_LIT16 = new Opcode("ADD_INT_LIT16", 199, 208, "add-int/lit16", 7, format16, 20);
        RSUB_INT = new Opcode("RSUB_INT", 200, 209, "rsub-int", 7, format16, 20);
        MUL_INT_LIT16 = new Opcode("MUL_INT_LIT16", 201, 210, "mul-int/lit16", 7, format16, 20);
        DIV_INT_LIT16 = new Opcode("DIV_INT_LIT16", 202, 211, "div-int/lit16", 7, format16, 21);
        REM_INT_LIT16 = new Opcode("REM_INT_LIT16", 203, 212, "rem-int/lit16", 7, format16, 21);
        AND_INT_LIT16 = new Opcode("AND_INT_LIT16", 204, 213, "and-int/lit16", 7, format16, 20);
        OR_INT_LIT16 = new Opcode("OR_INT_LIT16", 205, 214, "or-int/lit16", 7, format16, 20);
        XOR_INT_LIT16 = new Opcode("XOR_INT_LIT16", 206, 215, "xor-int/lit16", 7, format16, 20);
        Format format17 = Format.Format22b;
        ADD_INT_LIT8 = new Opcode("ADD_INT_LIT8", 207, 216, "add-int/lit8", 7, format17, 20);
        RSUB_INT_LIT8 = new Opcode("RSUB_INT_LIT8", 208, 217, "rsub-int/lit8", 7, format17, 20);
        MUL_INT_LIT8 = new Opcode("MUL_INT_LIT8", 209, 218, "mul-int/lit8", 7, format17, 20);
        DIV_INT_LIT8 = new Opcode("DIV_INT_LIT8", 210, 219, "div-int/lit8", 7, format17, 21);
        REM_INT_LIT8 = new Opcode("REM_INT_LIT8", 211, 220, "rem-int/lit8", 7, format17, 21);
        AND_INT_LIT8 = new Opcode("AND_INT_LIT8", 212, 221, "and-int/lit8", 7, format17, 20);
        OR_INT_LIT8 = new Opcode("OR_INT_LIT8", 213, 222, "or-int/lit8", 7, format17, 20);
        XOR_INT_LIT8 = new Opcode("XOR_INT_LIT8", 214, 223, "xor-int/lit8", 7, format17, 20);
        SHL_INT_LIT8 = new Opcode("SHL_INT_LIT8", 215, 224, "shl-int/lit8", 7, format17, 20);
        SHR_INT_LIT8 = new Opcode("SHR_INT_LIT8", 216, 225, "shr-int/lit8", 7, format17, 20);
        USHR_INT_LIT8 = new Opcode("USHR_INT_LIT8", 217, 226, "ushr-int/lit8", 7, format17, 20);
        IGET_VOLATILE = new Opcode("IGET_VOLATILE", 218, firstApi(227, 9), "iget-volatile", 2, format9, 151);
        IPUT_VOLATILE = new Opcode("IPUT_VOLATILE", 219, firstApi(228, 9), "iput-volatile", 2, format9, 135);
        SGET_VOLATILE = new Opcode("SGET_VOLATILE", 220, firstApi(229, 9), "sget-volatile", 2, format8, 407);
        SPUT_VOLATILE = new Opcode("SPUT_VOLATILE", 221, firstApi(230, 9), "sput-volatile", 2, format8, 391);
        IGET_OBJECT_VOLATILE = new Opcode("IGET_OBJECT_VOLATILE", 222, firstApi(231, 9), "iget-object-volatile", 2, format9, 151);
        IGET_WIDE_VOLATILE = new Opcode("IGET_WIDE_VOLATILE", 223, firstApi(232, 9), "iget-wide-volatile", 2, format9, 183);
        IPUT_WIDE_VOLATILE = new Opcode("IPUT_WIDE_VOLATILE", 224, firstApi(233, 9), "iput-wide-volatile", 2, format9, 135);
        SGET_WIDE_VOLATILE = new Opcode("SGET_WIDE_VOLATILE", 225, firstApi(234, 9), "sget-wide-volatile", 2, format8, 439);
        SPUT_WIDE_VOLATILE = new Opcode("SPUT_WIDE_VOLATILE", 226, firstApi(235, 9), "sput-wide-volatile", 2, format8, 391);
        THROW_VERIFICATION_ERROR = new Opcode("THROW_VERIFICATION_ERROR", 227, firstApi(237, 5), "throw-verification-error", 7, Format.Format20bc, 3);
        EXECUTE_INLINE = new Opcode("EXECUTE_INLINE", 228, allApis(238), "execute-inline", 7, Format.Format35mi, 15);
        EXECUTE_INLINE_RANGE = new Opcode("EXECUTE_INLINE_RANGE", 229, firstApi(239, 8), "execute-inline/range", 7, Format.Format3rmi, 15);
        INVOKE_DIRECT_EMPTY = new Opcode("INVOKE_DIRECT_EMPTY", 230, lastApi(240, 13), "invoke-direct-empty", 3, format10, 1039);
        INVOKE_OBJECT_INIT_RANGE = new Opcode("INVOKE_OBJECT_INIT_RANGE", 231, firstApi(240, 14), "invoke-object-init/range", 3, format11, 1039);
        RETURN_VOID_BARRIER = new Opcode("RETURN_VOID_BARRIER", 232, combine(firstApi(241, 11), lastArtVersion(R.styleable.AppCompatTheme_tooltipFrameBackground, 59)), "return-void-barrier", 7, format, 2);
        RETURN_VOID_NO_BARRIER = new Opcode("RETURN_VOID_NO_BARRIER", 233, firstArtVersion(R.styleable.AppCompatTheme_tooltipFrameBackground, 60), "return-void-no-barrier", 7, format, 2);
        List<VersionConstraint> listCombine = combine(allApis(242), allArtVersions(227));
        Format format18 = Format.Format22cs;
        IGET_QUICK = new Opcode("IGET_QUICK", 234, listCombine, "iget-quick", 7, format18, 87);
        IGET_WIDE_QUICK = new Opcode("IGET_WIDE_QUICK", 235, combine(allApis(243), allArtVersions(228)), "iget-wide-quick", 7, format18, R.styleable.AppCompatTheme_windowActionModeOverlay);
        IGET_OBJECT_QUICK = new Opcode("IGET_OBJECT_QUICK", 236, combine(allApis(244), allArtVersions(229)), "iget-object-quick", 7, format18, 87);
        IPUT_QUICK = new Opcode("IPUT_QUICK", 237, combine(allApis(245), allArtVersions(230)), "iput-quick", 7, format18, 71);
        IPUT_WIDE_QUICK = new Opcode("IPUT_WIDE_QUICK", 238, combine(allApis(246), allArtVersions(231)), "iput-wide-quick", 7, format18, 71);
        IPUT_OBJECT_QUICK = new Opcode("IPUT_OBJECT_QUICK", 239, combine(allApis(247), allArtVersions(232)), "iput-object-quick", 7, format18, 71);
        IPUT_BOOLEAN_QUICK = new Opcode("IPUT_BOOLEAN_QUICK", 240, allArtVersions(235), "iput-boolean-quick", 7, format18, 71);
        IPUT_BYTE_QUICK = new Opcode("IPUT_BYTE_QUICK", 241, allArtVersions(236), "iput-byte-quick", 7, format18, 71);
        IPUT_CHAR_QUICK = new Opcode("IPUT_CHAR_QUICK", 242, allArtVersions(237), "iput-char-quick", 7, format18, 71);
        IPUT_SHORT_QUICK = new Opcode("IPUT_SHORT_QUICK", 243, allArtVersions(238), "iput-short-quick", 7, format18, 71);
        IGET_BOOLEAN_QUICK = new Opcode("IGET_BOOLEAN_QUICK", 244, allArtVersions(239), "iget-boolean-quick", 7, format18, 87);
        IGET_BYTE_QUICK = new Opcode("IGET_BYTE_QUICK", 245, allArtVersions(240), "iget-byte-quick", 7, format18, 87);
        IGET_CHAR_QUICK = new Opcode("IGET_CHAR_QUICK", 246, allArtVersions(241), "iget-char-quick", 7, format18, 87);
        IGET_SHORT_QUICK = new Opcode("IGET_SHORT_QUICK", 247, allArtVersions(242), "iget-short-quick", 7, format18, 87);
        List<VersionConstraint> listCombine2 = combine(allApis(248), allArtVersions(233));
        Format format19 = Format.Format35ms;
        INVOKE_VIRTUAL_QUICK = new Opcode("INVOKE_VIRTUAL_QUICK", 248, listCombine2, "invoke-virtual-quick", 7, format19, 15);
        List<VersionConstraint> listCombine3 = combine(allApis(249), allArtVersions(234));
        Format format20 = Format.Format3rms;
        INVOKE_VIRTUAL_QUICK_RANGE = new Opcode("INVOKE_VIRTUAL_QUICK_RANGE", 249, listCombine3, "invoke-virtual-quick/range", 7, format20, 15);
        INVOKE_SUPER_QUICK = new Opcode("INVOKE_SUPER_QUICK", 250, lastApi(250, 25), "invoke-super-quick", 7, format19, 15);
        INVOKE_SUPER_QUICK_RANGE = new Opcode("INVOKE_SUPER_QUICK_RANGE", 251, lastApi(251, 25), "invoke-super-quick/range", 7, format20, 15);
        IPUT_OBJECT_VOLATILE = new Opcode("IPUT_OBJECT_VOLATILE", 252, firstApi(252, 9), "iput-object-volatile", 2, format9, 135);
        SGET_OBJECT_VOLATILE = new Opcode("SGET_OBJECT_VOLATILE", 253, firstApi(253, 9), "sget-object-volatile", 2, format8, 407);
        SPUT_OBJECT_VOLATILE = new Opcode("SPUT_OBJECT_VOLATILE", 254, betweenApi(254, 9, 19), "sput-object-volatile", 2, format8, 391);
        PACKED_SWITCH_PAYLOAD = new Opcode("PACKED_SWITCH_PAYLOAD", 255, 256, "packed-switch-payload", 7, Format.PackedSwitchPayload, 0);
        SPARSE_SWITCH_PAYLOAD = new Opcode("SPARSE_SWITCH_PAYLOAD", 256, JUMBO_OPCODE, "sparse-switch-payload", 7, Format.SparseSwitchPayload, 0);
        ARRAY_PAYLOAD = new Opcode("ARRAY_PAYLOAD", 257, 768, "array-payload", 7, Format.ArrayPayload, 0);
        INVOKE_POLYMORPHIC = new Opcode("INVOKE_POLYMORPHIC", AndroidBinXmlParser.Chunk.RES_XML_TYPE_START_ELEMENT, firstArtVersion(250, 87), "invoke-polymorphic", 3, 4, Format.Format45cc, 13);
        INVOKE_POLYMORPHIC_RANGE = new Opcode("INVOKE_POLYMORPHIC_RANGE", AndroidBinXmlParser.Chunk.RES_XML_TYPE_END_ELEMENT, firstArtVersion(251, 87), "invoke-polymorphic/range", 3, 4, Format.Format4rcc, 13);
        INVOKE_CUSTOM = new Opcode("INVOKE_CUSTOM", 260, firstArtVersion(252, R.styleable.AppCompatTheme_textColorSearchUrl), "invoke-custom", 5, format10, 13);
        INVOKE_CUSTOM_RANGE = new Opcode("INVOKE_CUSTOM_RANGE", 261, firstArtVersion(253, R.styleable.AppCompatTheme_textColorSearchUrl), "invoke-custom/range", 5, format11, 13);
        CONST_METHOD_HANDLE = new Opcode("CONST_METHOD_HANDLE", 262, firstArtVersion(254, 134), "const-method-handle", 6, format8, 21);
        CONST_METHOD_TYPE = new Opcode("CONST_METHOD_TYPE", 263, firstArtVersion(255, 134), "const-method-type", 4, format8, 21);
        $VALUES = $values();
    }

    private Opcode(String str, int i, int i2, String str2, int i3, Format format) {
        this(str, i, i2, str2, i3, format, 0);
    }

    private static List<VersionConstraint> allApis(int i) {
        return C1465.m5261(new VersionConstraint(C1409.m5101(), C1409.m5108(0, 0), i));
    }

    private static List<VersionConstraint> allArtVersions(int i) {
        return C1465.m5261(new VersionConstraint(C1409.m5108(0, 0), C1409.m5101(), i));
    }

    private static List<VersionConstraint> allVersions(int i) {
        return C1465.m5261(new VersionConstraint(C1409.m5101(), C1409.m5101(), i));
    }

    private static List<VersionConstraint> betweenApi(int i, int i2, int i3) {
        return C1465.m5261(new VersionConstraint(C1409.m5104(Integer.valueOf(i2), Integer.valueOf(i3)), C1409.m5108(0, 0), i));
    }

    private static List<VersionConstraint> combine(List<VersionConstraint>... listArr) {
        ArrayList arrayListM5258 = C1465.m5258();
        for (List<VersionConstraint> list : listArr) {
            arrayListM5258.addAll(list);
        }
        return arrayListM5258;
    }

    private static List<VersionConstraint> firstApi(int i, int i2) {
        return C1465.m5261(new VersionConstraint(C1409.m5102(Integer.valueOf(i2)), C1409.m5108(0, 0), i));
    }

    private static List<VersionConstraint> firstArtVersion(int i, int i2) {
        return C1465.m5261(new VersionConstraint(C1409.m5108(0, 0), C1409.m5102(Integer.valueOf(i2)), i));
    }

    private static List<VersionConstraint> lastApi(int i, int i2) {
        return C1465.m5261(new VersionConstraint(C1409.m5103(Integer.valueOf(i2)), C1409.m5108(0, 0), i));
    }

    private static List<VersionConstraint> lastArtVersion(int i, int i2) {
        return C1465.m5261(new VersionConstraint(C1409.m5108(0, 0), C1409.m5103(Integer.valueOf(i2)), i));
    }

    private static int maxApi(int i) {
        return i << 16;
    }

    private static int minApi(int i) {
        return (i & InternalZipConstants.MAX_ALLOWED_ZIP_COMMENT_LENGTH) | ALL_APIS;
    }

    public static Opcode valueOf(String str) {
        return (Opcode) Enum.valueOf(Opcode.class, str);
    }

    public static Opcode[] values() {
        return (Opcode[]) $VALUES.clone();
    }

    public final boolean canContinue() {
        return (this.flags & 4) != 0;
    }

    public final boolean canInitializeReference() {
        return (this.flags & 1024) != 0;
    }

    public final boolean canThrow() {
        return (this.flags & 1) != 0;
    }

    public final boolean isJumboOpcode() {
        return (this.flags & JUMBO_OPCODE) != 0;
    }

    public final boolean isQuickFieldaccessor() {
        return (this.flags & 64) != 0;
    }

    public final boolean isStaticFieldAccessor() {
        return (this.flags & 256) != 0;
    }

    public final boolean isVolatileFieldAccessor() {
        return (this.flags & VOLATILE_FIELD_ACCESSOR) != 0;
    }

    public final boolean odexOnly() {
        return (this.flags & 2) != 0;
    }

    public final boolean setsRegister() {
        return (this.flags & 16) != 0;
    }

    public final boolean setsResult() {
        return (this.flags & 8) != 0;
    }

    public final boolean setsWideRegister() {
        return (this.flags & 32) != 0;
    }

    private Opcode(String str, int i, int i2, String str2, int i3, Format format, int i4) {
        this(str, i, allVersions(i2), str2, i3, format, i4);
    }

    private Opcode(String str, int i, List list, String str2, int i2, Format format, int i3) {
        this(str, i, list, str2, i2, -1, format, i3);
    }

    private Opcode(String str, int i, List list, String str2, int i2, int i3, Format format, int i4) {
        C1475.C1476 c1476M5271 = C1475.m5271();
        C1475.C1476 c1476M52712 = C1475.m5271();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            VersionConstraint versionConstraint = (VersionConstraint) it.next();
            if (!versionConstraint.apiRange.m5115()) {
                c1476M5271.m5274(versionConstraint.apiRange, Short.valueOf((short) versionConstraint.opcodeValue));
            }
            if (!versionConstraint.artVersionRange.m5115()) {
                c1476M52712.m5274(versionConstraint.artVersionRange, Short.valueOf((short) versionConstraint.opcodeValue));
            }
        }
        this.apiToValueMap = c1476M5271.m5273();
        this.artVersionToValueMap = c1476M52712.m5273();
        this.name = str2;
        this.referenceType = i2;
        this.referenceType2 = i3;
        this.format = format;
        this.flags = i4;
    }
}
