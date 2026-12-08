package com.example.ayush.project.MirrorAndMuse.common.entity;

import java.time.LocalDateTime;

public abstract class SoftDeletableEntity extends BaseEntity{

    public LocalDateTime deletedAt;
}
