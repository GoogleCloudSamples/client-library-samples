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

package com.google.cloud.filestore.v1beta1;

// [START file_v1beta1_cloudfilestoremanager_instance_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.filestore.v1beta1.CloudFilestoreManagerClient;
import com.google.cloud.filestore.v1beta1.GetInstanceRequest;
import com.google.cloud.filestore.v1beta1.Instance;
import java.io.IOException;

public class GetInstance {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String instanceId = "example-instance_id";
    getInstance(projectId, locationId, instanceId);
  }

  public static void getInstance(String projectId, String locationId, String instanceId)
      throws Exception {
    try (CloudFilestoreManagerClient client = CloudFilestoreManagerClient.create()) {
      String name =
          String.format("projects/%s/locations/%s/instances/%s", projectId, locationId, instanceId);

      GetInstanceRequest request = GetInstanceRequest.newBuilder().setName(name).build();

      Instance instance = client.getInstance(request);
      System.out.println("Filestore instance retrieved successfully: " + instance.getName());
      System.out.println("Instance state: " + instance.getState());
      System.out.println("Instance tier: " + instance.getTier());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: GetInstance request failed for instance %s in location %s and project %s: %s",
              instanceId, locationId, projectId, e.getMessage()));
    } catch (IOException e) {
      System.err.println("Error: Failed to create CloudFilestoreManagerClient: " + e.getMessage());
    }
  }
}
// [END file_v1beta1_cloudfilestoremanager_instance_get]