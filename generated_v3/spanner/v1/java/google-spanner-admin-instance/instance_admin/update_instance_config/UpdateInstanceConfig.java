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

package com.google.cloud.spanner.admin.instance.v1;

// [START spanner_v1_instanceadmin_instanceconfig_update]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.spanner.admin.instance.v1.InstanceAdminClient;
import com.google.protobuf.FieldMask;
import com.google.spanner.admin.instance.v1.InstanceConfig;
import com.google.spanner.admin.instance.v1.InstanceConfigName;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class UpdateInstanceConfig {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String instanceConfigId = "custom-example-instance-config-id";
    updateInstanceConfig(projectId, instanceConfigId);
  }

  public static void updateInstanceConfig(String projectId, String instanceConfigId)
      throws Exception {
    try (InstanceAdminClient client = InstanceAdminClient.create()) {
      InstanceConfig instanceConfig =
          InstanceConfig.newBuilder()
              .setName(InstanceConfigName.of(projectId, instanceConfigId).toString())
              .setDisplayName("updated-config-display-name")
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("display_name").build();

      // Initiate the long-running operation to update the instance configuration
      InstanceConfig updatedConfig =
          client.updateInstanceConfigAsync(instanceConfig, updateMask).get(5, TimeUnit.MINUTES);

      System.out.println("Updated instance configuration: " + updatedConfig.getName());
    } catch (ApiException e) {
      System.err.println(
          "Error: UpdateInstanceConfig request failed for instance config "
              + instanceConfigId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (ExecutionException e) {
      if (e.getCause() instanceof ApiException) {
        ApiException apiException = (ApiException) e.getCause();
        System.err.println(
            "Error: UpdateInstanceConfig request failed for instance config "
                + instanceConfigId
                + " in project "
                + projectId
                + ": "
                + apiException.getMessage());
      } else {
        System.err.println(
            "Error: UpdateInstanceConfig operation execution failed for instance config "
                + instanceConfigId
                + " in project "
                + projectId
                + ": "
                + e.getMessage());
      }
    } catch (InterruptedException e) {
      System.err.println(
          "Error: Operation interrupted while updating instance config "
              + instanceConfigId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
      Thread.currentThread().interrupt();
    } catch (TimeoutException e) {
      System.err.println(
          "Error: Operation timed out while updating instance config "
              + instanceConfigId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to initialize InstanceAdminClient: " + e.getMessage());
    }
  }
}
// [END spanner_v1_instanceadmin_instanceconfig_update]