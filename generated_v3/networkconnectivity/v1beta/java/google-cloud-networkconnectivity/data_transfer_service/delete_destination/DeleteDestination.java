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

// [START networkconnectivity_v1beta_datatransferservice_destination_delete]
import com.google.cloud.networkconnectivity.v1beta.DataTransferServiceClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class DeleteDestination {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String multicloudDataTransferConfigId = "example-multicloud_data_transfer_config_id";
    String destinationId = "example-destination_id";
    deleteDestination(projectId, locationId, multicloudDataTransferConfigId, destinationId);
  }

  public static void deleteDestination(
      String projectId,
      String locationId,
      String multicloudDataTransferConfigId,
      String destinationId)
      throws Exception {
    try (DataTransferServiceClient client = DataTransferServiceClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/multicloudDataTransferConfigs/%s/destinations/%s",
              projectId, locationId, multicloudDataTransferConfigId, destinationId);

      // DeleteDestination is a long-running operation. Wait for completion.
      client.deleteDestinationAsync(name).get(5, TimeUnit.MINUTES);
      System.out.printf("Deleted destination: %s%n", name);
    }
  }
}
// [END networkconnectivity_v1beta_datatransferservice_destination_delete]