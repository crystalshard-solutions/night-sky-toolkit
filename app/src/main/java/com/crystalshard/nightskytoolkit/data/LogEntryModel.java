package com.crystalshard.nightskytoolkit.data;

public class LogEntryModel {
    private String id;
    private String target;
    private String notes;
    private String conditions;
    private double beginDateJD;
    private double endDateJD;
    private int telescopeId;
    private int mountId;
    private int eyepieceId;
    private int barlowId;
    private int filterId;
    private int cameraId;
    private int locationId;
    private int miscEquipment1Id;
    private int miscEquipment2Id;
    private int miscEquipment3Id;

    // Construtor Completo
    public LogEntryModel(String id, String target, String notes, String conditions,
                         double beginDateJD, double endDateJD, int telescopeId,
                         int mountId, int eyepieceId, int barlowId, int filterId,
                         int cameraId, int locationId, int misc1, int misc2, int misc3) {
        this.id = id;
        this.target = target;
        this.notes = notes;
        this.conditions = conditions;
        this.beginDateJD = beginDateJD;
        this.endDateJD = endDateJD;
        this.telescopeId = telescopeId;
        this.mountId = mountId;
        this.eyepieceId = eyepieceId;
        this.barlowId = barlowId;
        this.filterId = filterId;
        this.cameraId = cameraId;
        this.locationId = locationId;
        this.miscEquipment1Id = misc1;
        this.miscEquipment2Id = misc2;
        this.miscEquipment3Id = misc3;
    }

    // Construtor simplificado para resultados de busca (usado no ViewLogEntriesFragment)
    public LogEntryModel(String id, String target, double beginDateJD, int locationId) {
        this.id = id;
        this.target = target;
        this.beginDateJD = beginDateJD;
        this.locationId = locationId;
    }

    // Getters
    public String getId() { return id; }
    public String getTarget() { return target; }
    public String getNotes() { return notes; }
    public String getConditions() { return conditions; }
    public double getBeginDateJD() { return beginDateJD; }
    public double getEndDateJD() { return endDateJD; }
    public int getTelescopeId() { return telescopeId; }
    public int getMountId() { return mountId; }
    public int getEyepieceId() { return eyepieceId; }
    public int getBarlowId() { return barlowId; }
    public int getFilterId() { return filterId; }
    public int getCameraId() { return cameraId; }
    public int getLocationId() { return locationId; }
    public int getMiscEquipment1Id() { return miscEquipment1Id; }
    public int getMiscEquipment2Id() { return miscEquipment2Id; }
    public int getMiscEquipment3Id() { return miscEquipment3Id; }

    // Setters (Úteis para manipulação de objetos em memória antes do salvamento)
    public void setId(String id) { this.id = id; }
    public void setTarget(String target) { this.target = target; }
    public void setNotes(String notes) { this.notes = notes; }
    public void setConditions(String conditions) { this.conditions = conditions; }
    public void setBeginDateJD(double beginDateJD) { this.beginDateJD = beginDateJD; }
    public void setEndDateJD(double endDateJD) { this.endDateJD = endDateJD; }
    public void setTelescopeId(int telescopeId) { this.telescopeId = telescopeId; }
    public void setMountId(int mountId) { this.mountId = mountId; }
    public void setEyepieceId(int eyepieceId) { this.eyepieceId = eyepieceId; }
    public void setBarlowId(int barlowId) { this.barlowId = barlowId; }
    public void setFilterId(int filterId) { this.filterId = filterId; }
    public void setCameraId(int cameraId) { this.cameraId = cameraId; }
    public void setLocationId(int locationId) { this.locationId = locationId; }
    public void setMiscEquipment1Id(int misc1) { this.miscEquipment1Id = misc1; }
    public void setMiscEquipment2Id(int misc2) { this.miscEquipment2Id = misc2; }
    public void setMiscEquipment3Id(int misc3) { this.miscEquipment3Id = misc3; }
}