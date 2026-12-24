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

package com.google.cloud.clouddms.v1;

// [START datamigration_v1_datamigrationservice_rollback_conversion_workspace]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.clouddms.v1.ConversionWorkspace;
import com.google.cloud.clouddms.v1.ConversionWorkspaceName;
import com.google.cloud.clouddms.v1.DataMigrationServiceClient;
import com.google.cloud.clouddms.v1.RollbackConversionWorkspaceRequest;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class RollbackConversionWorkspace {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String conversionWorkspaceId = "example-conversion_workspace_id";
    rollbackConversionWorkspace(projectId, locationId, conversionWorkspaceId);
  }

  public static void rollbackConversionWorkspace(
      String projectId, String locationId, String conversionWorkspaceId) throws Exception {
    try (DataMigrationServiceClient client = DataMigrationServiceClient.create()) {
      String name =
          ConversionWorkspaceName.of(projectId, locationId, conversionWorkspaceId).toString();

      RollbackConversionWorkspaceRequest request =
          RollbackConversionWorkspaceRequest.newBuilder().setName(name).build();

      // RollbackConversionWorkspace is a long-running operation; wait for it to complete.
      ConversionWorkspace response = client.rollbackConversionWorkspaceAsync(request).get();
      System.out.println("Rolled back conversion workspace: " + response.getName());
    } catch (ApiException e) {
      System.err.println(
          "Error: RollbackConversionWorkspace request failed for conversion workspace "
              + conversionWorkspaceId
              + " in project "
              + projectId
              + " at location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
      System.err.println(
          "Error: RollbackConversionWorkspace operation was interrupted for conversion workspace "
              + conversionWorkspaceId
              + " in project "
              + projectId
              + " at location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (ExecutionException e) {
      System.err.println(
          "Error: RollbackConversionWorkspace operation failed for conversion workspace "
              + conversionWorkspaceId
              + " in project "
              + projectId
              + " at location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println("Error: Failed to create DataMigrationServiceClient: " + e.getMessage());
    }
  }
}
// [END datamigration_v1_datamigrationservice_rollback_conversion_workspace]