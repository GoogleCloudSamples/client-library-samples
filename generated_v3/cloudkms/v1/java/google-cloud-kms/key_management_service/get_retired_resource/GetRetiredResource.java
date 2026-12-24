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

package com.google.cloud.kms.v1;

// [START cloudkms_v1_keymanagementservice_retiredresource_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.kms.v1.KeyManagementServiceClient;
import com.google.cloud.kms.v1.RetiredResource;
import java.io.IOException;

public class GetRetiredResource {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String retiredResourceId = "example-retired_resource_id";
    getRetiredResource(projectId, locationId, retiredResourceId);
  }

  public static void getRetiredResource(
      String projectId, String locationId, String retiredResourceId) throws Exception {
    try (KeyManagementServiceClient client = KeyManagementServiceClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/retiredResources/%s",
              projectId, locationId, retiredResourceId);

      RetiredResource retiredResource = client.getRetiredResource(name);
      System.out.println("Retrieved retired resource: " + retiredResource.getName());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: GetRetiredResource request failed for retired resource %s in location %s, project %s: %s",
              retiredResourceId, locationId, projectId, e.getMessage()));
    } catch (IOException e) {
      System.err.println(
          String.format(
              "Error: KeyManagementServiceClient initialization failed for project %s: %s",
              projectId, e.getMessage()));
    }
  }
}
// [END cloudkms_v1_keymanagementservice_retiredresource_get]