package com.sqx.modules.talk.service;


import com.sqx.modules.talk.entity.GoodComment;

public interface GoodCommentService {

    GoodComment saveGoodComment(GoodComment goodsComment);

    void deleteGoodCommentById(Long id);


}
