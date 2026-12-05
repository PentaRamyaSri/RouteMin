
package com.routemin.RouteMinBackend.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(
    name = "subscription_usage",
    uniqueConstraints = {
        @UniqueConstraint(
            name = "uk_subscription_usage_period",
            columnNames = {
                "subscription_id",
                "period"
            }
        )
    }
)
@Getter
@Setter
@NoArgsConstructor
public class SubscriptionUsage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
        name = "subscription_id",
        nullable = false
    )
    private Subscription subscription;

    @Column(name = "period", nullable = false, length = 50)
    private String period;

    @Column(name = "monthly_credits", nullable = false)
    private Integer monthlyCredits;

    @Column(name = "monthly_used", nullable = false)
    private Integer monthlyUsed;

    @Column(name = "top_up_credits", nullable = false)
    private Integer topUpCredits;

    @Column(name = "top_up_used", nullable = false)
    private Integer topUpUsed;
}