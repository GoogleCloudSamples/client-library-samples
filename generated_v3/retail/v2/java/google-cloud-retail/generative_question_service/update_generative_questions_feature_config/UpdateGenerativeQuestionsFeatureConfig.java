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

// [START retail_v2_generativequestionservice_generativequestionsfeatureconfig_update]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.retail.v2.GenerativeQuestionServiceClient;
import com.google.cloud.retail.v2.GenerativeQuestionsFeatureConfig;
import com.google.cloud.retail.v2.UpdateGenerativeQuestionsFeatureConfigRequest;
import com.google.protobuf.FieldMask;
import java.io.IOException;

public class UpdateGenerativeQuestionsFeatureConfig {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String catalogId = "example-catalog_id";
    updateGenerativeQuestionsFeatureConfig(projectId, locationId, catalogId);
  }

  public static void updateGenerativeQuestionsFeatureConfig(
      String projectId, String locationId, String catalogId) throws Exception {
    try (GenerativeQuestionServiceClient client = GenerativeQuestionServiceClient.create()) {
      GenerativeQuestionsFeatureConfig generativeQuestionsFeatureConfig =
          GenerativeQuestionsFeatureConfig.newBuilder()
              .setCatalog(
                  String.format(
                      "projects/%s/locations/%s/catalogs/%s", projectId, locationId, catalogId))
              .setMinimumProducts(2)
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("minimum_products").build();

      UpdateGenerativeQuestionsFeatureConfigRequest request =
          UpdateGenerativeQuestionsFeatureConfigRequest.newBuilder()
              .setGenerativeQuestionsFeatureConfig(generativeQuestionsFeatureConfig)
              .setUpdateMask(updateMask)
              .build();

      GenerativeQuestionsFeatureConfig response =
          client.updateGenerativeQuestionsFeatureConfig(request);
      System.out.println("Updated Generative Questions Feature Config: " + response.getCatalog());
      System.out.println("Minimum products: " + response.getMinimumProducts());
    } catch (ApiException e) {
      System.err.println(
          "Error: UpdateGenerativeQuestionsFeatureConfig request failed for catalog "
              + catalogId
              + " in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END retail_v2_generativequestionservice_generativequestionsfeatureconfig_update]