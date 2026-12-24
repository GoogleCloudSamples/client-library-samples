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

package com.google.cloud.bigquery.datatransfer.v1;

// [START bigquerydatatransfer_v1_datatransferservice_transferconfigs_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.bigquery.datatransfer.v1.DataTransferServiceClient;
import com.google.cloud.bigquery.datatransfer.v1.ListTransferConfigsRequest;
import com.google.cloud.bigquery.datatransfer.v1.TransferConfig;

public class ListTransferConfigs {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    listTransferConfigs(projectId, locationId);
  }

  public static void listTransferConfigs(String projectId, String locationId) throws Exception {
    try (DataTransferServiceClient client = DataTransferServiceClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      ListTransferConfigsRequest request =
          ListTransferConfigsRequest.newBuilder().setParent(parent).build();

      for (TransferConfig transferConfig : client.listTransferConfigs(request).iterateAll()) {
        System.out.println("Transfer config name: " + transferConfig.getName());
        System.out.println("Display name: " + transferConfig.getDisplayName());
        System.out.println("Data source ID: " + transferConfig.getDataSourceId());
        System.out.println("Destination dataset ID: " + transferConfig.getDestinationDatasetId());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListTransferConfigs request failed for project "
              + projectId
              + " in location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END bigquerydatatransfer_v1_datatransferservice_transferconfigs_list]