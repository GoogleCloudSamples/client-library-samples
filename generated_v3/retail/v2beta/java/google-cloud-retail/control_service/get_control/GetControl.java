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

// [START retail_v2beta_controlservice_control_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.retail.v2beta.Control;
import com.google.cloud.retail.v2beta.ControlName;
import com.google.cloud.retail.v2beta.ControlServiceClient;
import com.google.cloud.retail.v2beta.GetControlRequest;
import java.io.IOException;

public class GetControl {

  public static void main(String[] args) throws Exception {
    String locationId = "global";
    String catalogId = "default_catalog";
    String controlId = "example-control-id";
    String projectId = "example-project-id";
    getControl(locationId, catalogId, controlId, projectId);
  }

  public static void getControl(
      String locationId, String catalogId, String controlId, String projectId) throws Exception {
    try (ControlServiceClient client = ControlServiceClient.create()) {
      String name = ControlName.of(projectId, locationId, catalogId, controlId).toString();
      GetControlRequest request = GetControlRequest.newBuilder().setName(name).build();

      Control response = client.getControl(request);
      System.out.println("Retrieved control: " + response.getName());
      System.out.println("Display name: " + response.getDisplayName());
      System.out.println("Solution types: " + response.getSolutionTypesList());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: GetControl request failed for control %s in project %s and location %s: %s",
              controlId, projectId, locationId, e.getMessage()));
    } catch (IOException e) {
      System.err.println(
          String.format(
              "Error: Failed to create ControlServiceClient for project %s: %s",
              projectId, e.getMessage()));
    }
  }
}
// [END retail_v2beta_controlservice_control_get]