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

// [START analyticshub_v1_analyticshubservice_subscription_delete]
import com.google.cloud.bigquery.analyticshub.v1.AnalyticsHubServiceClient;
import com.google.cloud.bigquery.analyticshub.v1.SubscriptionName;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class DeleteSubscription {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String subscriptionId = "example-subscription-id";
    deleteSubscription(projectId, locationId, subscriptionId);
  }

  public static void deleteSubscription(String projectId, String locationId, String subscriptionId)
      throws IOException, ExecutionException, InterruptedException, TimeoutException {
    try (AnalyticsHubServiceClient client = AnalyticsHubServiceClient.create()) {
      String name = SubscriptionName.of(projectId, locationId, subscriptionId).toString();
      client.deleteSubscriptionAsync(name).get(5, TimeUnit.MINUTES);
      System.out.println("Subscription deleted: " + name);
    }
  }
}
// [END analyticshub_v1_analyticshubservice_subscription_delete]