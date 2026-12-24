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

package io.gs2.account.model;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;
import java.io.Serializable;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.JsonNode;
import io.gs2.core.model.IModel;


@SuppressWarnings("serial")
@JsonIgnoreProperties(ignoreUnknown=true)
public class RevocationSetting implements IModel, Serializable {
	private Boolean revokeOnDeleteTakeOver;
	private Boolean revokeOnDeleteAccount;
	public Boolean getRevokeOnDeleteTakeOver() {
		return revokeOnDeleteTakeOver;
	}
	public void setRevokeOnDeleteTakeOver(Boolean revokeOnDeleteTakeOver) {
		this.revokeOnDeleteTakeOver = revokeOnDeleteTakeOver;
	}
	public RevocationSetting withRevokeOnDeleteTakeOver(Boolean revokeOnDeleteTakeOver) {
		this.revokeOnDeleteTakeOver = revokeOnDeleteTakeOver;
		return this;
	}
	public Boolean getRevokeOnDeleteAccount() {
		return revokeOnDeleteAccount;
	}
	public void setRevokeOnDeleteAccount(Boolean revokeOnDeleteAccount) {
		this.revokeOnDeleteAccount = revokeOnDeleteAccount;
	}
	public RevocationSetting withRevokeOnDeleteAccount(Boolean revokeOnDeleteAccount) {
		this.revokeOnDeleteAccount = revokeOnDeleteAccount;
		return this;
	}

    public static RevocationSetting fromJson(JsonNode data) {
        if (data == null) {
            return null;
        }
        return new RevocationSetting()
            .withRevokeOnDeleteTakeOver(data.get("revokeOnDeleteTakeOver") == null || data.get("revokeOnDeleteTakeOver").isNull() ? null : data.get("revokeOnDeleteTakeOver").booleanValue())
            .withRevokeOnDeleteAccount(data.get("revokeOnDeleteAccount") == null || data.get("revokeOnDeleteAccount").isNull() ? null : data.get("revokeOnDeleteAccount").booleanValue());
    }

    public JsonNode toJson() {
        return new ObjectMapper().valueToTree(
            new HashMap<String, Object>() {{
                put("revokeOnDeleteTakeOver", getRevokeOnDeleteTakeOver());
                put("revokeOnDeleteAccount", getRevokeOnDeleteAccount());
            }}
        );
    }

	@Override
	public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((this.revokeOnDeleteTakeOver == null) ? 0 : this.revokeOnDeleteTakeOver.hashCode());
        result = prime * result + ((this.revokeOnDeleteAccount == null) ? 0 : this.revokeOnDeleteAccount.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o)
			return true;
		if (o == null)
			return false;
		if (getClass() != o.getClass())
			return false;
		RevocationSetting other = (RevocationSetting) o;
		if (revokeOnDeleteTakeOver == null) {
			return other.revokeOnDeleteTakeOver == null;
		} else if (!revokeOnDeleteTakeOver.equals(other.revokeOnDeleteTakeOver)) {
			return false;
		}
		if (revokeOnDeleteAccount == null) {
			return other.revokeOnDeleteAccount == null;
		} else if (!revokeOnDeleteAccount.equals(other.revokeOnDeleteAccount)) {
			return false;
		}
		return true;
	}
}