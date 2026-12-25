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

// [START analyticshub_v1_analyticshubservice_subscribe_listing]
import com.google.cloud.bigquery.analyticshub.v1.AnalyticsHubServiceClient;
import com.google.cloud.bigquery.analyticshub.v1.DestinationDataset;
import com.google.cloud.bigquery.analyticshub.v1.DestinationDatasetReference;
import com.google.cloud.bigquery.analyticshub.v1.SubscribeListingRequest;
import com.google.cloud.bigquery.analyticshub.v1.SubscribeListingResponse;
import java.io.IOException;

public class SubscribeListing {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String dataExchangeId = "example-data-exchange-id";
    String listingId = "example-listing-id";
    subscribeListing(projectId, locationId, dataExchangeId, listingId);
  }

  public static void subscribeListing(
      String projectId, String locationId, String dataExchangeId, String listingId)
      throws IOException {
    try (AnalyticsHubServiceClient client = AnalyticsHubServiceClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/dataExchanges/%s/listings/%s",
              projectId, locationId, dataExchangeId, listingId);

      DestinationDataset destinationDataset =
          DestinationDataset.newBuilder()
              .setDatasetReference(
                  DestinationDatasetReference.newBuilder()
                      .setProjectId(projectId)
                      .setDatasetId("subscribed_dataset")
                      .build())
              .setLocation(locationId)
              .build();

      SubscribeListingRequest request =
          SubscribeListingRequest.newBuilder()
              .setName(name)
              .setDestinationDataset(destinationDataset)
              .build();

      SubscribeListingResponse response = client.subscribeListing(request);
      System.out.println("Subscribed to listing: " + response.getSubscription().getName());
    }
  }
}
// [END analyticshub_v1_analyticshubservice_subscribe_listing]