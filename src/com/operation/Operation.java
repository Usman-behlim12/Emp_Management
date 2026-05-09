package com.operation;

import com.pojo.PojoEmp;
import com.pojo.PojoUser;

public interface Operation {
void register( PojoUser pojoUser);
void addEmp(PojoEmp pojoEmp);

void updateEmp(PojoEmp pojoEmp);
void deleteEmp(PojoEmp pojoEmp);
void showEmp(PojoEmp pojoEmp);
}
