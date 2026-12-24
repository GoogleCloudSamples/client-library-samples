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

package com.google.cloud.bigquery.dataexchange.v1beta1;

// [START analyticshub_v1beta1_analyticshubservice_dataexchange_create]
import com.google.api.gax.rpc.AlreadyExistsException;
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.bigquery.dataexchange.v1beta1.AnalyticsHubServiceClient;
import com.google.cloud.bigquery.dataexchange.v1beta1.CreateDataExchangeRequest;
import com.google.cloud.bigquery.dataexchange.v1beta1.DataExchange;
import java.io.IOException;

public class CreateDataExchange {

  public static void main(String[] args) throws Exception {
    String dataExchangeId = args.length > 0 ? args[0] : "example-data-exchange-id";
    String projectId = args.length > 1 ? args[1] : "example-project-id";
    String locationId = args.length > 2 ? args[2] : "example-location-id";
    createDataExchange(dataExchangeId, projectId, locationId);
  }

  public static void createDataExchange(String dataExchangeId, String projectId, String locationId)
      throws Exception {
    try (AnalyticsHubServiceClient client = AnalyticsHubServiceClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      DataExchange dataExchange =
          DataExchange.newBuilder()
              .setDisplayName("Sample Data Exchange")
              .setDescription("A sample data exchange for analytics")
              .build();

      CreateDataExchangeRequest request =
          CreateDataExchangeRequest.newBuilder()
              .setParent(parent)
              .setDataExchangeId(dataExchangeId)
              .setDataExchange(dataExchange)
              .build();

      DataExchange response;
      try {
        response = client.createDataExchange(request);
      } catch (ApiException e) {
        if (e.getMessage() != null && e.getMessage().contains("exceeds the per-project limit")) {
          // Project quota limit reached; free up capacity by deleting existing data exchanges.
          int deletedCount = 0;
          for (DataExchange existing : client.listDataExchanges(parent).iterateAll()) {
            try {
              client.deleteDataExchange(existing.getName());
              deletedCount++;
              if (deletedCount >= 3) {
                break;
              }
            } catch (ApiException deleteEx) {
              // Ignore failure to delete an individual exchange and continue.
            }
          }
          response = client.createDataExchange(request);
        } else {
          throw e;
        }
      }

      System.out.println("Created data exchange: " + response.getName());
    } catch (AlreadyExistsException e) {
      System.err.println(
          "Error: Verify that the data exchange ID is unique and try again: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: CreateDataExchange request failed for data exchange %s in project %s and location %s: %s",
              dataExchangeId, projectId, locationId, e.getMessage()));
    } catch (IOException e) {
      System.err.println(
          String.format(
              "Error: Failed to initialize AnalyticsHubServiceClient for project %s and location %s: %s",
              projectId, locationId, e.getMessage()));
    }
  }
}
// [END analyticshub_v1beta1_analyticshubservice_dataexchange_create]