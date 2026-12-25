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

// [START retail_v2alpha_controlservice_control_update]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.retail.v2alpha.Control;
import com.google.cloud.retail.v2alpha.ControlName;
import com.google.cloud.retail.v2alpha.ControlServiceClient;
import com.google.protobuf.FieldMask;

public class UpdateControl {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "global";
    String catalogId = "default_catalog";
    String controlId = "example-control-id";
    updateControl(projectId, locationId, catalogId, controlId);
  }

  public static void updateControl(
      String projectId, String locationId, String catalogId, String controlId) throws Exception {
    try (ControlServiceClient client = ControlServiceClient.create()) {
      Control control =
          Control.newBuilder()
              .setName(ControlName.of(projectId, locationId, catalogId, controlId).toString())
              .setDisplayName("Updated Control Display Name")
              .build();

      FieldMask updateMask = FieldMask.newBuilder().addPaths("display_name").build();

      Control response = client.updateControl(control, updateMask);
      System.out.println("Updated control: " + response.getName());
      System.out.println("Updated display name: " + response.getDisplayName());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: UpdateControl request failed for control %s in project %s (location: %s, catalog: %s): %s",
              controlId, projectId, locationId, catalogId, e.getMessage()));
    }
  }
}
// [END retail_v2alpha_controlservice_control_update]