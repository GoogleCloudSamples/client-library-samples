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

// [START retail_v2alpha_controlservice_control_create]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.retail.v2alpha.Condition;
import com.google.cloud.retail.v2alpha.Control;
import com.google.cloud.retail.v2alpha.ControlServiceClient;
import com.google.cloud.retail.v2alpha.Rule;
import com.google.cloud.retail.v2alpha.SearchSolutionUseCase;
import com.google.cloud.retail.v2alpha.SolutionType;
import java.io.IOException;

public class CreateControl {

  public static void main(String[] args) throws Exception {
    String locationId = "example-location_id";
    String catalogId = "example-catalog_id";
    String controlId = "example-control_id";
    String projectId = "example-project_id";
    createControl(locationId, catalogId, controlId, projectId);
  }

  public static void createControl(
      String locationId, String catalogId, String controlId, String projectId) throws Exception {
    try (ControlServiceClient client = ControlServiceClient.create()) {
      String parent =
          String.format("projects/%s/locations/%s/catalogs/%s", projectId, locationId, catalogId);

      Condition condition =
          Condition.newBuilder()
              .addQueryTerms(
                  Condition.QueryTerm.newBuilder()
                      .setValue("shoes")
                      .setFullMatch(true)
                      .build())
              .build();

      Rule.BoostAction boostAction =
          Rule.BoostAction.newBuilder()
              .setBoost(0.5f)
              .setProductsFilter("colorFamilies: ANY(\"black\")")
              .build();

      Rule rule =
          Rule.newBuilder()
              .setCondition(condition)
              .setBoostAction(boostAction)
              .build();

      Control control =
          Control.newBuilder()
              .setDisplayName("Black Shoes Boost")
              .addSolutionTypes(SolutionType.SOLUTION_TYPE_SEARCH)
              .addSearchSolutionUseCase(SearchSolutionUseCase.SEARCH_SOLUTION_USE_CASE_SEARCH)
              .setRule(rule)
              .build();

      Control response = client.createControl(parent, control, controlId);
      System.out.println("Created control: " + response.getName());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: CreateControl request failed for control %s in project %s, location %s: %s",
              controlId, projectId, locationId, e.getMessage()));
    }
  }
}
// [END retail_v2alpha_controlservice_control_create]