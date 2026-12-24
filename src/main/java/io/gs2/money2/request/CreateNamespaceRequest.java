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
import io.gs2.money2.model.TransactionSetting;
import io.gs2.money2.model.TransactionSettingV2;
import io.gs2.money2.model.AppleAppStoreSetting;
import io.gs2.money2.model.GooglePlaySetting;
import io.gs2.money2.model.FakeSetting;
import io.gs2.money2.model.PlatformSetting;
import io.gs2.money2.model.ScriptSetting;
import io.gs2.money2.model.MobileNotificationMessage;
import io.gs2.money2.model.NotificationSetting;
import io.gs2.money2.model.LogSetting;

@SuppressWarnings("serial")
@JsonIgnoreProperties(ignoreUnknown=true)
public class CreateNamespaceRequest extends Gs2BasicRequest<CreateNamespaceRequest> {
    private String name;
    private String currencyUsagePriority;
    private String description;
    private TransactionSetting transactionSetting;
    private TransactionSettingV2 transactionSettingV2;
    private Boolean sharedFreeCurrency;
    private PlatformSetting platformSetting;
    private ScriptSetting depositBalanceScript;
    private ScriptSetting withdrawBalanceScript;
    private ScriptSetting verifyReceiptScript;
    private String subscribeScript;
    private String renewScript;
    private String unsubscribeScript;
    private ScriptSetting takeOverScript;
    private String refundScript;
    private NotificationSetting changeSubscriptionStatusNotification;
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
	public String getCurrencyUsagePriority() {
		return currencyUsagePriority;
	}
	public void setCurrencyUsagePriority(String currencyUsagePriority) {
		this.currencyUsagePriority = currencyUsagePriority;
	}
	public CreateNamespaceRequest withCurrencyUsagePriority(String currencyUsagePriority) {
		this.currencyUsagePriority = currencyUsagePriority;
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
	public Boolean getSharedFreeCurrency() {
		return sharedFreeCurrency;
	}
	public void setSharedFreeCurrency(Boolean sharedFreeCurrency) {
		this.sharedFreeCurrency = sharedFreeCurrency;
	}
	public CreateNamespaceRequest withSharedFreeCurrency(Boolean sharedFreeCurrency) {
		this.sharedFreeCurrency = sharedFreeCurrency;
		return this;
	}
	public PlatformSetting getPlatformSetting() {
		return platformSetting;
	}
	public void setPlatformSetting(PlatformSetting platformSetting) {
		this.platformSetting = platformSetting;
	}
	public CreateNamespaceRequest withPlatformSetting(PlatformSetting platformSetting) {
		this.platformSetting = platformSetting;
		return this;
	}
	public ScriptSetting getDepositBalanceScript() {
		return depositBalanceScript;
	}
	public void setDepositBalanceScript(ScriptSetting depositBalanceScript) {
		this.depositBalanceScript = depositBalanceScript;
	}
	public CreateNamespaceRequest withDepositBalanceScript(ScriptSetting depositBalanceScript) {
		this.depositBalanceScript = depositBalanceScript;
		return this;
	}
	public ScriptSetting getWithdrawBalanceScript() {
		return withdrawBalanceScript;
	}
	public void setWithdrawBalanceScript(ScriptSetting withdrawBalanceScript) {
		this.withdrawBalanceScript = withdrawBalanceScript;
	}
	public CreateNamespaceRequest withWithdrawBalanceScript(ScriptSetting withdrawBalanceScript) {
		this.withdrawBalanceScript = withdrawBalanceScript;
		return this;
	}
	public ScriptSetting getVerifyReceiptScript() {
		return verifyReceiptScript;
	}
	public void setVerifyReceiptScript(ScriptSetting verifyReceiptScript) {
		this.verifyReceiptScript = verifyReceiptScript;
	}
	public CreateNamespaceRequest withVerifyReceiptScript(ScriptSetting verifyReceiptScript) {
		this.verifyReceiptScript = verifyReceiptScript;
		return this;
	}
	public String getSubscribeScript() {
		return subscribeScript;
	}
	public void setSubscribeScript(String subscribeScript) {
		this.subscribeScript = subscribeScript;
	}
	public CreateNamespaceRequest withSubscribeScript(String subscribeScript) {
		this.subscribeScript = subscribeScript;
		return this;
	}
	public String getRenewScript() {
		return renewScript;
	}
	public void setRenewScript(String renewScript) {
		this.renewScript = renewScript;
	}
	public CreateNamespaceRequest withRenewScript(String renewScript) {
		this.renewScript = renewScript;
		return this;
	}
	public String getUnsubscribeScript() {
		return unsubscribeScript;
	}
	public void setUnsubscribeScript(String unsubscribeScript) {
		this.unsubscribeScript = unsubscribeScript;
	}
	public CreateNamespaceRequest withUnsubscribeScript(String unsubscribeScript) {
		this.unsubscribeScript = unsubscribeScript;
		return this;
	}
	public ScriptSetting getTakeOverScript() {
		return takeOverScript;
	}
	public void setTakeOverScript(ScriptSetting takeOverScript) {
		this.takeOverScript = takeOverScript;
	}
	public CreateNamespaceRequest withTakeOverScript(ScriptSetting takeOverScript) {
		this.takeOverScript = takeOverScript;
		return this;
	}
	public String getRefundScript() {
		return refundScript;
	}
	public void setRefundScript(String refundScript) {
		this.refundScript = refundScript;
	}
	public CreateNamespaceRequest withRefundScript(String refundScript) {
		this.refundScript = refundScript;
		return this;
	}
	public NotificationSetting getChangeSubscriptionStatusNotification() {
		return changeSubscriptionStatusNotification;
	}
	public void setChangeSubscriptionStatusNotification(NotificationSetting changeSubscriptionStatusNotification) {
		this.changeSubscriptionStatusNotification = changeSubscriptionStatusNotification;
	}
	public CreateNamespaceRequest withChangeSubscriptionStatusNotification(NotificationSetting changeSubscriptionStatusNotification) {
		this.changeSubscriptionStatusNotification = changeSubscriptionStatusNotification;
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
            .withCurrencyUsagePriority(data.get("currencyUsagePriority") == null || data.get("currencyUsagePriority").isNull() ? null : data.get("currencyUsagePriority").asText())
            .withDescription(data.get("description") == null || data.get("description").isNull() ? null : data.get("description").asText())
            .withTransactionSetting(data.get("transactionSetting") == null || data.get("transactionSetting").isNull() ? null : TransactionSetting.fromJson(data.get("transactionSetting")))
            .withTransactionSettingV2(data.get("transactionSettingV2") == null || data.get("transactionSettingV2").isNull() ? null : TransactionSettingV2.fromJson(data.get("transactionSettingV2")))
            .withSharedFreeCurrency(data.get("sharedFreeCurrency") == null || data.get("sharedFreeCurrency").isNull() ? null : data.get("sharedFreeCurrency").booleanValue())
            .withPlatformSetting(data.get("platformSetting") == null || data.get("platformSetting").isNull() ? null : PlatformSetting.fromJson(data.get("platformSetting")))
            .withDepositBalanceScript(data.get("depositBalanceScript") == null || data.get("depositBalanceScript").isNull() ? null : ScriptSetting.fromJson(data.get("depositBalanceScript")))
            .withWithdrawBalanceScript(data.get("withdrawBalanceScript") == null || data.get("withdrawBalanceScript").isNull() ? null : ScriptSetting.fromJson(data.get("withdrawBalanceScript")))
            .withVerifyReceiptScript(data.get("verifyReceiptScript") == null || data.get("verifyReceiptScript").isNull() ? null : ScriptSetting.fromJson(data.get("verifyReceiptScript")))
            .withSubscribeScript(data.get("subscribeScript") == null || data.get("subscribeScript").isNull() ? null : data.get("subscribeScript").asText())
            .withRenewScript(data.get("renewScript") == null || data.get("renewScript").isNull() ? null : data.get("renewScript").asText())
            .withUnsubscribeScript(data.get("unsubscribeScript") == null || data.get("unsubscribeScript").isNull() ? null : data.get("unsubscribeScript").asText())
            .withTakeOverScript(data.get("takeOverScript") == null || data.get("takeOverScript").isNull() ? null : ScriptSetting.fromJson(data.get("takeOverScript")))
            .withRefundScript(data.get("refundScript") == null || data.get("refundScript").isNull() ? null : data.get("refundScript").asText())
            .withChangeSubscriptionStatusNotification(data.get("changeSubscriptionStatusNotification") == null || data.get("changeSubscriptionStatusNotification").isNull() ? null : NotificationSetting.fromJson(data.get("changeSubscriptionStatusNotification")))
            .withLogSetting(data.get("logSetting") == null || data.get("logSetting").isNull() ? null : LogSetting.fromJson(data.get("logSetting")));
    }

    public JsonNode toJson() {
        return new ObjectMapper().valueToTree(
            new HashMap<String, Object>() {{
                put("name", getName());
                put("currencyUsagePriority", getCurrencyUsagePriority());
                put("description", getDescription());
                put("transactionSetting", getTransactionSetting() != null ? getTransactionSetting().toJson() : null);
                put("transactionSettingV2", getTransactionSettingV2() != null ? getTransactionSettingV2().toJson() : null);
                put("sharedFreeCurrency", getSharedFreeCurrency());
                put("platformSetting", getPlatformSetting() != null ? getPlatformSetting().toJson() : null);
                put("depositBalanceScript", getDepositBalanceScript() != null ? getDepositBalanceScript().toJson() : null);
                put("withdrawBalanceScript", getWithdrawBalanceScript() != null ? getWithdrawBalanceScript().toJson() : null);
                put("verifyReceiptScript", getVerifyReceiptScript() != null ? getVerifyReceiptScript().toJson() : null);
                put("subscribeScript", getSubscribeScript());
                put("renewScript", getRenewScript());
                put("unsubscribeScript", getUnsubscribeScript());
                put("takeOverScript", getTakeOverScript() != null ? getTakeOverScript().toJson() : null);
                put("refundScript", getRefundScript());
                put("changeSubscriptionStatusNotification", getChangeSubscriptionStatusNotification() != null ? getChangeSubscriptionStatusNotification().toJson() : null);
                put("logSetting", getLogSetting() != null ? getLogSetting().toJson() : null);
            }}
        );
    }
}