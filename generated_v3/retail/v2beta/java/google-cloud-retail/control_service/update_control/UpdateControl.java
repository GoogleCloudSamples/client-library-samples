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

// [START retail_v2beta_controlservice_control_update]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.retail.v2beta.Control;
import com.google.cloud.retail.v2beta.ControlName;
import com.google.cloud.retail.v2beta.ControlServiceClient;
import com.google.protobuf.FieldMask;
import java.io.IOException;

public class UpdateControl {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "global";
    String catalogId = "default_catalog";
    String controlId = "example-control_id";
    updateControl(projectId, locationId, catalogId, controlId);
  }

  public static void updateControl(
      String projectId, String locationId, String catalogId, String controlId) throws Exception {
    try (ControlServiceClient client = ControlServiceClient.create()) {
      String controlResourceName =
          ControlName.of(projectId, locationId, catalogId, controlId).toString();

      Control control =
          Control.newBuilder()
              .setName(controlResourceName)
              .setDisplayName("Updated Control Display Name")
              .build();

      FieldMask updateMask = FieldMask.newBuilder().addPaths("display_name").build();

      Control response = client.updateControl(control, updateMask);

      System.out.println("Updated control: " + response.getName());
      System.out.println("Display name: " + response.getDisplayName());
    } catch (ApiException e) {
      System.err.println(
          "Error: UpdateControl request failed for control "
              + controlId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println("Error: Failed to create ControlServiceClient: " + e.getMessage());
    }
  }
}
// [END retail_v2beta_controlservice_control_update]