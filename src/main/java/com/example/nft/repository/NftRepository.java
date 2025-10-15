package com.example.nft.repository;

import com.example.nft.entity.NftEntity;

import java.util.List;

public interface NftRepository {
    NftEntity save(NftEntity nftEntity);
    NftEntity findbyid(Long id);

    List<NftEntity> findAll();
    boolean delete(Long id);
    void update(Long id, NftEntity nftEntity);

}
