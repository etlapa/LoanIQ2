package com.accenture.liq.beans.data.requirements;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

public class RequirementBean {

    final private Enum<?> name;
    final private FieldType type;
    final private String size;
    final private String columnAssoc;

    public RequirementBean(Enum<?> name, FieldType type, String size, String alias) {
        this.name = name;
        this.type = type;
        this.size = size;
        this.columnAssoc = alias;
    }

    public RequirementBean(Enum<?> name, FieldType type, int size, String alias) {
        this.name = name;
        this.type = type;
        this.size = Integer.toString(size);
        this.columnAssoc = alias;
    }

    public RequirementBean(Enum<?> name, FieldType type, double size, String alias) {
        this.name = name;
        this.type = type;
        this.size = Double.toString(size);
        this.columnAssoc = alias;
    }

    public Enum<?> getName() {
        return name;
    }

    public FieldType getType() {
        return type;
    }

    public String getSize() {
        return size;
    }

    public String getAlias() {
        return columnAssoc;
    }

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }

}
