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

package com.google.cloud.backupdr.v1beta;

// [START backupdr_v1beta_backupdr_initialize_service]
import com.google.api.gax.longrunning.OperationFuture;
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.backupdr.v1beta.BackupDRClient;
import com.google.cloud.backupdr.v1beta.InitializeServiceRequest;
import com.google.cloud.backupdr.v1beta.InitializeServiceResponse;
import com.google.cloud.backupdr.v1beta.OperationMetadata;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class InitializeService {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    initializeService(projectId, locationId);
  }

  public static void initializeService(String projectId, String locationId) throws Exception {
    try (BackupDRClient client = BackupDRClient.create()) {
      String name = String.format("projects/%s/locations/%s/serviceConfig", projectId, locationId);
      String resourceType = "compute.googleapis.com/Instance";

      InitializeServiceRequest request =
          InitializeServiceRequest.newBuilder()
              .setName(name)
              .setResourceType(resourceType)
              .build();

      OperationFuture<InitializeServiceResponse, OperationMetadata> future =
          client.initializeServiceAsync(request);

      // InitializeService is a long-running operation; wait for it to complete.
      InitializeServiceResponse response = future.get(5, TimeUnit.MINUTES);
      System.out.println("Service initialized successfully: " + name);
    } catch (ApiException e) {
      String resourceName =
          String.format("projects/%s/locations/%s/serviceConfig", projectId, locationId);
      System.err.println(
          String.format(
              "Error: InitializeService request failed for %s in project %s and location %s: %s",
              resourceName, projectId, locationId, e.getMessage()));
    }
  }
}
// [END backupdr_v1beta_backupdr_initialize_service]