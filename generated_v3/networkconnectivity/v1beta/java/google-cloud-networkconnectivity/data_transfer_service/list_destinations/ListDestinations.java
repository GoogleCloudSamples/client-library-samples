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

package com.google.cloud.networkconnectivity.v1beta;

// [START networkconnectivity_v1beta_datatransferservice_destinations_list]
import com.google.cloud.networkconnectivity.v1beta.DataTransferServiceClient;
import com.google.cloud.networkconnectivity.v1beta.Destination;
import com.google.cloud.networkconnectivity.v1beta.ListDestinationsRequest;
import java.io.IOException;

public class ListDestinations {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String multicloudDataTransferConfigId = "example-multicloud_data_transfer_config_id";
    listDestinations(projectId, locationId, multicloudDataTransferConfigId);
  }

  /** Lists Destination resources in a MulticloudDataTransferConfig. */
  public static void listDestinations(
      String projectId, String locationId, String multicloudDataTransferConfigId)
      throws Exception {
    // Initialize client that will be closed when the block is finished
    try (DataTransferServiceClient client = DataTransferServiceClient.create()) {
      String parent =
          String.format(
              "projects/%s/locations/%s/multicloudDataTransferConfigs/%s",
              projectId, locationId, multicloudDataTransferConfigId);

      ListDestinationsRequest request =
          ListDestinationsRequest.newBuilder().setParent(parent).build();

      for (Destination destination : client.listDestinations(request).iterateAll()) {
        System.out.println("Destination name: " + destination.getName());
        if (destination.hasCreateTime()) {
          System.out.println("Create time: " + destination.getCreateTime().getSeconds());
        }
        System.out.println("IP prefix: " + destination.getIpPrefix());
      }
    }
  }
}
// [END networkconnectivity_v1beta_datatransferservice_destinations_list]