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

package com.google.cloud.retail.v2;

// [START retail_v2_controlservice_control_create]
import com.google.api.gax.rpc.AlreadyExistsException;
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.retail.v2.Condition;
import com.google.cloud.retail.v2.Control;
import com.google.cloud.retail.v2.ControlServiceClient;
import com.google.cloud.retail.v2.Rule;
import com.google.cloud.retail.v2.SolutionType;

public class CreateControl {

  public static void main(String[] args) throws Exception {
    String locationId = "example-location-id";
    String catalogId = "example-catalog-id";
    String controlId = "example-control-id";
    String projectId = "example-project-id";
    createControl(locationId, catalogId, controlId, projectId);
  }

  public static void createControl(
      String locationId, String catalogId, String controlId, String projectId) throws Exception {
    try (ControlServiceClient client = ControlServiceClient.create()) {
      String parent =
          String.format("projects/%s/locations/%s/catalogs/%s", projectId, locationId, catalogId);

      Rule.TwowaySynonymsAction synonymsAction =
          Rule.TwowaySynonymsAction.newBuilder()
              .addSynonyms("shoes")
              .addSynonyms("sneakers")
              .build();

      Rule rule =
          Rule.newBuilder()
              .setCondition(Condition.newBuilder().build())
              .setTwowaySynonymsAction(synonymsAction)
              .build();

      Control control =
          Control.newBuilder()
              .setDisplayName("example-search-control")
              .addSolutionTypes(SolutionType.SOLUTION_TYPE_SEARCH)
              .setRule(rule)
              .build();

      Control response = client.createControl(parent, control, controlId);
      System.out.println("Created control: " + response.getName());
    } catch (AlreadyExistsException e) {
      System.err.println("Error: Provide a unique control ID and retry: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: CreateControl request failed for control "
              + controlId
              + " in catalog "
              + catalogId
              + " under project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END retail_v2_controlservice_control_create]