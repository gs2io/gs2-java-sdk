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

package io.gs2.account.request;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;
import java.io.Serializable;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.JsonNode;
import io.gs2.core.control.Gs2BasicRequest;
import io.gs2.account.model.TransactionSetting;
import io.gs2.account.model.TransactionSettingV2;
import io.gs2.account.model.ScriptSetting;
import io.gs2.account.model.AccountDeletionSetting;
import io.gs2.account.model.RevocationSetting;
import io.gs2.account.model.LogSetting;

@SuppressWarnings("serial")
@JsonIgnoreProperties(ignoreUnknown=true)
public class CreateNamespaceRequest extends Gs2BasicRequest<CreateNamespaceRequest> {
    private String name;
    private String description;
    private TransactionSetting transactionSetting;
    private TransactionSettingV2 transactionSettingV2;
    private Boolean changePasswordIfTakeOver;
    private Boolean differentUserIdForLoginAndDataRetention;
    private ScriptSetting createAccountScript;
    private ScriptSetting authenticationScript;
    private ScriptSetting createTakeOverScript;
    private ScriptSetting doTakeOverScript;
    private ScriptSetting banScript;
    private ScriptSetting unBanScript;
    private AccountDeletionSetting accountDeletionSetting;
    private ScriptSetting requestDeletionScript;
    private ScriptSetting cancelDeletionScript;
    private ScriptSetting executeDeletionScript;
    private RevocationSetting revocationSetting;
    private LogSetting logSetting;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public CreateNamespaceRequest withName(String name) {
		this.name = name;
		return this;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public CreateNamespaceRequest withDescription(String description) {
		this.description = description;
		return this;
	}
    @Deprecated
	public TransactionSetting getTransactionSetting() {
		return transactionSetting;
	}
    @Deprecated
	public void setTransactionSetting(TransactionSetting transactionSetting) {
		this.transactionSetting = transactionSetting;
	}
    @Deprecated
	public CreateNamespaceRequest withTransactionSetting(TransactionSetting transactionSetting) {
		this.transactionSetting = transactionSetting;
		return this;
	}
	public TransactionSettingV2 getTransactionSettingV2() {
		return transactionSettingV2;
	}
	public void setTransactionSettingV2(TransactionSettingV2 transactionSettingV2) {
		this.transactionSettingV2 = transactionSettingV2;
	}
	public CreateNamespaceRequest withTransactionSettingV2(TransactionSettingV2 transactionSettingV2) {
		this.transactionSettingV2 = transactionSettingV2;
		return this;
	}
	public Boolean getChangePasswordIfTakeOver() {
		return changePasswordIfTakeOver;
	}
	public void setChangePasswordIfTakeOver(Boolean changePasswordIfTakeOver) {
		this.changePasswordIfTakeOver = changePasswordIfTakeOver;
	}
	public CreateNamespaceRequest withChangePasswordIfTakeOver(Boolean changePasswordIfTakeOver) {
		this.changePasswordIfTakeOver = changePasswordIfTakeOver;
		return this;
	}
	public Boolean getDifferentUserIdForLoginAndDataRetention() {
		return differentUserIdForLoginAndDataRetention;
	}
	public void setDifferentUserIdForLoginAndDataRetention(Boolean differentUserIdForLoginAndDataRetention) {
		this.differentUserIdForLoginAndDataRetention = differentUserIdForLoginAndDataRetention;
	}
	public CreateNamespaceRequest withDifferentUserIdForLoginAndDataRetention(Boolean differentUserIdForLoginAndDataRetention) {
		this.differentUserIdForLoginAndDataRetention = differentUserIdForLoginAndDataRetention;
		return this;
	}
	public ScriptSetting getCreateAccountScript() {
		return createAccountScript;
	}
	public void setCreateAccountScript(ScriptSetting createAccountScript) {
		this.createAccountScript = createAccountScript;
	}
	public CreateNamespaceRequest withCreateAccountScript(ScriptSetting createAccountScript) {
		this.createAccountScript = createAccountScript;
		return this;
	}
	public ScriptSetting getAuthenticationScript() {
		return authenticationScript;
	}
	public void setAuthenticationScript(ScriptSetting authenticationScript) {
		this.authenticationScript = authenticationScript;
	}
	public CreateNamespaceRequest withAuthenticationScript(ScriptSetting authenticationScript) {
		this.authenticationScript = authenticationScript;
		return this;
	}
	public ScriptSetting getCreateTakeOverScript() {
		return createTakeOverScript;
	}
	public void setCreateTakeOverScript(ScriptSetting createTakeOverScript) {
		this.createTakeOverScript = createTakeOverScript;
	}
	public CreateNamespaceRequest withCreateTakeOverScript(ScriptSetting createTakeOverScript) {
		this.createTakeOverScript = createTakeOverScript;
		return this;
	}
	public ScriptSetting getDoTakeOverScript() {
		return doTakeOverScript;
	}
	public void setDoTakeOverScript(ScriptSetting doTakeOverScript) {
		this.doTakeOverScript = doTakeOverScript;
	}
	public CreateNamespaceRequest withDoTakeOverScript(ScriptSetting doTakeOverScript) {
		this.doTakeOverScript = doTakeOverScript;
		return this;
	}
	public ScriptSetting getBanScript() {
		return banScript;
	}
	public void setBanScript(ScriptSetting banScript) {
		this.banScript = banScript;
	}
	public CreateNamespaceRequest withBanScript(ScriptSetting banScript) {
		this.banScript = banScript;
		return this;
	}
	public ScriptSetting getUnBanScript() {
		return unBanScript;
	}
	public void setUnBanScript(ScriptSetting unBanScript) {
		this.unBanScript = unBanScript;
	}
	public CreateNamespaceRequest withUnBanScript(ScriptSetting unBanScript) {
		this.unBanScript = unBanScript;
		return this;
	}
	public AccountDeletionSetting getAccountDeletionSetting() {
		return accountDeletionSetting;
	}
	public void setAccountDeletionSetting(AccountDeletionSetting accountDeletionSetting) {
		this.accountDeletionSetting = accountDeletionSetting;
	}
	public CreateNamespaceRequest withAccountDeletionSetting(AccountDeletionSetting accountDeletionSetting) {
		this.accountDeletionSetting = accountDeletionSetting;
		return this;
	}
	public ScriptSetting getRequestDeletionScript() {
		return requestDeletionScript;
	}
	public void setRequestDeletionScript(ScriptSetting requestDeletionScript) {
		this.requestDeletionScript = requestDeletionScript;
	}
	public CreateNamespaceRequest withRequestDeletionScript(ScriptSetting requestDeletionScript) {
		this.requestDeletionScript = requestDeletionScript;
		return this;
	}
	public ScriptSetting getCancelDeletionScript() {
		return cancelDeletionScript;
	}
	public void setCancelDeletionScript(ScriptSetting cancelDeletionScript) {
		this.cancelDeletionScript = cancelDeletionScript;
	}
	public CreateNamespaceRequest withCancelDeletionScript(ScriptSetting cancelDeletionScript) {
		this.cancelDeletionScript = cancelDeletionScript;
		return this;
	}
	public ScriptSetting getExecuteDeletionScript() {
		return executeDeletionScript;
	}
	public void setExecuteDeletionScript(ScriptSetting executeDeletionScript) {
		this.executeDeletionScript = executeDeletionScript;
	}
	public CreateNamespaceRequest withExecuteDeletionScript(ScriptSetting executeDeletionScript) {
		this.executeDeletionScript = executeDeletionScript;
		return this;
	}
	public RevocationSetting getRevocationSetting() {
		return revocationSetting;
	}
	public void setRevocationSetting(RevocationSetting revocationSetting) {
		this.revocationSetting = revocationSetting;
	}
	public CreateNamespaceRequest withRevocationSetting(RevocationSetting revocationSetting) {
		this.revocationSetting = revocationSetting;
		return this;
	}
	public LogSetting getLogSetting() {
		return logSetting;
	}
	public void setLogSetting(LogSetting logSetting) {
		this.logSetting = logSetting;
	}
	public CreateNamespaceRequest withLogSetting(LogSetting logSetting) {
		this.logSetting = logSetting;
		return this;
	}

    public static CreateNamespaceRequest fromJson(JsonNode data) {
        if (data == null) {
            return null;
        }
        return new CreateNamespaceRequest()
            .withName(data.get("name") == null || data.get("name").isNull() ? null : data.get("name").asText())
            .withDescription(data.get("description") == null || data.get("description").isNull() ? null : data.get("description").asText())
            .withTransactionSetting(data.get("transactionSetting") == null || data.get("transactionSetting").isNull() ? null : TransactionSetting.fromJson(data.get("transactionSetting")))
            .withTransactionSettingV2(data.get("transactionSettingV2") == null || data.get("transactionSettingV2").isNull() ? null : TransactionSettingV2.fromJson(data.get("transactionSettingV2")))
            .withChangePasswordIfTakeOver(data.get("changePasswordIfTakeOver") == null || data.get("changePasswordIfTakeOver").isNull() ? null : data.get("changePasswordIfTakeOver").booleanValue())
            .withDifferentUserIdForLoginAndDataRetention(data.get("differentUserIdForLoginAndDataRetention") == null || data.get("differentUserIdForLoginAndDataRetention").isNull() ? null : data.get("differentUserIdForLoginAndDataRetention").booleanValue())
            .withCreateAccountScript(data.get("createAccountScript") == null || data.get("createAccountScript").isNull() ? null : ScriptSetting.fromJson(data.get("createAccountScript")))
            .withAuthenticationScript(data.get("authenticationScript") == null || data.get("authenticationScript").isNull() ? null : ScriptSetting.fromJson(data.get("authenticationScript")))
            .withCreateTakeOverScript(data.get("createTakeOverScript") == null || data.get("createTakeOverScript").isNull() ? null : ScriptSetting.fromJson(data.get("createTakeOverScript")))
            .withDoTakeOverScript(data.get("doTakeOverScript") == null || data.get("doTakeOverScript").isNull() ? null : ScriptSetting.fromJson(data.get("doTakeOverScript")))
            .withBanScript(data.get("banScript") == null || data.get("banScript").isNull() ? null : ScriptSetting.fromJson(data.get("banScript")))
            .withUnBanScript(data.get("unBanScript") == null || data.get("unBanScript").isNull() ? null : ScriptSetting.fromJson(data.get("unBanScript")))
            .withAccountDeletionSetting(data.get("accountDeletionSetting") == null || data.get("accountDeletionSetting").isNull() ? null : AccountDeletionSetting.fromJson(data.get("accountDeletionSetting")))
            .withRequestDeletionScript(data.get("requestDeletionScript") == null || data.get("requestDeletionScript").isNull() ? null : ScriptSetting.fromJson(data.get("requestDeletionScript")))
            .withCancelDeletionScript(data.get("cancelDeletionScript") == null || data.get("cancelDeletionScript").isNull() ? null : ScriptSetting.fromJson(data.get("cancelDeletionScript")))
            .withExecuteDeletionScript(data.get("executeDeletionScript") == null || data.get("executeDeletionScript").isNull() ? null : ScriptSetting.fromJson(data.get("executeDeletionScript")))
            .withRevocationSetting(data.get("revocationSetting") == null || data.get("revocationSetting").isNull() ? null : RevocationSetting.fromJson(data.get("revocationSetting")))
            .withLogSetting(data.get("logSetting") == null || data.get("logSetting").isNull() ? null : LogSetting.fromJson(data.get("logSetting")));
    }

    public JsonNode toJson() {
        return new ObjectMapper().valueToTree(
            new HashMap<String, Object>() {{
                put("name", getName());
                put("description", getDescription());
                put("transactionSetting", getTransactionSetting() != null ? getTransactionSetting().toJson() : null);
                put("transactionSettingV2", getTransactionSettingV2() != null ? getTransactionSettingV2().toJson() : null);
                put("changePasswordIfTakeOver", getChangePasswordIfTakeOver());
                put("differentUserIdForLoginAndDataRetention", getDifferentUserIdForLoginAndDataRetention());
                put("createAccountScript", getCreateAccountScript() != null ? getCreateAccountScript().toJson() : null);
                put("authenticationScript", getAuthenticationScript() != null ? getAuthenticationScript().toJson() : null);
                put("createTakeOverScript", getCreateTakeOverScript() != null ? getCreateTakeOverScript().toJson() : null);
                put("doTakeOverScript", getDoTakeOverScript() != null ? getDoTakeOverScript().toJson() : null);
                put("banScript", getBanScript() != null ? getBanScript().toJson() : null);
                put("unBanScript", getUnBanScript() != null ? getUnBanScript().toJson() : null);
                put("accountDeletionSetting", getAccountDeletionSetting() != null ? getAccountDeletionSetting().toJson() : null);
                put("requestDeletionScript", getRequestDeletionScript() != null ? getRequestDeletionScript().toJson() : null);
                put("cancelDeletionScript", getCancelDeletionScript() != null ? getCancelDeletionScript().toJson() : null);
                put("executeDeletionScript", getExecuteDeletionScript() != null ? getExecuteDeletionScript().toJson() : null);
                put("revocationSetting", getRevocationSetting() != null ? getRevocationSetting().toJson() : null);
                put("logSetting", getLogSetting() != null ? getLogSetting().toJson() : null);
            }}
        );
    }
}