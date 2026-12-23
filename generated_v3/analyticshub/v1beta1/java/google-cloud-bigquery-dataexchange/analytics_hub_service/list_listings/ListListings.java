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

package com.google.cloud.analyticshub.v1beta1;

// [START analyticshub_v1beta1_analyticshubservice_listings_list]
import com.google.cloud.bigquery.dataexchange.v1beta1.AnalyticsHubServiceClient;
import com.google.cloud.bigquery.dataexchange.v1beta1.DataExchangeName;
import com.google.cloud.bigquery.dataexchange.v1beta1.Listing;
import java.io.IOException;

public class ListListings {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String dataExchangeId = "example-data-exchange-id";
    listListings(projectId, locationId, dataExchangeId);
  }

  public static void listListings(String projectId, String locationId, String dataExchangeId)
      throws IOException {
    // Initialize the Analytics Hub client using Application Default Credentials (ADC).
    try (AnalyticsHubServiceClient client = AnalyticsHubServiceClient.create()) {
      String parent = DataExchangeName.of(projectId, locationId, dataExchangeId).toString();

      // Retrieve and print each listing in the specified data exchange.
      for (Listing listing : client.listListings(parent).iterateAll()) {
        System.out.println("Listing name: " + listing.getName());
        System.out.println("Display name: " + listing.getDisplayName());
      }
    }
  }
}
// [END analyticshub_v1beta1_analyticshubservice_listings_list]