package com.novastack.promptpulse.model;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;
import java.util.List;
import jakarta.persistence.OneToMany;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.JoinTable;
import jakarta.persistence.JoinColumn;

@Entity
public class Engineer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "full_name")
    private String fullName;
    private String team;
    @Column(name = "monthly_token_limit")
    private Integer monthlyTokenLimit;
    private Boolean active;
    public Engineer() {
    }
    public Engineer(String fullName, String team,
                    Integer monthlyTokenLimit, Boolean active) {
        this.fullName = fullName;
        this.team = team;
        this.monthlyTokenLimit = monthlyTokenLimit;
        this.active = active;
    }
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getFullName() {
        return fullName;
    }
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getTeam() {
        return team;
    }
    public void setTeam(String team) {
        this.team = team;
    }
    public Integer getMonthlyTokenLimit() {
        return monthlyTokenLimit;
    }
    public void setMonthlyTokenLimit(Integer monthlyTokenLimit) {
        this.monthlyTokenLimit = monthlyTokenLimit;
    }
    public Boolean getActive() {
        return active;
    }
    public void setActive(Boolean active) {
        this.active = active;
    }
    @OneToMany(mappedBy = "engineer")
    private List<UsageLog> usageLogs;
    @ManyToMany
    @JoinTable(
        name = "engineer_models",
        joinColumns = @JoinColumn(name = "engineer_id"),
        inverseJoinColumns = @JoinColumn(name = "model_id")
    )
    private List<LlmModel> models;
}
