package com.binaryoptions.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "clicks")
public class Click {

    @Id
    private String id;

    private String affiliateLinkId;
    private String userId;
    private String ipAddress;
    private String userAgent;
    private String country;
    private String city;
    private String referrer;
    private boolean converted;
    private LocalDateTime clickedAt;

    public Click() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getAffiliateLinkId() { return affiliateLinkId; }
    public void setAffiliateLinkId(String affiliateLinkId) {
        this.affiliateLinkId = affiliateLinkId;
    }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getIpAddress() { return ipAddress; }
    public void setIpAddress(String ipAddress) { this.ipAddress = ipAddress; }

    public String getUserAgent() { return userAgent; }
    public void setUserAgent(String userAgent) { this.userAgent = userAgent; }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getReferrer() { return referrer; }
    public void setReferrer(String referrer) { this.referrer = referrer; }

    public boolean isConverted() { return converted; }
    public void setConverted(boolean converted) { this.converted = converted; }

    public LocalDateTime getClickedAt() { return clickedAt; }
    public void setClickedAt(LocalDateTime clickedAt) { this.clickedAt = clickedAt; }
}