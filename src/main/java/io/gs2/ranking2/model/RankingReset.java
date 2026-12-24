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

package io.gs2.ranking2.model;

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
public class RankingReset implements IModel, Serializable {
	private String rankingType;
	private String rankingName;
	private Long season;
	private Long resetAt;
	public String getRankingType() {
		return rankingType;
	}
	public void setRankingType(String rankingType) {
		this.rankingType = rankingType;
	}
	public RankingReset withRankingType(String rankingType) {
		this.rankingType = rankingType;
		return this;
	}
	public String getRankingName() {
		return rankingName;
	}
	public void setRankingName(String rankingName) {
		this.rankingName = rankingName;
	}
	public RankingReset withRankingName(String rankingName) {
		this.rankingName = rankingName;
		return this;
	}
	public Long getSeason() {
		return season;
	}
	public void setSeason(Long season) {
		this.season = season;
	}
	public RankingReset withSeason(Long season) {
		this.season = season;
		return this;
	}
	public Long getResetAt() {
		return resetAt;
	}
	public void setResetAt(Long resetAt) {
		this.resetAt = resetAt;
	}
	public RankingReset withResetAt(Long resetAt) {
		this.resetAt = resetAt;
		return this;
	}

    public static RankingReset fromJson(JsonNode data) {
        if (data == null) {
            return null;
        }
        return new RankingReset()
            .withRankingType(data.get("rankingType") == null || data.get("rankingType").isNull() ? null : data.get("rankingType").asText())
            .withRankingName(data.get("rankingName") == null || data.get("rankingName").isNull() ? null : data.get("rankingName").asText())
            .withSeason(data.get("season") == null || data.get("season").isNull() ? null : data.get("season").longValue())
            .withResetAt(data.get("resetAt") == null || data.get("resetAt").isNull() ? null : data.get("resetAt").longValue());
    }

    public JsonNode toJson() {
        return new ObjectMapper().valueToTree(
            new HashMap<String, Object>() {{
                put("rankingType", getRankingType());
                put("rankingName", getRankingName());
                put("season", getSeason());
                put("resetAt", getResetAt());
            }}
        );
    }

	@Override
	public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((this.rankingType == null) ? 0 : this.rankingType.hashCode());
        result = prime * result + ((this.rankingName == null) ? 0 : this.rankingName.hashCode());
        result = prime * result + ((this.season == null) ? 0 : this.season.hashCode());
        result = prime * result + ((this.resetAt == null) ? 0 : this.resetAt.hashCode());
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
		RankingReset other = (RankingReset) o;
		if (rankingType == null) {
			return other.rankingType == null;
		} else if (!rankingType.equals(other.rankingType)) {
			return false;
		}
		if (rankingName == null) {
			return other.rankingName == null;
		} else if (!rankingName.equals(other.rankingName)) {
			return false;
		}
		if (season == null) {
			return other.season == null;
		} else if (!season.equals(other.season)) {
			return false;
		}
		if (resetAt == null) {
			return other.resetAt == null;
		} else if (!resetAt.equals(other.resetAt)) {
			return false;
		}
		return true;
	}
}