package com.examly.springapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class AttendanceLogStatus {
    @Id
    private Long statusId;
    public void setStatusId(Long statusId)
    {
        this.statusId = statusId;
    }
    public Long getStatusId()
    {
        return statusId;
    }
}
