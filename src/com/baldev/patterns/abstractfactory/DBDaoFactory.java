package com.baldev.patterns.abstractfactory;

public class DBDaoFactory extends DaoAbstractFactory{
    @Override
    public Dao createDao(String type) {
        return switch (type){
            case "emp" -> new DBEmpDao();
            case "dept" -> new DBDeptDao();
            default -> null;
        };
    }
}
