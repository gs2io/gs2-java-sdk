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

package io.gs2.guild.result;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;
import java.io.Serializable;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.JsonNode;
import io.gs2.core.model.*;
import io.gs2.guild.model.*;
import io.gs2.guild.model.RoleModel;
import io.gs2.guild.model.Member;
import io.gs2.guild.model.Guild;
import io.gs2.guild.model.AcquireAction;

@SuppressWarnings("serial")
@JsonIgnoreProperties(ignoreUnknown=true)
public class DecreaseMaximumCurrentMaximumMemberCountByGuildNameResult implements IResult, Serializable {
    private Guild item;
    private List<AcquireAction> revertAcquireActions;

	public Guild getItem() {
		return item;
	}

	public void setItem(Guild item) {
		this.item = item;
	}

	public DecreaseMaximumCurrentMaximumMemberCountByGuildNameResult withItem(Guild item) {
		this.item = item;
		return this;
	}

	public List<AcquireAction> getRevertAcquireActions() {
		return revertAcquireActions;
	}

	public void setRevertAcquireActions(List<AcquireAction> revertAcquireActions) {
		this.revertAcquireActions = revertAcquireActions;
	}

	public DecreaseMaximumCurrentMaximumMemberCountByGuildNameResult withRevertAcquireActions(List<AcquireAction> revertAcquireActions) {
		this.revertAcquireActions = revertAcquireActions;
		return this;
	}

    public static DecreaseMaximumCurrentMaximumMemberCountByGuildNameResult fromJson(JsonNode data) {
        if (data == null) {
            return null;
        }
        return new DecreaseMaximumCurrentMaximumMemberCountByGuildNameResult()
            .withItem(data.get("item") == null || data.get("item").isNull() ? null : Guild.fromJson(data.get("item")))
            .withRevertAcquireActions(data.get("revertAcquireActions") == null || data.get("revertAcquireActions").isNull() ? null :
                StreamSupport.stream(Spliterators.spliteratorUnknownSize(data.get("revertAcquireActions").elements(), Spliterator.NONNULL), false).map(item -> {
                    //noinspection Convert2MethodRef
                    return AcquireAction.fromJson(item);
                }
            ).collect(Collectors.toList()));
    }

    public JsonNode toJson() {
        return new ObjectMapper().valueToTree(
            new HashMap<String, Object>() {{
                put("item", getItem() != null ? getItem().toJson() : null);
                put("revertAcquireActions", getRevertAcquireActions() == null ? null :
                    getRevertAcquireActions().stream().map(item -> {
                        //noinspection Convert2MethodRef
                        return item.toJson();
                    }
                ).collect(Collectors.toList()));
            }}
        );
    }
}