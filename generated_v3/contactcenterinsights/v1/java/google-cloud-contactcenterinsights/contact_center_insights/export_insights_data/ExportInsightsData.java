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

package com.google.cloud.contactcenterinsights.v1;

// [START contactcenterinsights_v1_contactcenterinsights_export_insights_data]
import com.google.api.gax.longrunning.OperationFuture;
import com.google.cloud.contactcenterinsights.v1.ContactCenterInsightsClient;
import com.google.cloud.contactcenterinsights.v1.ContactCenterInsightsSettings;
import com.google.cloud.contactcenterinsights.v1.ExportInsightsDataMetadata;
import com.google.cloud.contactcenterinsights.v1.ExportInsightsDataRequest;
import com.google.cloud.contactcenterinsights.v1.ExportInsightsDataResponse;
import com.google.cloud.contactcenterinsights.v1.LocationName;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class ExportInsightsData {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    exportInsightsData(projectId, locationId);
  }

  public static void exportInsightsData(String projectId, String locationId) throws Exception {
    String endpoint = String.format("%s-contactcenterinsights.googleapis.com:443", locationId);
    ContactCenterInsightsSettings settings =
        ContactCenterInsightsSettings.newBuilder().setEndpoint(endpoint).build();
    try (ContactCenterInsightsClient client = ContactCenterInsightsClient.create(settings)) {
      String parent = LocationName.of(projectId, locationId).toString();
      ExportInsightsDataRequest.BigQueryDestination bigQueryDestination =
          ExportInsightsDataRequest.BigQueryDestination.newBuilder()
              .setProjectId(projectId)
              .setDataset("insights_export_dataset")
              .setTable("insights_export_table")
              .build();

      ExportInsightsDataRequest request =
          ExportInsightsDataRequest.newBuilder()
              .setParent(parent)
              .setBigQueryDestination(bigQueryDestination)
              .build();

      OperationFuture<ExportInsightsDataResponse, ExportInsightsDataMetadata> future =
          client.exportInsightsDataAsync(request);

      ExportInsightsDataResponse response = future.get(20, TimeUnit.MINUTES);
      System.out.println("Exported insights data successfully to BigQuery: " + response);
    }
  }
}
// [END contactcenterinsights_v1_contactcenterinsights_export_insights_data]