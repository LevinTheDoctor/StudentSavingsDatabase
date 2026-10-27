package com.example.studentsaveingsdatabase.service.interfaces;

import java.util.List;


public interface CrudService<Patch_REQ,Post_REQ,Put_REQ, RES, ID > {

    RES create(Post_REQ req);

    RES update(Patch_REQ req);

    RES replace(Put_REQ req);

    void delete(ID id);

    RES findById(ID id);

    List<RES> findAll();
}
