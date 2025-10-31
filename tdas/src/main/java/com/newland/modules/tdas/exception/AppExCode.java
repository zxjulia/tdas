package com.newland.modules.tdas.exception;

/**
 *
 */
@Deprecated
public class AppExCode extends org.fty.web.base.common.AppExCode{

    /**
     * 未知错误
     * 保留，但是不要在资源文件中配置国际化资源，
     * 对于需要把Exception中的错误原样抛出的，用此错误码
     */
    public final static String UNKNOWN = "9999";

    public static final String SUCCESS = "00";

    public static final String PARAMS_NULL = "7500";
    public static final String DEVICE_SN_NOT_FOUND = "7501";
    public static final String FAIL_LOAD_PUBLICKEY = "7502";
    public static final String MISS_SIGN_ELEMENTS = "7503";
    public static final String CHECK_SIGNATURE_FAIL = "7504";

    // =========================posp-tid errors code====================================================

    public static final String CAN_NOT_EDIT_TID = "8003";

    public static final String TID_BIND_BY_OTHER = "8004";

    public static final String BIND_DIFFERENT_MERCHANT = "8005";

    public static final String NOT_BELONG_ORGANIZATION = "8006";

    public static final String MID_BIND_BY_OTHER = "8007";

    public static final String MID_EXIST = "8009";

    public static final String REPEAT_BIND = "8010";

    public static final String OVER_BIND = "8011";

    public static final String TID_ALREADY_BIND = "8012";

    public static final String MISSING_PARAMETER = "89001";

}
