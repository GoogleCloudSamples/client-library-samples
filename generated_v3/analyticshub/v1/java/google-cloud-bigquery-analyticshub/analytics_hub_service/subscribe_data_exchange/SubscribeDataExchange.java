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

package com.google.cloud.analyticshub.v1;

// [START analyticshub_v1_analyticshubservice_subscribe_data_exchange]
import com.google.cloud.bigquery.analyticshub.v1.AnalyticsHubServiceClient;
import com.google.cloud.bigquery.analyticshub.v1.DataExchangeName;
import com.google.cloud.bigquery.analyticshub.v1.SubscribeDataExchangeRequest;
import com.google.cloud.bigquery.analyticshub.v1.SubscribeDataExchangeResponse;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class SubscribeDataExchange {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String dataExchangeId = "example-data_exchange_id";
    String subscriptionId = "example-subscription_id";
    subscribeDataExchange(projectId, locationId, dataExchangeId, subscriptionId);
  }

  public static void subscribeDataExchange(
      String projectId, String locationId, String dataExchangeId, String subscriptionId)
      throws IOException, ExecutionException, InterruptedException {
    try (AnalyticsHubServiceClient client = AnalyticsHubServiceClient.create()) {
      String name = DataExchangeName.of(projectId, locationId, dataExchangeId).toString();
      String destination = String.format("projects/%s/locations/%s", projectId, locationId);

      SubscribeDataExchangeRequest request =
          SubscribeDataExchangeRequest.newBuilder()
              .setName(name)
              .setDestination(destination)
              .setSubscription(subscriptionId)
              .build();

      // SubscribeDataExchange is a long-running operation; wait for execution to complete
      SubscribeDataExchangeResponse response =
          client.subscribeDataExchangeAsync(request).get();

      System.out.println("Subscribed to data exchange: " + response.getSubscription().getName());
    }
  }
}
// [END analyticshub_v1_analyticshubservice_subscribe_data_exchange]