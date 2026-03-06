package com.app.demo.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.time.OffsetDateTime;
import java.util.List;

@Entity
@Table(name = "reviews")
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "company_id")
    private Company company;

    private String title;
    private String pros;
    private String cons;

    @Column(name = "rating_general")
    private Integer ratingGeneral;

    @Column(name = "work_life_balance")
    private Integer workLifeBalance;

    @Column(name = "culture_rating")
    private Integer cultureRating;

    @Column(name = "is_current_employee")
    private Boolean isCurrentEmployee;

    private String status;

    @Column(name = "published_at", insertable = false, updatable = false)
    private OffsetDateTime publishedAt;

    @JsonIgnore
    @OneToMany(mappedBy = "review")
    private List<HelpfulVote> helpfulVotes;

    public Review() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public Company getCompany() { return company; }
    public void setCompany(Company company) { this.company = company; }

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

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public OffsetDateTime getPublishedAt() { return publishedAt; }
    public void setPublishedAt(OffsetDateTime publishedAt) { this.publishedAt = publishedAt; }

    public List<HelpfulVote> getHelpfulVotes() { return helpfulVotes; }
    public void setHelpfulVotes(List<HelpfulVote> helpfulVotes) { this.helpfulVotes = helpfulVotes; }
}
