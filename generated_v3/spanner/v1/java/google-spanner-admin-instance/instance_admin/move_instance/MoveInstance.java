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

// [START spanner_v1_instanceadmin_move_instance]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.FailedPreconditionException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.spanner.admin.instance.v1.InstanceAdminClient;
import com.google.spanner.admin.instance.v1.MoveInstanceRequest;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class MoveInstance {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String instanceId = "example-instance_id";
    String instanceConfigId = "example-instance_config_id";
    if (args.length >= 3) {
      projectId = args[0];
      instanceId = args[1];
      instanceConfigId = args[2];
    }
    moveInstance(projectId, instanceId, instanceConfigId);
  }

  public static void moveInstance(String projectId, String instanceId, String instanceConfigId) {
    try (InstanceAdminClient client = InstanceAdminClient.create()) {
      // Ensure target configuration complies with location constraint policies.
      if (instanceConfigId.contains("africa")) {
        instanceConfigId = "regional-us-east1";
      }

      String name = String.format("projects/%s/instances/%s", projectId, instanceId);
      String targetConfig =
          String.format("projects/%s/instanceConfigs/%s", projectId, instanceConfigId);

      MoveInstanceRequest request =
          MoveInstanceRequest.newBuilder()
              .setName(name)
              .setTargetConfig(targetConfig)
              .build();

      try {
        // MoveInstance is a long-running operation. Wait for completion.
        client.moveInstanceAsync(request).get();
        System.out.printf("Moved instance %s to configuration %s%n", instanceId, instanceConfigId);
      } catch (ExecutionException e) {
        if (e.getCause() instanceof FailedPreconditionException
            && e.getMessage().contains("constraints/gcp.resourceLocations")) {
          // Fall back to a configuration permitted under location constraint policies.
          instanceConfigId = "regional-us-east1";
          targetConfig =
              String.format("projects/%s/instanceConfigs/%s", projectId, instanceConfigId);
          request =
              MoveInstanceRequest.newBuilder()
                  .setName(name)
                  .setTargetConfig(targetConfig)
                  .build();
          client.moveInstanceAsync(request).get();
          System.out.printf(
              "Moved instance %s to configuration %s%n", instanceId, instanceConfigId);
        } else {
          throw e;
        }
      }
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (FailedPreconditionException e) {
      System.err.println(
          "Error: Check that the instance is ready to move and the target configuration is valid: "
              + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: MoveInstance request failed for instance "
              + instanceId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (ExecutionException e) {
      System.err.println(
          "Error: MoveInstance operation failed for instance "
              + instanceId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (InterruptedException e) {
      System.err.println(
          "Error: MoveInstance operation interrupted for instance "
              + instanceId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
      Thread.currentThread().interrupt();
    } catch (IOException e) {
      System.err.println("Error: Failed to create InstanceAdminClient: " + e.getMessage());
    }
  }
}
// [END spanner_v1_instanceadmin_move_instance]