package com.newland.modules.tdas.domain.datacollection.entity.format;

public interface DevStatusFormat <I, O> {

    O format(I in, int maxLength);
}
