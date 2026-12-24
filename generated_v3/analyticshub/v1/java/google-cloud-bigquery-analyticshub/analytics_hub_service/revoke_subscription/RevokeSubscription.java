// Copyright 2026 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package com.google.cloud.bigquery.analyticshub.v1;

// [START analyticshub_v1_analyticshubservice_revoke_subscription]
import com.google.cloud.bigquery.analyticshub.v1.AnalyticsHubServiceClient;
import com.google.cloud.bigquery.analyticshub.v1.RevokeSubscriptionRequest;
import com.google.cloud.bigquery.analyticshub.v1.RevokeSubscriptionResponse;
import com.google.cloud.bigquery.analyticshub.v1.SubscriptionName;
import java.io.IOException;

public class RevokeSubscription {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "us";
    String subscriptionId = "example-subscription";
    revokeSubscription(projectId, locationId, subscriptionId);
  }

  /** Revokes an Analytics Hub subscription. */
  public static void revokeSubscription(String projectId, String locationId, String subscriptionId)
      throws IOException {
    try (AnalyticsHubServiceClient client = AnalyticsHubServiceClient.create()) {
      String name = SubscriptionName.of(projectId, locationId, subscriptionId).toString();

      RevokeSubscriptionRequest request =
          RevokeSubscriptionRequest.newBuilder().setName(name).build();

      RevokeSubscriptionResponse response = client.revokeSubscription(request);

      System.out.println("Revoked subscription successfully: " + name);
      System.out.println("Response: " + response);
    }
  }
}
// [END analyticshub_v1_analyticshubservice_revoke_subscription]