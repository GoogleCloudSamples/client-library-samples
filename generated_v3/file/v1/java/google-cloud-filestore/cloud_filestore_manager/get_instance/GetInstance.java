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

package com.google.cloud.filestore.v1;

// [START file_v1_cloudfilestoremanager_instance_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.filestore.v1.CloudFilestoreManagerClient;
import com.google.cloud.filestore.v1.Instance;
import com.google.cloud.filestore.v1.InstanceName;
import java.io.IOException;

public class GetInstance {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String instanceId = "example-instance-id";
    getInstance(projectId, locationId, instanceId);
  }

  public static void getInstance(String projectId, String locationId, String instanceId)
      throws Exception {
    // Initialize the Filestore client using Application Default Credentials
    try (CloudFilestoreManagerClient client = CloudFilestoreManagerClient.create()) {
      String name = InstanceName.of(projectId, locationId, instanceId).toString();

      Instance instance = client.getInstance(name);

      System.out.println("Instance retrieved: " + instance.getName());
      System.out.println("State: " + instance.getState());
      System.out.println("Tier: " + instance.getTier());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: GetInstance request failed for instance "
              + instanceId
              + " in location "
              + locationId
              + " and project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END file_v1_cloudfilestoremanager_instance_get]