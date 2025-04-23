package com.newland.modules.tdas.exception;

import org.springframework.http.HttpStatus;

/**
 * 应答状态
 */
public enum ResultStatus {
    SUCCESS(HttpStatus.OK, "00", "OK"),
    SYSTEM_ERROR(HttpStatus.SERVICE_UNAVAILABLE, "9999", "System error"),
	  TIMESTAMP_DEVIATES(HttpStatus.BAD_REQUEST, "7400", "Timestamp deviates"),
    PARAMS_NULL(HttpStatus.BAD_REQUEST, "7401", "Miss parameter {0}"),
    PARAMS_ERROR(HttpStatus.BAD_REQUEST,"7402","params error"),
    OBJECT_IS_EXIST(HttpStatus.BAD_REQUEST,"0011","{0} is exist"),
    OBJECT_NOT_EXIST(HttpStatus.BAD_REQUEST,"7403","{0} not exist"),
    DEVICE_SN_NOT_EXIST(HttpStatus.BAD_REQUEST, "7601", "Device serial number not exist"),
    DEVICE_INFO_INCOMPLETE(HttpStatus.BAD_REQUEST, "7602", "Information of Device Is Incomplete"),
    FAIL_LOAD_PUBLICKEY(HttpStatus.BAD_REQUEST,"7502", "Fail to load key of device"),
    MISS_SIGN_ELEMENTS(HttpStatus.BAD_REQUEST,"7503", "Miss signature info in request"),
    CHECK_SIGNATURE_FAIL(HttpStatus.UNAUTHORIZED,"7504", "Fail to check signature of request"),
    DEVICE_PUBLIC_KEY_NOT_FOUND(HttpStatus.BAD_REQUEST,"7505", "Public key of device is not found"),
    DEVICE_TIMESTAMPE_ERROR(HttpStatus.BAD_REQUEST,"7506", "Device time error"),
	  DEVICE_NOT_BIND(HttpStatus.BAD_REQUEST, "7507", "Device not bind"),
		GROUP_NOT_EXISTS(HttpStatus.BAD_REQUEST,"7508","group not exists"),
    FILE_NOT_FOUND(HttpStatus.BAD_REQUEST,"7509","file not found"),
    SERVER_CANT_USE(HttpStatus.BAD_REQUEST,"7510","Exceeded the terminal quantity limit"),

    FILE_NAME_INCORRECT(HttpStatus.BAD_REQUEST,"7512","file name incorrect"),
    NOT_SUPPORT_VERSION_FORMAT(HttpStatus.BAD_REQUEST,"7513","no support version format {0}"),
    FORBIDDEN_PUSH_CONNECTION(HttpStatus.FORBIDDEN, "7514", "Forbidden to connect pushing platform"),
    INVALID_OPERATOR(HttpStatus.BAD_REQUEST,"7415","Invalid operator"),
    REPLAY_ATTACK(HttpStatus.UNAUTHORIZED,"7416","Do not replay attack!"),
    CHECK_MAC_FAIL(HttpStatus.BAD_REQUEST, "7519", "Fail to check mac of request！")
    ;

    private HttpStatus httpStatus;
    private String code; //自定义code
    private String message; //自定义错误信息

    ResultStatus(HttpStatus httpStatus, String code, String message) {
        this.httpStatus = httpStatus;
        this.code = code;
        this.message = message;
    }

    public HttpStatus getHttpStatus() {
        return httpStatus;
    }

    public void setHttpStatus(HttpStatus httpStatus) {
        this.httpStatus = httpStatus;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
