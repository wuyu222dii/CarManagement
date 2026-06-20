package com.wfit.carmanagement.utils;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class QueryHelperTest {

    static class SampleFilter {
        private String name;
        private Integer status;
        private String empty;

        SampleFilter(String name, Integer status, String empty) {
            this.name = name;
            this.status = status;
            this.empty = empty;
        }
    }

    @Test
    void buildWrapperIgnoresNullAndEmpty() {
        SampleFilter filter = new SampleFilter("ModelX", 1, "");
        String sql = QueryHelper.buildWrapper(filter, SampleFilter.class).getSqlSegment();
        assertTrue(sql.contains("name"));
        assertTrue(sql.contains("status"));
        assertFalse(sql.contains("empty"));
    }

    @Test
    void pageUsesSafeDefaults() {
        assertEquals(1, QueryHelper.page(0, 0).getCurrent());
        assertEquals(10, QueryHelper.page(0, 0).getSize());
        assertEquals(2, QueryHelper.page(2, 20).getCurrent());
        assertEquals(20, QueryHelper.page(2, 20).getSize());
    }
}
