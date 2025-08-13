package com.test.dynamic_datasoure_manager.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OrderColumn;
import lombok.Getter;
import lombok.Setter;
import java.util.Date;

@Getter
@Setter
@Entity(name = "user_properties_csc")
public class CscUserProperties implements Comparable<CscUserProperties> {
    public Long getUserId() {
        return userId;
    }

    @Override
    public String toString() {
        return "CscUserProperties{" +
                "userId=" + userId +
                ", userName='" + userName + '\'' +
                ", address='" + address + '\'' +
                ", city='" + city + '\'' +
                ", pin=" + pin +
                ", state='" + state + '\'' +
                ", createdBy='" + createdBy + '\'' +
                ", createdDate=" + createdDate +
                ", updatedBy='" + updatedBy + '\'' +
                ", updatedDate=" + updatedDate +
                ", adminName='" + adminName + '\'' +
                ", masterDistributorName='" + masterDistributorName + '\'' +
                ", distributorName='" + distributorName + '\'' +
                ", email='" + email + '\'' +
                ", firstName='" + firstName + '\'' +
                ", middleName='" + middleName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", mobileNumber=" + mobileNumber +
                ", parentUser=" + parentUser +
                ", userHierarchy='" + userHierarchy + '\'' +
                ", primaryWalletId=" + primaryWalletId +
                ", secondaryWalletId=" + secondaryWalletId +
                ", aadhaar='" + aadhaar + '\'' +
                ", pan='" + pan + '\'' +
                ", shopName='" + shopName + '\'' +
                ", kycActiveStatus=" + kycActiveStatus +
                ", gstIn='" + gstIn + '\'' +
                ", bioAuthDate=" + bioAuthDate +
                ", isBioAuth=" + isBioAuth +
                ", latLong='" + latLong + '\'' +
                ", mPin=" + mPin +
                ", roleName='" + roleName + '\'' +
                ", roleId=" + roleId +
                ", adminUserId=" + adminUserId +
                ", masterUserId=" + masterUserId +
                ", distributorUserId=" + distributorUserId +
                ", expiryDate=" + expiryDate +
                ", adminPrimaryWalletId=" + adminPrimaryWalletId +
                ", adminSecondaryWalletId=" + adminSecondaryWalletId +
                ", masterPrimaryWalletId=" + masterPrimaryWalletId +
                ", masterSecondaryWalletId=" + masterSecondaryWalletId +
                ", distributorPrimaryWalletId=" + distributorPrimaryWalletId +
                ", distributorSecondaryWalletId=" + distributorSecondaryWalletId +
                ", cscId='" + cscId + '\'' +
                ", districtCode='" + districtCode + '\'' +
                ", stateCode='" + stateCode + '\'' +
                '}';
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    @Id
    @Column(name = "user_id")
    @OrderColumn
    private Long userId;

    @Column(name = "user_name", unique = true, length = 50, nullable = false)
    private String userName;

    @Column(name = "address")
    private String address;

    private String city;

    @Column(length = 6)
    private Integer pin;

    @Column(length = 40)
    private String state;

    @Column(name = "created_by", length = 50)
    private String createdBy;

    @Column(name = "created_date_time", nullable = false)
    private Date createdDate;

    @Column(name = "updated_by", length = 50)
    private String updatedBy;

    @Column(name = "updated_date_time", nullable = false)
    private Date updatedDate;

    @Column(name = "admin_name", length = 50)
    private String adminName;

    @Column(name = "master_distributor_name", length = 50)
    private String masterDistributorName;

    @Column(name = "distributor_name", length = 50)
    private String distributorName;

    private String email;

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "middle_name")
    private String middleName;

    @Column(name = "last_name")
    private String lastName;

    @Column(name = "mobile_number")
    private Long mobileNumber;

    @Column(name = "parent_user_id")
    private Long parentUser;

    @Column(name = "user_hierarchy")
    private String userHierarchy;

    @Column(name = "primary_wallet_id")
    private Long primaryWalletId;

    @Column(name = "secondary_wallet_id")
    private Long secondaryWalletId;

    @Column(name = "aadhaar")
    private String aadhaar;

    @Column(name = "pan", length = 10)
    private String pan;

    @Column(name = "shop_name")
    private String shopName;

    @Column(name = "kyc_active_status", nullable = false)
    private Integer kycActiveStatus;

    @Column(name = "gst_in")
    private String gstIn;

    @Column(name = "bio_auth_date")
    private Date bioAuthDate;

    @Column(name = "is_bio_auth", nullable = false)
    private Boolean isBioAuth;

    @Column(name = "lat_long", length = 50)
    private String latLong;

    @Column(name = "m_pin")
    private Integer mPin;

    @Column(name = "role_name")
    private String roleName;

    @Column(name = "role_id")
    private Integer roleId;

    @Column(name = "admin")
    private Long adminUserId;

    @Column(name = "master")
    private Long masterUserId;

    @Column(name = "distributor")
    private Long distributorUserId;

    @Column(name = "exp_date")
    private java.util.Date expiryDate;

    @Column(name = "admin_primary_wallet_id")
    private Long adminPrimaryWalletId;

    @Column(name = "admin_secondary_wallet_id")
    private Long adminSecondaryWalletId;

    @Column(name = "master_primary_wallet_id")
    private Long masterPrimaryWalletId;

    @Column(name = "master_secondary_wallet_id")
    private Long masterSecondaryWalletId;

    @Column(name = "distributor_primary_wallet_id")
    private Long distributorPrimaryWalletId;

    @Column(name = "distributor_secondary_wallet_id")
    private Long distributorSecondaryWalletId;
    @Column(name = "csc_id")
    private String cscId;
    @Column(name = "district_code")
    private String districtCode;
    @Column(name = "state_code")
    private String stateCode;

    @Override
    public int compareTo(CscUserProperties user) {
        if (this.getUserId().equals(user.getUserId())) {
            return 0;
        } else if (this.getUserId() > user.getUserId()) {
            return 1;
        } else
            return -1;
    }


}
