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

package com.google.cloud.workstations.v1beta;

// [START workstations_v1beta_workstations_push_credentials]
import com.google.cloud.workstations.v1beta.PushCredentialsRequest;
import com.google.cloud.workstations.v1beta.Workstation;
import com.google.cloud.workstations.v1beta.WorkstationName;
import com.google.cloud.workstations.v1beta.WorkstationsClient;
import com.google.protobuf.Timestamp;
import java.io.IOException;
import java.time.Instant;
import java.util.concurrent.ExecutionException;

public class PushCredentials {

  public static void main(String[] args)
      throws IOException, ExecutionException, InterruptedException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String workstationClusterId = "example-workstation-cluster-id";
    String workstationConfigId = "example-workstation-config-id";
    String workstationId = "example-workstation-id";
    pushCredentials(
        projectId, locationId, workstationClusterId, workstationConfigId, workstationId);
  }

  /** Pushes application default credentials to a running workstation. */
  public static void pushCredentials(
      String projectId,
      String locationId,
      String workstationClusterId,
      String workstationConfigId,
      String workstationId)
      throws IOException, ExecutionException, InterruptedException {
    try (WorkstationsClient client = WorkstationsClient.create()) {
      // The target workstation must be in the STATE_RUNNING state and its
      // configuration must have enable_pushing_credentials set to true.
      String workstation =
          WorkstationName.of(
                  projectId,
                  locationId,
                  workstationClusterId,
                  workstationConfigId,
                  workstationId)
              .toString();
      PushCredentialsRequest.OAuthToken applicationDefaultCredentials =
          PushCredentialsRequest.OAuthToken.newBuilder()
              .setAccessToken("example-access-token")
              .setEmail("user@example.com")
              .setScopes("https://www.googleapis.com/auth/cloud-platform")
              .setExpireTime(
                  Timestamp.newBuilder()
                      .setSeconds(Instant.now().plusSeconds(3600).getEpochSecond())
                      .build())
              .build();

      PushCredentialsRequest request =
          PushCredentialsRequest.newBuilder()
              .setWorkstation(workstation)
              .setApplicationDefaultCredentials(applicationDefaultCredentials)
              .build();

      // PushCredentials is a long-running operation; block until completion.
      Workstation response = client.pushCredentialsAsync(request).get();
      System.out.println("Resource ID: " + response.getName());
      System.out.println("Display Name: " + response.getDisplayName());
      System.out.println("Creation Date: " + response.getCreateTime());
      System.out.println("State: " + response.getState());
    }
  }
}
// [END workstations_v1beta_workstations_push_credentials]