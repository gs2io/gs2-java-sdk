/*
 * Copyright 2016 Game Server Services, Inc. or its affiliates. All Rights
 * Reserved.
 *
 * Licensed under the Apache License, Version 2.0 (the "License").
 * You may not use this file except in compliance with the License.
 * A copy of the License is located at
 *
 *  http://www.apache.org/licenses/LICENSE-2.0
 *
 * or in the "license" file accompanying this file. This file is distributed
 * on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either
 * express or implied. See the License for the specific language governing
 * permissions and limitations under the License.
 */

package io.gs2.money2.request;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;
import java.io.Serializable;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.JsonNode;
import io.gs2.core.control.Gs2BasicRequest;

@SuppressWarnings("serial")
@JsonIgnoreProperties(ignoreUnknown=true)
public class WithdrawByUserIdRequest extends Gs2BasicRequest<WithdrawByUserIdRequest> {
    private String namespaceName;
    private String userId;
    private Integer slot;
    private Integer withdrawCount;
    private Boolean paidOnly;
    private Boolean ignoreBuff;
    private String timeOffsetToken;
    private String duplicationAvoider;
	public String getNamespaceName() {
		return namespaceName;
	}
	public void setNamespaceName(String namespaceName) {
		this.namespaceName = namespaceName;
	}
	public WithdrawByUserIdRequest withNamespaceName(String namespaceName) {
		this.namespaceName = namespaceName;
		return this;
	}
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	public WithdrawByUserIdRequest withUserId(String userId) {
		this.userId = userId;
		return this;
	}
	public Integer getSlot() {
		return slot;
	}
	public void setSlot(Integer slot) {
		this.slot = slot;
	}
	public WithdrawByUserIdRequest withSlot(Integer slot) {
		this.slot = slot;
		return this;
	}
	public Integer getWithdrawCount() {
		return withdrawCount;
	}
	public void setWithdrawCount(Integer withdrawCount) {
		this.withdrawCount = withdrawCount;
	}
	public WithdrawByUserIdRequest withWithdrawCount(Integer withdrawCount) {
		this.withdrawCount = withdrawCount;
		return this;
	}
	public Boolean getPaidOnly() {
		return paidOnly;
	}
	public void setPaidOnly(Boolean paidOnly) {
		this.paidOnly = paidOnly;
	}
	public WithdrawByUserIdRequest withPaidOnly(Boolean paidOnly) {
		this.paidOnly = paidOnly;
		return this;
	}
	public Boolean getIgnoreBuff() {
		return ignoreBuff;
	}
	public void setIgnoreBuff(Boolean ignoreBuff) {
		this.ignoreBuff = ignoreBuff;
	}
	public WithdrawByUserIdRequest withIgnoreBuff(Boolean ignoreBuff) {
		this.ignoreBuff = ignoreBuff;
		return this;
	}
	public String getTimeOffsetToken() {
		return timeOffsetToken;
	}
	public void setTimeOffsetToken(String timeOffsetToken) {
		this.timeOffsetToken = timeOffsetToken;
	}
	public WithdrawByUserIdRequest withTimeOffsetToken(String timeOffsetToken) {
		this.timeOffsetToken = timeOffsetToken;
		return this;
	}

	public String getDuplicationAvoider() {
		return duplicationAvoider;
	}

	public void setDuplicationAvoider(String duplicationAvoider) {
		this.duplicationAvoider = duplicationAvoider;
	}

	public WithdrawByUserIdRequest withDuplicationAvoider(String duplicationAvoider) {
		this.duplicationAvoider = duplicationAvoider;
		return this;
	}

    public static WithdrawByUserIdRequest fromJson(JsonNode data) {
        if (data == null) {
            return null;
        }
        return new WithdrawByUserIdRequest()
            .withNamespaceName(data.get("namespaceName") == null || data.get("namespaceName").isNull() ? null : data.get("namespaceName").asText())
            .withUserId(data.get("userId") == null || data.get("userId").isNull() ? null : data.get("userId").asText())
            .withSlot(data.get("slot") == null || data.get("slot").isNull() ? null : data.get("slot").intValue())
            .withWithdrawCount(data.get("withdrawCount") == null || data.get("withdrawCount").isNull() ? null : data.get("withdrawCount").intValue())
            .withPaidOnly(data.get("paidOnly") == null || data.get("paidOnly").isNull() ? null : data.get("paidOnly").booleanValue())
            .withIgnoreBuff(data.get("ignoreBuff") == null || data.get("ignoreBuff").isNull() ? null : data.get("ignoreBuff").booleanValue())
            .withTimeOffsetToken(data.get("timeOffsetToken") == null || data.get("timeOffsetToken").isNull() ? null : data.get("timeOffsetToken").asText());
    }

    public JsonNode toJson() {
        return new ObjectMapper().valueToTree(
            new HashMap<String, Object>() {{
                put("namespaceName", getNamespaceName());
                put("userId", getUserId());
                put("slot", getSlot());
                put("withdrawCount", getWithdrawCount());
                put("paidOnly", getPaidOnly());
                put("ignoreBuff", getIgnoreBuff());
                put("timeOffsetToken", getTimeOffsetToken());
            }}
        );
    }
}