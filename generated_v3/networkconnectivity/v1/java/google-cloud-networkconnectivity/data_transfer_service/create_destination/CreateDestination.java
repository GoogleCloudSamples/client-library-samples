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

package com.google.cloud.networkconnectivity.v1;

// [START networkconnectivity_v1_datatransferservice_destination_create]
import com.google.cloud.networkconnectivity.v1.DataTransferServiceClient;
import com.google.cloud.networkconnectivity.v1.DataTransferServiceSettings;
import com.google.cloud.networkconnectivity.v1.Destination;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class CreateDestination {

  public static void main(String[] args)
      throws IOException, ExecutionException, InterruptedException, TimeoutException {
    String destinationId = "example-destination-id";
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String multicloudDataTransferConfigId = "example-multicloud-data-transfer-config-id";
    createDestination(destinationId, projectId, locationId, multicloudDataTransferConfigId);
  }

  public static void createDestination(
      String destinationId,
      String projectId,
      String locationId,
      String multicloudDataTransferConfigId)
      throws IOException, ExecutionException, InterruptedException, TimeoutException {
    DataTransferServiceSettings settings =
        DataTransferServiceSettings.newBuilder()
            .setTransportChannelProvider(
                DataTransferServiceSettings.defaultGrpcTransportProviderBuilder()
                    .setMaxInboundMetadataSize(1024 * 1024)
                    .build())
            .build();
    try (DataTransferServiceClient client = DataTransferServiceClient.create(settings)) {
      String parent =
          String.format(
              "projects/%s/locations/%s/multicloudDataTransferConfigs/%s",
              projectId, locationId, multicloudDataTransferConfigId);

      Destination destination =
          Destination.newBuilder()
              .setDescription("Sample data transfer destination")
              .setIpPrefix("192.0.2.0/24")
              .addEndpoints(
                  Destination.DestinationEndpoint.newBuilder()
                      .setAsn(16509L)
                      .setCsp("AWS")
                      .build())
              .build();

      Destination response =
          client
              .createDestinationAsync(parent, destination, destinationId)
              .get(5, TimeUnit.MINUTES);

      System.out.println("Created destination: " + response.getName());
    }
  }
}
// [END networkconnectivity_v1_datatransferservice_destination_create]