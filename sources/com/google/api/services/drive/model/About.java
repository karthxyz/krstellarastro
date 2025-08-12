package com.google.api.services.drive.model;

import com.google.api.client.json.GenericJson;
import com.google.api.client.json.JsonString;
import com.google.api.client.util.Data;
import com.google.api.client.util.Key;
import java.util.List;
import java.util.Map;

public final class About extends GenericJson {
    @Key
    private Boolean appInstalled;
    @Key
    private Boolean canCreateTeamDrives;
    @Key
    private Map<String, List<String>> exportFormats;
    @Key
    private List<String> folderColorPalette;
    @Key
    private Map<String, List<String>> importFormats;
    @Key
    private String kind;
    @JsonString
    @Key
    private Map<String, Long> maxImportSizes;
    @JsonString
    @Key
    private Long maxUploadSize;
    @Key
    private StorageQuota storageQuota;
    @Key
    private List<TeamDriveThemes> teamDriveThemes;
    @Key
    private User user;

    static {
        Data.nullOf(TeamDriveThemes.class);
    }

    public Boolean getAppInstalled() {
        return this.appInstalled;
    }

    public Boolean getCanCreateTeamDrives() {
        return this.canCreateTeamDrives;
    }

    public Map<String, List<String>> getExportFormats() {
        return this.exportFormats;
    }

    public List<String> getFolderColorPalette() {
        return this.folderColorPalette;
    }

    public Map<String, List<String>> getImportFormats() {
        return this.importFormats;
    }

    public String getKind() {
        return this.kind;
    }

    public Map<String, Long> getMaxImportSizes() {
        return this.maxImportSizes;
    }

    public Long getMaxUploadSize() {
        return this.maxUploadSize;
    }

    public StorageQuota getStorageQuota() {
        return this.storageQuota;
    }

    public List<TeamDriveThemes> getTeamDriveThemes() {
        return this.teamDriveThemes;
    }

    public User getUser() {
        return this.user;
    }

    public About setAppInstalled(Boolean bool) {
        this.appInstalled = bool;
        return this;
    }

    public About setCanCreateTeamDrives(Boolean bool) {
        this.canCreateTeamDrives = bool;
        return this;
    }

    public About setExportFormats(Map<String, List<String>> map) {
        this.exportFormats = map;
        return this;
    }

    public About setFolderColorPalette(List<String> list) {
        this.folderColorPalette = list;
        return this;
    }

    public About setImportFormats(Map<String, List<String>> map) {
        this.importFormats = map;
        return this;
    }

    public About setKind(String str) {
        this.kind = str;
        return this;
    }

    public About setMaxImportSizes(Map<String, Long> map) {
        this.maxImportSizes = map;
        return this;
    }

    public About setMaxUploadSize(Long l2) {
        this.maxUploadSize = l2;
        return this;
    }

    public About setStorageQuota(StorageQuota storageQuota2) {
        this.storageQuota = storageQuota2;
        return this;
    }

    public About setTeamDriveThemes(List<TeamDriveThemes> list) {
        this.teamDriveThemes = list;
        return this;
    }

    public About setUser(User user2) {
        this.user = user2;
        return this;
    }

    public static final class StorageQuota extends GenericJson {
        @JsonString
        @Key
        private Long limit;
        @JsonString
        @Key
        private Long usage;
        @JsonString
        @Key
        private Long usageInDrive;
        @JsonString
        @Key
        private Long usageInDriveTrash;

        public Long getLimit() {
            return this.limit;
        }

        public Long getUsage() {
            return this.usage;
        }

        public Long getUsageInDrive() {
            return this.usageInDrive;
        }

        public Long getUsageInDriveTrash() {
            return this.usageInDriveTrash;
        }

        public StorageQuota setLimit(Long l2) {
            this.limit = l2;
            return this;
        }

        public StorageQuota setUsage(Long l2) {
            this.usage = l2;
            return this;
        }

        public StorageQuota setUsageInDrive(Long l2) {
            this.usageInDrive = l2;
            return this;
        }

        public StorageQuota setUsageInDriveTrash(Long l2) {
            this.usageInDriveTrash = l2;
            return this;
        }

        public StorageQuota clone() {
            return (StorageQuota) super.clone();
        }

        public StorageQuota set(String str, Object obj) {
            return (StorageQuota) super.set(str, obj);
        }
    }

    public static final class TeamDriveThemes extends GenericJson {
        @Key
        private String backgroundImageLink;
        @Key
        private String colorRgb;
        @Key
        private String id;

        public String getBackgroundImageLink() {
            return this.backgroundImageLink;
        }

        public String getColorRgb() {
            return this.colorRgb;
        }

        public String getId() {
            return this.id;
        }

        public TeamDriveThemes setBackgroundImageLink(String str) {
            this.backgroundImageLink = str;
            return this;
        }

        public TeamDriveThemes setColorRgb(String str) {
            this.colorRgb = str;
            return this;
        }

        public TeamDriveThemes setId(String str) {
            this.id = str;
            return this;
        }

        public TeamDriveThemes clone() {
            return (TeamDriveThemes) super.clone();
        }

        public TeamDriveThemes set(String str, Object obj) {
            return (TeamDriveThemes) super.set(str, obj);
        }
    }

    public About clone() {
        return (About) super.clone();
    }

    public About set(String str, Object obj) {
        return (About) super.set(str, obj);
    }
}
