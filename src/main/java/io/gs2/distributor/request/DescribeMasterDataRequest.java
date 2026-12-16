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

package io.gs2.distributor.request;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;
import java.io.Serializable;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.JsonNode;
import io.gs2.core.control.Gs2BasicRequest;
import io.gs2.distributor.model.MasterDataTarget;

@SuppressWarnings("serial")
@JsonIgnoreProperties(ignoreUnknown=true)
public class DescribeMasterDataRequest extends Gs2BasicRequest<DescribeMasterDataRequest> {
    private List<MasterDataTarget> targets;
    private String pageToken;
	public List<MasterDataTarget> getTargets() {
		return targets;
	}
	public void setTargets(List<MasterDataTarget> targets) {
		this.targets = targets;
	}
	public DescribeMasterDataRequest withTargets(List<MasterDataTarget> targets) {
		this.targets = targets;
		return this;
	}
	public String getPageToken() {
		return pageToken;
	}
	public void setPageToken(String pageToken) {
		this.pageToken = pageToken;
	}
	public DescribeMasterDataRequest withPageToken(String pageToken) {
		this.pageToken = pageToken;
		return this;
	}

    public static DescribeMasterDataRequest fromJson(JsonNode data) {
        if (data == null) {
            return null;
        }
        return new DescribeMasterDataRequest()
            .withTargets(data.get("targets") == null || data.get("targets").isNull() ? null :
                StreamSupport.stream(Spliterators.spliteratorUnknownSize(data.get("targets").elements(), Spliterator.NONNULL), false).map(item -> {
                    //noinspection Convert2MethodRef
                    return MasterDataTarget.fromJson(item);
                }
            ).collect(Collectors.toList()))
            .withPageToken(data.get("pageToken") == null || data.get("pageToken").isNull() ? null : data.get("pageToken").asText());
    }

    public JsonNode toJson() {
        return new ObjectMapper().valueToTree(
            new HashMap<String, Object>() {{
                put("targets", getTargets() == null ? null :
                    getTargets().stream().map(item -> {
                        //noinspection Convert2MethodRef
                        return item.toJson();
                    }
                ).collect(Collectors.toList()));
                put("pageToken", getPageToken());
            }}
        );
    }
}