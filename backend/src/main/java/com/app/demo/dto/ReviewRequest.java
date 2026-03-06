package com.app.demo.dto;

public class ReviewRequest {
    private Long userId;
    private Long companyId;
    private String title;
    private String pros;
    private String cons;
    private Integer ratingGeneral;
    private Integer workLifeBalance;
    private Integer cultureRating;
    private Boolean isCurrentEmployee;

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public Long getCompanyId() { return companyId; }
    public void setCompanyId(Long companyId) { this.companyId = companyId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getPros() { return pros; }
    public void setPros(String pros) { this.pros = pros; }

    public String getCons() { return cons; }
    public void setCons(String cons) { this.cons = cons; }

    public Integer getRatingGeneral() { return ratingGeneral; }
    public void setRatingGeneral(Integer ratingGeneral) { this.ratingGeneral = ratingGeneral; }

    public Integer getWorkLifeBalance() { return workLifeBalance; }
    public void setWorkLifeBalance(Integer workLifeBalance) { this.workLifeBalance = workLifeBalance; }

    public Integer getCultureRating() { return cultureRating; }
    public void setCultureRating(Integer cultureRating) { this.cultureRating = cultureRating; }

    public Boolean getIsCurrentEmployee() { return isCurrentEmployee; }
    public void setIsCurrentEmployee(Boolean isCurrentEmployee) { this.isCurrentEmployee = isCurrentEmployee; }
}
