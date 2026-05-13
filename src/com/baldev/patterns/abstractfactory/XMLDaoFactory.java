package com.baldev.patterns.abstractfactory;

public class XMLDaoFactory extends DaoAbstractFactory{
    @Override
    public Dao createDao(String type) {
        return switch (type){
            case "emp" -> new XMLEmpDao();
            case "dept" -> new XMLDeptDao();
            default -> null;
        };
    }
}
