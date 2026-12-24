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

package com.google.cloud.deploy.v1;

// [START clouddeploy_v1_clouddeploy_deploypolicy_delete]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.deploy.v1.CloudDeployClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class DeleteDeployPolicy {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String deployPolicyId = "example-deploy_policy_id";
    String locationId = "example-location_id";
    deleteDeployPolicy(projectId, deployPolicyId, locationId);
  }

  public static void deleteDeployPolicy(String projectId, String deployPolicyId, String locationId)
      throws Exception {
    try (CloudDeployClient client = CloudDeployClient.create()) {
      String name = DeployPolicyName.of(projectId, locationId, deployPolicyId).toString();
      client.deleteDeployPolicyAsync(name).get(5, TimeUnit.MINUTES);
      System.out.println("Deleted deploy policy: " + name);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: DeleteDeployPolicy request failed for deploy policy "
              + deployPolicyId
              + " in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (ExecutionException e) {
      System.err.println(
          "Error: DeleteDeployPolicy operation failed for deploy policy "
              + deployPolicyId
              + " in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (InterruptedException e) {
      System.err.println(
          "Error: DeleteDeployPolicy operation was interrupted for deploy policy "
              + deployPolicyId
              + " in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
      Thread.currentThread().interrupt();
    } catch (TimeoutException e) {
      System.err.println(
          "Error: DeleteDeployPolicy operation timed out for deploy policy "
              + deployPolicyId
              + " in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: CloudDeployClient initialization failed for project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END clouddeploy_v1_clouddeploy_deploypolicy_delete]