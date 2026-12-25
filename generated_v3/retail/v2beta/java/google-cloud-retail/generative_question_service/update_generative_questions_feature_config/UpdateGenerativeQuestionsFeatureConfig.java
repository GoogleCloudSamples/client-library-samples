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

// [START retail_v2beta_generativequestionservice_generativequestionsfeatureconfig_update]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.protobuf.FieldMask;
import java.io.IOException;

public class UpdateGenerativeQuestionsFeatureConfig {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String catalogId = "example-catalog-id";
    updateGenerativeQuestionsFeatureConfig(projectId, locationId, catalogId);
  }

  public static void updateGenerativeQuestionsFeatureConfig(
      String projectId, String locationId, String catalogId) throws Exception {
    try (GenerativeQuestionServiceClient client = GenerativeQuestionServiceClient.create()) {
      String catalogPath = CatalogName.of(projectId, locationId, catalogId).toString();

      GenerativeQuestionsFeatureConfig generativeQuestionsFeatureConfig =
          GenerativeQuestionsFeatureConfig.newBuilder()
              .setCatalog(catalogPath)
              .setMinimumProducts(5)
              .build();

      FieldMask updateMask = FieldMask.newBuilder().addPaths("minimum_products").build();

      GenerativeQuestionsFeatureConfig response =
          client.updateGenerativeQuestionsFeatureConfig(
              generativeQuestionsFeatureConfig, updateMask);

      System.out.println("Updated generative questions feature config: " + response.getCatalog());
      System.out.println("Minimum products: " + response.getMinimumProducts());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the catalog resource exists and the ID is correct: "
              + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: UpdateGenerativeQuestionsFeatureConfig request failed for catalog "
              + catalogId
              + " in project "
              + projectId
              + " at location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END retail_v2beta_generativequestionservice_generativequestionsfeatureconfig_update]