package com.goslogic.orion.orionapi.dispatch.domain.model;

public class Delivery {

    private Long id;
    private Long stopId;
    private String description;
    private DeliveryStatus status;
    private String proofOfDelivery;
    private String notes;

    public Delivery() {}

    public Delivery(Long id, Long stopId, String description) {
        this.id = id;
        this.stopId = stopId;
        this.description = description;
        this.status = DeliveryStatus.PENDING;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getStopId() { return stopId; }
    public void setStopId(Long stopId) { this.stopId = stopId; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public DeliveryStatus getStatus() { return status; }
    public void setStatus(DeliveryStatus status) { this.status = status; }

    public String getProofOfDelivery() { return proofOfDelivery; }
    public void setProofOfDelivery(String proofOfDelivery) { this.proofOfDelivery = proofOfDelivery; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}
