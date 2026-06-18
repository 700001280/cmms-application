package com.ocmms.cmms.service.dto;

import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link com.ocmms.cmms.domain.DocumentationLibrary} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class DocumentationLibraryDTO implements Serializable {

    private Long id;

    @Size(max = 255)
    private String author;

    @Size(max = 1024)
    private String code;

    private Integer copyQuantity;

    @Size(max = 255)
    private String edition;

    private Instant editionDate;

    private Instant expirationDate;

    @NotNull
    @Size(max = 255)
    private String filename;

    @Size(max = 1024)
    private String filepath;

    @Size(max = 255)
    private String filetype;

    @Size(max = 255)
    private String isbn;

    private Instant lastModified;

    private Long length;

    @Size(max = 255)
    private String location;

    @Size(max = 255)
    private String md5code;

    private Instant nextAuditDate;

    @NotNull
    @Size(max = 255)
    private String originalFileName;

    @Size(max = 255)
    private String publisher;

    private Instant registrationDate;

    @Size(max = 255)
    private String shaValue;

    @Size(max = 1024)
    private String subSeriesNumber;

    @Size(max = 1024)
    private String subSeriesTitle;

    @Size(max = 1024)
    private String subTitle;

    @Size(max = 1024)
    private String title;

    private Instant uploadDate;

    @Size(max = 255)
    private String url;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public Integer getCopyQuantity() {
        return copyQuantity;
    }

    public void setCopyQuantity(Integer copyQuantity) {
        this.copyQuantity = copyQuantity;
    }

    public String getEdition() {
        return edition;
    }

    public void setEdition(String edition) {
        this.edition = edition;
    }

    public Instant getEditionDate() {
        return editionDate;
    }

    public void setEditionDate(Instant editionDate) {
        this.editionDate = editionDate;
    }

    public Instant getExpirationDate() {
        return expirationDate;
    }

    public void setExpirationDate(Instant expirationDate) {
        this.expirationDate = expirationDate;
    }

    public String getFilename() {
        return filename;
    }

    public void setFilename(String filename) {
        this.filename = filename;
    }

    public String getFilepath() {
        return filepath;
    }

    public void setFilepath(String filepath) {
        this.filepath = filepath;
    }

    public String getFiletype() {
        return filetype;
    }

    public void setFiletype(String filetype) {
        this.filetype = filetype;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public Instant getLastModified() {
        return lastModified;
    }

    public void setLastModified(Instant lastModified) {
        this.lastModified = lastModified;
    }

    public Long getLength() {
        return length;
    }

    public void setLength(Long length) {
        this.length = length;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getMd5code() {
        return md5code;
    }

    public void setMd5code(String md5code) {
        this.md5code = md5code;
    }

    public Instant getNextAuditDate() {
        return nextAuditDate;
    }

    public void setNextAuditDate(Instant nextAuditDate) {
        this.nextAuditDate = nextAuditDate;
    }

    public String getOriginalFileName() {
        return originalFileName;
    }

    public void setOriginalFileName(String originalFileName) {
        this.originalFileName = originalFileName;
    }

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public Instant getRegistrationDate() {
        return registrationDate;
    }

    public void setRegistrationDate(Instant registrationDate) {
        this.registrationDate = registrationDate;
    }

    public String getShaValue() {
        return shaValue;
    }

    public void setShaValue(String shaValue) {
        this.shaValue = shaValue;
    }

    public String getSubSeriesNumber() {
        return subSeriesNumber;
    }

    public void setSubSeriesNumber(String subSeriesNumber) {
        this.subSeriesNumber = subSeriesNumber;
    }

    public String getSubSeriesTitle() {
        return subSeriesTitle;
    }

    public void setSubSeriesTitle(String subSeriesTitle) {
        this.subSeriesTitle = subSeriesTitle;
    }

    public String getSubTitle() {
        return subTitle;
    }

    public void setSubTitle(String subTitle) {
        this.subTitle = subTitle;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Instant getUploadDate() {
        return uploadDate;
    }

    public void setUploadDate(Instant uploadDate) {
        this.uploadDate = uploadDate;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof DocumentationLibraryDTO)) {
            return false;
        }

        DocumentationLibraryDTO documentationLibraryDTO = (DocumentationLibraryDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, documentationLibraryDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "DocumentationLibraryDTO{" +
            "id=" + getId() +
            ", author='" + getAuthor() + "'" +
            ", code='" + getCode() + "'" +
            ", copyQuantity=" + getCopyQuantity() +
            ", edition='" + getEdition() + "'" +
            ", editionDate='" + getEditionDate() + "'" +
            ", expirationDate='" + getExpirationDate() + "'" +
            ", filename='" + getFilename() + "'" +
            ", filepath='" + getFilepath() + "'" +
            ", filetype='" + getFiletype() + "'" +
            ", isbn='" + getIsbn() + "'" +
            ", lastModified='" + getLastModified() + "'" +
            ", length=" + getLength() +
            ", location='" + getLocation() + "'" +
            ", md5code='" + getMd5code() + "'" +
            ", nextAuditDate='" + getNextAuditDate() + "'" +
            ", originalFileName='" + getOriginalFileName() + "'" +
            ", publisher='" + getPublisher() + "'" +
            ", registrationDate='" + getRegistrationDate() + "'" +
            ", shaValue='" + getShaValue() + "'" +
            ", subSeriesNumber='" + getSubSeriesNumber() + "'" +
            ", subSeriesTitle='" + getSubSeriesTitle() + "'" +
            ", subTitle='" + getSubTitle() + "'" +
            ", title='" + getTitle() + "'" +
            ", uploadDate='" + getUploadDate() + "'" +
            ", url='" + getUrl() + "'" +
            "}";
    }
}
