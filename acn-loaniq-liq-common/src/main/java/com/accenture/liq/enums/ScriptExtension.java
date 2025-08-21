package com.accenture.liq.enums;

public enum ScriptExtension {

    XQ("xq"), SQL("sql");

    private String fileExtension;

    private ScriptExtension(String fileExtension) {
        this.fileExtension = fileExtension;
    }

    public String getFileExtension() {
        return fileExtension;
    }
}
