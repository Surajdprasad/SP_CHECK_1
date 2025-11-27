package com.example.demo.model;

import jakarta.persistence.*;

@Entity
public class Profile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false, unique=true)
    private String name;

    private String headerText;
    private String logoPath;
    @Column(length=2000)
    private String description;
    private String chatbotLink;
    private String theme; // optional theme name

    public Profile() {}

    // getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getHeaderText() { return headerText; }
    public void setHeaderText(String headerText) { this.headerText = headerText; }

    public String getLogoPath() { return logoPath; }
    public void setLogoPath(String logoPath) { this.logoPath = logoPath;}

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getChatbotLink() { return chatbotLink; }
    public void setChatbotLink(String chatbotLink) { this.chatbotLink = chatbotLink; }

    public String getTheme() { return theme; }
    public void setTheme(String theme) { this.theme = theme; }
}
