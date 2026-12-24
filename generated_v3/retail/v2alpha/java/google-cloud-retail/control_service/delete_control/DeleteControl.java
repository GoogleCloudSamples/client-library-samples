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

package com.google.cloud.retail.v2alpha;

// [START retail_v2alpha_controlservice_control_delete]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.retail.v2alpha.ControlServiceClient;

public class DeleteControl {

  public static void main(String[] args) throws Exception {
    String locationId = "global";
    String catalogId = "default_catalog";
    String controlId = "example-control-id";
    String projectNumber = "example-project-number";
    deleteControl(locationId, catalogId, controlId, projectNumber);
  }

  public static void deleteControl(
      String locationId, String catalogId, String controlId, String projectNumber)
      throws Exception {
    try (ControlServiceClient client = ControlServiceClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/catalogs/%s/controls/%s",
              projectNumber, locationId, catalogId, controlId);

      client.deleteControl(name);
      System.out.println("Deleted control: " + name);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: DeleteControl request failed for control %s in project %s and location %s: %s",
              controlId, projectNumber, locationId, e.getMessage()));
    }
  }
}
// [END retail_v2alpha_controlservice_control_delete]