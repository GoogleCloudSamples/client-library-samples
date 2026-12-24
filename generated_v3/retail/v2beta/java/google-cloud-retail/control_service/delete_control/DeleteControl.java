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

package com.google.cloud.retail.v2beta;

// [START retail_v2beta_controlservice_control_delete]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.retail.v2beta.ControlName;
import com.google.cloud.retail.v2beta.ControlServiceClient;
import com.google.cloud.retail.v2beta.DeleteControlRequest;

public class DeleteControl {

  public static void main(String[] args) throws Exception {
    String locationId = "example-location_id";
    String catalogId = "example-catalog_id";
    String controlId = "example-control_id";
    String projectId = "example-project_id";
    deleteControl(locationId, catalogId, controlId, projectId);
  }

  public static void deleteControl(
      String locationId, String catalogId, String controlId, String projectId) throws Exception {
    try (ControlServiceClient client = ControlServiceClient.create()) {
      String name = ControlName.format(projectId, locationId, catalogId, controlId);
      DeleteControlRequest request = DeleteControlRequest.newBuilder().setName(name).build();

      client.deleteControl(request);
      System.out.println("Deleted control: " + name);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: DeleteControl request failed for control "
              + controlId
              + " in catalog "
              + catalogId
              + ", project "
              + projectId
              + ", location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END retail_v2beta_controlservice_control_delete]